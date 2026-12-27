/*
 * OrthancDICOMEditor.java
 *
 * Olah gambar DICOM dari Orthanc (window/level, zoom, geser, putar, flip, crop,
 * pengukuran, anotasi, edit tag) lalu kirim kembali ke Orthanc menggantikan
 * instance lama.
 */

package bridging;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fungsi.akses;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.validasi;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.Raster;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.imageio.ImageIO;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author khanza
 */
public class OrthancDICOMEditor extends javax.swing.JDialog {
    private static final int GESER=1,ZOOM=2,WL=3,KACA=4,PILIH=5,PROBE=6,GARIS=7,SUDUT=8,COBB=9,KOTAK=10,ELIPS=11,TEKS=12,PANAH=13,PENANDA=14,CROP=15,KALIBRASI=16;
    private static final int PUTARKANAN=1,PUTARKIRI=2,FLIPH=3,FLIPV=4,POTONG=5;
    private static final long BATASMEMORI=16000000L;
    private static final Color WARNAAKTIF=new Color(150,200,245),WARNATOMBOL=new Color(240,245,240),WARNAPILIH=new Color(255,90,40),WARNAROI=new Color(0,230,255),WARNAGARIS=new Color(255,220,0),WARNABAYANG=new Color(0,0,0,170),WARNAINFO=new Color(230,230,230),WARNABINGKAI=new Color(255,200,0);
    private static final Font HURUFINFO=new Font("Tahoma",Font.PLAIN,12);
    private final javax.swing.ImageIcon ikoncine=new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-cine.png")),ikonstop=new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-cinestop.png"));
    private final ApiOrthanc orthanc=new ApiOrthanc();
    private final validasi Valid=new validasi();
    private final ObjectMapper mapper=new ObjectMapper();
    private final ExecutorService executor=Executors.newSingleThreadExecutor();
    private final ArrayList<Gambar> daftar=new ArrayList<>();
    private final DefaultTableModel tabModeTag;
    private final Timer cine;
    private String urlorthanc="",seriesid="",studyid="",namapasien="",idpasien="",tgllahir="",jk="",tglstudy="",modalitas="",deskripsi="";
    private int mode=GESER,jumlah=0,i=0;
    private long jamakses=0,memori=0;
    private volatile boolean ceksukses=false,menyimpan=false,berubah=false;
    private boolean invert=false;
    private int[] indeksgambar=new int[0],indeksframe=new int[0];
    private Viewport[] viewport=new Viewport[0];
    private Viewport aktif;
    private JsonNode root,response;
    private SSLContext sslcontext;

    /** Creates new form OrthancDICOMEditor
     * @param parent
     * @param modal */
    public OrthancDICOMEditor(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        TNama.setDocument(new batasInput(64).getKata(TNama));
        TPatientID.setDocument(new batasInput(64).getKata(TPatientID));
        TTglLahir.setDocument(new batasInput(8).getOnlyAngka(TTglLahir));
        TACSN.setDocument(new batasInput(16).getKata(TACSN));
        TDeskStudy.setDocument(new batasInput(64).getKata(TDeskStudy));
        TPerujuk.setDocument(new batasInput(64).getKata(TPerujuk));
        TInstitusi.setDocument(new batasInput(64).getKata(TInstitusi));
        TDeskSeries.setDocument(new batasInput(64).getKata(TDeskSeries));
        TBodyPart.setDocument(new batasInput(16).getKata(TBodyPart));
        tabModeTag=new DefaultTableModel(null,new Object[]{"Tag","Nama","Nilai"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbTag.setModel(tabModeTag);
        tbTag.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbTag.getColumnModel().getColumn(0).setPreferredWidth(80);
        tbTag.getColumnModel().getColumn(1).setPreferredWidth(220);
        tbTag.getColumnModel().getColumn(2).setPreferredWidth(400);
        cine=new Timer(100,(java.awt.event.ActionEvent e) -> {
            if(aktif!=null&&jumlah>1){
                aktif.lompat(aktif.indeks+1>=jumlah?0:aktif.indeks+1);
            }
        });
        try {
            urlorthanc=koneksiDB.URLORTHANC()+":"+koneksiDB.PORTORTHANC();
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
        setMode(GESER,BtnGeser);
        aturLayout(1,1);
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        WindowTag = new javax.swing.JDialog();
        internalFrame2 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbTag = new widget.Table();
        FormTag = new widget.panelisi();
        jLabel3 = new widget.Label();
        TNama = new widget.TextBox();
        jLabel4 = new widget.Label();
        TPatientID = new widget.TextBox();
        jLabel5 = new widget.Label();
        TTglLahir = new widget.TextBox();
        jLabel6 = new widget.Label();
        CmbJk = new widget.ComboBox();
        jLabel7 = new widget.Label();
        TACSN = new widget.TextBox();
        jLabel8 = new widget.Label();
        TDeskStudy = new widget.TextBox();
        jLabel9 = new widget.Label();
        TPerujuk = new widget.TextBox();
        jLabel10 = new widget.Label();
        TInstitusi = new widget.TextBox();
        jLabel11 = new widget.Label();
        TDeskSeries = new widget.TextBox();
        jLabel12 = new widget.Label();
        TBodyPart = new widget.TextBox();
        BtnSimpanTag = new widget.Button();
        BtnTutupTag = new widget.Button();
        jLabel13 = new widget.Label();
        internalFrame1 = new widget.InternalFrame();
        PanelAtas = new widget.panelisi();
        BtnPilih = new widget.Button();
        BtnGeser = new widget.Button();
        BtnZoom = new widget.Button();
        BtnWL = new widget.Button();
        BtnKaca = new widget.Button();
        BtnProbe = new widget.Button();
        BtnInvert = new widget.Button();
        BtnReset = new widget.Button();
        jSeparator1 = new javax.swing.JSeparator();
        BtnSebelum = new widget.Button();
        BtnBerikut = new widget.Button();
        BtnCine = new widget.Button();
        CmbFps = new widget.ComboBox();
        jSeparator2 = new javax.swing.JSeparator();
        BtnGaris = new widget.Button();
        BtnSudut = new widget.Button();
        BtnCobb = new widget.Button();
        BtnKotak = new widget.Button();
        BtnElips = new widget.Button();
        BtnKalibrasi = new widget.Button();
        jSeparator3 = new javax.swing.JSeparator();
        BtnTeks = new widget.Button();
        BtnPanah = new widget.Button();
        BtnPenanda = new widget.Button();
        BtnHapusAnotasi = new widget.Button();
        jSeparator4 = new javax.swing.JSeparator();
        BtnCrop = new widget.Button();
        BtnPutarKiri = new widget.Button();
        BtnPutarKanan = new widget.Button();
        BtnFlipH = new widget.Button();
        BtnFlipV = new widget.Button();
        jSeparator5 = new javax.swing.JSeparator();
        jLabel1 = new widget.Label();
        CmbPreset = new widget.ComboBox();
        jLabel2 = new widget.Label();
        CmbLayout = new widget.ComboBox();
        PanelGambar = new javax.swing.JPanel();
        PanelBawah = new widget.panelisi();
        LStatus = new widget.Label();
        PanelMenu = new widget.panelisi();
        BtnTag = new widget.Button();
        BtnSimpan = new widget.Button();
        BtnKeluar = new widget.Button();

        WindowTag.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowTag.setName("WindowTag"); // NOI18N
        WindowTag.setUndecorated(true);
        WindowTag.setResizable(false);

        internalFrame2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Tag DICOM ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout());

        Scroll.setOpaque(true);
        Scroll.setName("Scroll"); // NOI18N

        tbTag.setName("tbTag"); // NOI18N
        Scroll.setViewportView(tbTag);

        internalFrame2.add(Scroll, java.awt.BorderLayout.CENTER);

        FormTag.setName("FormTag"); // NOI18N
        FormTag.setPreferredSize(new java.awt.Dimension(400, 100));
        FormTag.setLayout(null);

        jLabel3.setText("Nama Pasien :");
        jLabel3.setName("jLabel3"); // NOI18N
        FormTag.add(jLabel3);
        jLabel3.setBounds(0, 10, 140, 23);

        TNama.setHighlighter(null);
        TNama.setName("TNama"); // NOI18N
        TNama.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNamaKeyPressed(evt);
            }
        });
        FormTag.add(TNama);
        TNama.setBounds(144, 10, 246, 23);

        jLabel4.setText("Patient ID/No.RM :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormTag.add(jLabel4);
        jLabel4.setBounds(0, 40, 140, 23);

        TPatientID.setHighlighter(null);
        TPatientID.setName("TPatientID"); // NOI18N
        TPatientID.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPatientIDKeyPressed(evt);
            }
        });
        FormTag.add(TPatientID);
        TPatientID.setBounds(144, 40, 246, 23);

        jLabel5.setText("Tgl.Lahir (yyyymmdd) :");
        jLabel5.setName("jLabel5"); // NOI18N
        FormTag.add(jLabel5);
        jLabel5.setBounds(0, 70, 140, 23);

        TTglLahir.setHighlighter(null);
        TTglLahir.setName("TTglLahir"); // NOI18N
        TTglLahir.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TTglLahirKeyPressed(evt);
            }
        });
        FormTag.add(TTglLahir);
        TTglLahir.setBounds(144, 70, 246, 23);

        jLabel6.setText("J.K. :");
        jLabel6.setName("jLabel6"); // NOI18N
        FormTag.add(jLabel6);
        jLabel6.setBounds(0, 100, 140, 23);

        CmbJk.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "M", "F", "O" }));
        CmbJk.setName("CmbJk"); // NOI18N
        CmbJk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CmbJkKeyPressed(evt);
            }
        });
        FormTag.add(CmbJk);
        CmbJk.setBounds(144, 100, 60, 23);

        jLabel7.setText("Accession Number :");
        jLabel7.setName("jLabel7"); // NOI18N
        FormTag.add(jLabel7);
        jLabel7.setBounds(0, 130, 140, 23);

        TACSN.setHighlighter(null);
        TACSN.setName("TACSN"); // NOI18N
        TACSN.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TACSNKeyPressed(evt);
            }
        });
        FormTag.add(TACSN);
        TACSN.setBounds(144, 130, 246, 23);

        jLabel8.setText("Deskripsi Study :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormTag.add(jLabel8);
        jLabel8.setBounds(0, 160, 140, 23);

        TDeskStudy.setHighlighter(null);
        TDeskStudy.setName("TDeskStudy"); // NOI18N
        TDeskStudy.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TDeskStudyKeyPressed(evt);
            }
        });
        FormTag.add(TDeskStudy);
        TDeskStudy.setBounds(144, 160, 246, 23);

        jLabel9.setText("Dokter Perujuk :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormTag.add(jLabel9);
        jLabel9.setBounds(0, 190, 140, 23);

        TPerujuk.setHighlighter(null);
        TPerujuk.setName("TPerujuk"); // NOI18N
        TPerujuk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPerujukKeyPressed(evt);
            }
        });
        FormTag.add(TPerujuk);
        TPerujuk.setBounds(144, 190, 246, 23);

        jLabel10.setText("Institusi :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormTag.add(jLabel10);
        jLabel10.setBounds(0, 220, 140, 23);

        TInstitusi.setHighlighter(null);
        TInstitusi.setName("TInstitusi"); // NOI18N
        TInstitusi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TInstitusiKeyPressed(evt);
            }
        });
        FormTag.add(TInstitusi);
        TInstitusi.setBounds(144, 220, 246, 23);

        jLabel11.setText("Deskripsi Series :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormTag.add(jLabel11);
        jLabel11.setBounds(0, 250, 140, 23);

        TDeskSeries.setHighlighter(null);
        TDeskSeries.setName("TDeskSeries"); // NOI18N
        TDeskSeries.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TDeskSeriesKeyPressed(evt);
            }
        });
        FormTag.add(TDeskSeries);
        TDeskSeries.setBounds(144, 250, 246, 23);

        jLabel12.setText("Bagian Tubuh :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormTag.add(jLabel12);
        jLabel12.setBounds(0, 280, 140, 23);

        TBodyPart.setHighlighter(null);
        TBodyPart.setName("TBodyPart"); // NOI18N
        TBodyPart.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TBodyPartKeyPressed(evt);
            }
        });
        FormTag.add(TBodyPart);
        TBodyPart.setBounds(144, 280, 246, 23);

        BtnSimpanTag.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpanTag.setMnemonic('S');
        BtnSimpanTag.setText("Simpan");
        BtnSimpanTag.setToolTipText("Alt+S");
        BtnSimpanTag.setName("BtnSimpanTag"); // NOI18N
        BtnSimpanTag.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanTagActionPerformed(evt);
            }
        });
        BtnSimpanTag.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpanTagKeyPressed(evt);
            }
        });
        FormTag.add(BtnSimpanTag);
        BtnSimpanTag.setBounds(144, 320, 100, 30);

        BtnTutupTag.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnTutupTag.setMnemonic('U');
        BtnTutupTag.setText("Tutup");
        BtnTutupTag.setToolTipText("Alt+U");
        BtnTutupTag.setName("BtnTutupTag"); // NOI18N
        BtnTutupTag.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTutupTagActionPerformed(evt);
            }
        });
        FormTag.add(BtnTutupTag);
        BtnTutupTag.setBounds(250, 320, 100, 30);

        jLabel13.setText("Nilai yang diubah akan menggantikan data lama di Orthanc.");
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel13.setName("jLabel13"); // NOI18N
        FormTag.add(jLabel13);
        jLabel13.setBounds(10, 360, 380, 23);

        internalFrame2.add(FormTag, java.awt.BorderLayout.LINE_END);

        WindowTag.getContentPane().add(internalFrame2, java.awt.BorderLayout.CENTER);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("::[ Olah Gambar DICOM ]::");
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });
        getContentPane().setLayout(new java.awt.BorderLayout(1, 1));

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Olah Gambar DICOM ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout());

        PanelAtas.setName("PanelAtas"); // NOI18N
        PanelAtas.setPreferredSize(new java.awt.Dimension(44, 102));
        PanelAtas.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 3, 2));

        BtnPilih.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnPilih.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-pilih.png"))); // NOI18N
        BtnPilih.setText("Pilih");
        BtnPilih.setToolTipText("Pilih : pilih, geser, ubah teks (klik 2x) atau hapus anotasi (Delete)");
        BtnPilih.setName("BtnPilih"); // NOI18N
        BtnPilih.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPilihActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnPilih);

        BtnGeser.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnGeser.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-geser.png"))); // NOI18N
        BtnGeser.setText("Geser");
        BtnGeser.setToolTipText("Geser : geser gambar (atau tombol tengah mouse)");
        BtnGeser.setName("BtnGeser"); // NOI18N
        BtnGeser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnGeserActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnGeser);

        BtnZoom.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnZoom.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-zoom.png"))); // NOI18N
        BtnZoom.setText("Zoom");
        BtnZoom.setToolTipText("Zoom : tarik naik/turun (atau Ctrl+roda mouse)");
        BtnZoom.setName("BtnZoom"); // NOI18N
        BtnZoom.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnZoomActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnZoom);

        BtnWL.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnWL.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-wl.png"))); // NOI18N
        BtnWL.setText("W/L");
        BtnWL.setToolTipText("Window/Level : tarik kiri-kanan/naik-turun (atau tombol kanan mouse)");
        BtnWL.setName("BtnWL"); // NOI18N
        BtnWL.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnWLActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnWL);

        BtnKaca.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnKaca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-kaca.png"))); // NOI18N
        BtnKaca.setText("Kaca");
        BtnKaca.setToolTipText("Kaca Pembesar : tekan dan tahan di gambar");
        BtnKaca.setName("BtnKaca"); // NOI18N
        BtnKaca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKacaActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnKaca);

        BtnProbe.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnProbe.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-probe.png"))); // NOI18N
        BtnProbe.setText("Probe");
        BtnProbe.setToolTipText("Probe : nilai piksel/HU di satu titik");
        BtnProbe.setName("BtnProbe"); // NOI18N
        BtnProbe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnProbeActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnProbe);

        BtnInvert.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnInvert.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-invert.png"))); // NOI18N
        BtnInvert.setText("Invert");
        BtnInvert.setToolTipText("Invert : balik warna (hanya tampilan)");
        BtnInvert.setName("BtnInvert"); // NOI18N
        BtnInvert.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnInvertActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnInvert);

        BtnReset.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnReset.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-reset.png"))); // NOI18N
        BtnReset.setText("Reset");
        BtnReset.setToolTipText("Reset : kembalikan ke gambar asli");
        BtnReset.setName("BtnReset"); // NOI18N
        BtnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnResetActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnReset);

        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator1.setName("jSeparator1"); // NOI18N
        jSeparator1.setPreferredSize(new java.awt.Dimension(2, 26));
        PanelAtas.add(jSeparator1);

        BtnSebelum.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnSebelum.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-sebelum.png"))); // NOI18N
        BtnSebelum.setText("Sebelum");
        BtnSebelum.setToolTipText("Gambar sebelumnya (PageUp)");
        BtnSebelum.setName("BtnSebelum"); // NOI18N
        BtnSebelum.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSebelumActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnSebelum);

        BtnBerikut.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnBerikut.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-berikut.png"))); // NOI18N
        BtnBerikut.setText("Berikut");
        BtnBerikut.setToolTipText("Gambar berikutnya (PageDown)");
        BtnBerikut.setName("BtnBerikut"); // NOI18N
        BtnBerikut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBerikutActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnBerikut);

        BtnCine.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnCine.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-cine.png"))); // NOI18N
        BtnCine.setText("Cine");
        BtnCine.setToolTipText("Cine : putar/stop gambar berurutan");
        BtnCine.setName("BtnCine"); // NOI18N
        BtnCine.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCineActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnCine);

        CmbFps.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "5 fps", "10 fps", "15 fps", "20 fps", "25 fps", "30 fps" }));
        CmbFps.setSelectedIndex(1);
        CmbFps.setToolTipText("Kecepatan cine");
        CmbFps.setName("CmbFps"); // NOI18N
        CmbFps.setPreferredSize(new java.awt.Dimension(68, 23));
        PanelAtas.add(CmbFps);

        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator2.setName("jSeparator2"); // NOI18N
        jSeparator2.setPreferredSize(new java.awt.Dimension(2, 26));
        PanelAtas.add(jSeparator2);

        BtnGaris.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnGaris.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-garis.png"))); // NOI18N
        BtnGaris.setText("Garis");
        BtnGaris.setToolTipText("Garis : ukur jarak (mm)");
        BtnGaris.setName("BtnGaris"); // NOI18N
        BtnGaris.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnGarisActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnGaris);

        BtnSudut.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnSudut.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-sudut.png"))); // NOI18N
        BtnSudut.setText("Sudut");
        BtnSudut.setToolTipText("Sudut : ukur sudut dari 3 titik");
        BtnSudut.setName("BtnSudut"); // NOI18N
        BtnSudut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSudutActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnSudut);

        BtnCobb.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnCobb.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-cobb.png"))); // NOI18N
        BtnCobb.setText("Cobb");
        BtnCobb.setToolTipText("Cobb : sudut antara 2 garis");
        BtnCobb.setName("BtnCobb"); // NOI18N
        BtnCobb.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCobbActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnCobb);

        BtnKotak.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnKotak.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-kotak.png"))); // NOI18N
        BtnKotak.setText("Kotak");
        BtnKotak.setToolTipText("ROI Kotak : rata-rata, SD, min, maks dan luas");
        BtnKotak.setName("BtnKotak"); // NOI18N
        BtnKotak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKotakActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnKotak);

        BtnElips.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnElips.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-elips.png"))); // NOI18N
        BtnElips.setText("Elips");
        BtnElips.setToolTipText("ROI Elips : rata-rata, SD, min, maks dan luas");
        BtnElips.setName("BtnElips"); // NOI18N
        BtnElips.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnElipsActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnElips);

        BtnKalibrasi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnKalibrasi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-kalibrasi.png"))); // NOI18N
        BtnKalibrasi.setText("Kalibrasi");
        BtnKalibrasi.setToolTipText("Kalibrasi : tarik garis yang panjang sebenarnya diketahui");
        BtnKalibrasi.setName("BtnKalibrasi"); // NOI18N
        BtnKalibrasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKalibrasiActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnKalibrasi);

        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator3.setName("jSeparator3"); // NOI18N
        jSeparator3.setPreferredSize(new java.awt.Dimension(2, 26));
        PanelAtas.add(jSeparator3);

        BtnTeks.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnTeks.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-teks.png"))); // NOI18N
        BtnTeks.setText("Teks");
        BtnTeks.setToolTipText("Teks : tambah tulisan");
        BtnTeks.setName("BtnTeks"); // NOI18N
        BtnTeks.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTeksActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnTeks);

        BtnPanah.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnPanah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-panah.png"))); // NOI18N
        BtnPanah.setText("Panah");
        BtnPanah.setToolTipText("Panah : tambah panah");
        BtnPanah.setName("BtnPanah"); // NOI18N
        BtnPanah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPanahActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnPanah);

        BtnPenanda.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnPenanda.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-penanda.png"))); // NOI18N
        BtnPenanda.setText("Penanda");
        BtnPenanda.setToolTipText("Penanda : tambah penanda bernomor");
        BtnPenanda.setName("BtnPenanda"); // NOI18N
        BtnPenanda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPenandaActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnPenanda);

        BtnHapusAnotasi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnHapusAnotasi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-hapus.png"))); // NOI18N
        BtnHapusAnotasi.setText("Hapus");
        BtnHapusAnotasi.setToolTipText("Hapus Anotasi : hapus anotasi terpilih / semua di gambar ini");
        BtnHapusAnotasi.setName("BtnHapusAnotasi"); // NOI18N
        BtnHapusAnotasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusAnotasiActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnHapusAnotasi);

        jSeparator4.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator4.setName("jSeparator4"); // NOI18N
        jSeparator4.setPreferredSize(new java.awt.Dimension(2, 26));
        PanelAtas.add(jSeparator4);

        BtnCrop.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnCrop.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-crop.png"))); // NOI18N
        BtnCrop.setText("Crop");
        BtnCrop.setToolTipText("Crop : potong gambar");
        BtnCrop.setName("BtnCrop"); // NOI18N
        BtnCrop.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCropActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnCrop);

        BtnPutarKiri.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnPutarKiri.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-putarkiri.png"))); // NOI18N
        BtnPutarKiri.setText("Putar Kiri");
        BtnPutarKiri.setToolTipText("Putar Kiri : putar 90° berlawanan jarum jam");
        BtnPutarKiri.setName("BtnPutarKiri"); // NOI18N
        BtnPutarKiri.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPutarKiriActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnPutarKiri);

        BtnPutarKanan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnPutarKanan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-putarkanan.png"))); // NOI18N
        BtnPutarKanan.setText("Putar Kanan");
        BtnPutarKanan.setToolTipText("Putar Kanan : putar 90° searah jarum jam");
        BtnPutarKanan.setName("BtnPutarKanan"); // NOI18N
        BtnPutarKanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPutarKananActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnPutarKanan);

        BtnFlipH.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnFlipH.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-fliph.png"))); // NOI18N
        BtnFlipH.setText("Flip H");
        BtnFlipH.setToolTipText("Flip Horizontal : balik kiri-kanan");
        BtnFlipH.setName("BtnFlipH"); // NOI18N
        BtnFlipH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnFlipHActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnFlipH);

        BtnFlipV.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnFlipV.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-flipv.png"))); // NOI18N
        BtnFlipV.setText("Flip V");
        BtnFlipV.setToolTipText("Flip Vertikal : balik atas-bawah");
        BtnFlipV.setName("BtnFlipV"); // NOI18N
        BtnFlipV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnFlipVActionPerformed(evt);
            }
        });
        PanelAtas.add(BtnFlipV);

        jSeparator5.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator5.setName("jSeparator5"); // NOI18N
        jSeparator5.setPreferredSize(new java.awt.Dimension(2, 26));
        PanelAtas.add(jSeparator5);

        jLabel1.setText("Preset :");
        jLabel1.setName("jLabel1"); // NOI18N
        jLabel1.setPreferredSize(new java.awt.Dimension(45, 23));
        PanelAtas.add(jLabel1);

        CmbPreset.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Default DICOM", "Otomatis (Min-Maks)", "CT Paru (-600/1500)", "CT Mediastinum (40/400)", "CT Abdomen (60/400)", "CT Hati (60/160)", "CT Otak (40/80)", "CT Subdural (75/215)", "CT Stroke (40/40)", "CT Tulang (400/1800)" }));
        CmbPreset.setToolTipText("Preset window/level");
        CmbPreset.setName("CmbPreset"); // NOI18N
        CmbPreset.setPreferredSize(new java.awt.Dimension(165, 23));
        CmbPreset.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                CmbPresetItemStateChanged(evt);
            }
        });
        PanelAtas.add(CmbPreset);

        jLabel2.setText("Layout :");
        jLabel2.setName("jLabel2"); // NOI18N
        jLabel2.setPreferredSize(new java.awt.Dimension(45, 23));
        PanelAtas.add(jLabel2);

        CmbLayout.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "1x1", "1x2", "2x1", "2x2" }));
        CmbLayout.setToolTipText("Jumlah tampilan gambar");
        CmbLayout.setName("CmbLayout"); // NOI18N
        CmbLayout.setPreferredSize(new java.awt.Dimension(55, 23));
        CmbLayout.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                CmbLayoutItemStateChanged(evt);
            }
        });
        PanelAtas.add(CmbLayout);

        internalFrame1.add(PanelAtas, java.awt.BorderLayout.PAGE_START);

        PanelGambar.setBackground(new java.awt.Color(0, 0, 0));
        PanelGambar.setName("PanelGambar"); // NOI18N
        PanelGambar.setLayout(new java.awt.GridLayout(1, 1, 2, 2));
        internalFrame1.add(PanelGambar, java.awt.BorderLayout.CENTER);

        PanelBawah.setName("PanelBawah"); // NOI18N
        PanelBawah.setPreferredSize(new java.awt.Dimension(44, 34));
        PanelBawah.setLayout(new java.awt.BorderLayout());

        LStatus.setText(" ");
        LStatus.setName("LStatus"); // NOI18N
        PanelBawah.add(LStatus, java.awt.BorderLayout.CENTER);

        PanelMenu.setName("PanelMenu"); // NOI18N
        PanelMenu.setPreferredSize(new java.awt.Dimension(330, 30));
        PanelMenu.setLayout(new java.awt.GridLayout(1, 0));

        BtnTag.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/dicom-tag.png"))); // NOI18N
        BtnTag.setMnemonic('T');
        BtnTag.setText("Tag DICOM");
        BtnTag.setToolTipText("Alt+T");
        BtnTag.setName("BtnTag"); // NOI18N
        BtnTag.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnTag.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTagActionPerformed(evt);
            }
        });
        PanelMenu.add(BtnTag);

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Simpan ke Orthanc (Alt+S)");
        BtnSimpan.setName("BtnSimpan"); // NOI18N
        BtnSimpan.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanActionPerformed(evt);
            }
        });
        PanelMenu.add(BtnSimpan);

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
        PanelMenu.add(BtnKeluar);

        PanelBawah.add(PanelMenu, java.awt.BorderLayout.LINE_END);

        internalFrame1.add(PanelBawah, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        cine.stop();
        executor.shutdownNow();
        WindowTag.dispose();
        for(Gambar g:daftar){
            g.data=null;
            g.anotasi=null;
        }
        daftar.clear();
    }//GEN-LAST:event_formWindowClosed

    private void BtnPilihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPilihActionPerformed
        setMode(PILIH,BtnPilih);
    }//GEN-LAST:event_BtnPilihActionPerformed

    private void BtnGeserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGeserActionPerformed
        setMode(GESER,BtnGeser);
    }//GEN-LAST:event_BtnGeserActionPerformed

    private void BtnZoomActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnZoomActionPerformed
        setMode(ZOOM,BtnZoom);
    }//GEN-LAST:event_BtnZoomActionPerformed

    private void BtnWLActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnWLActionPerformed
        setMode(WL,BtnWL);
    }//GEN-LAST:event_BtnWLActionPerformed

    private void BtnKacaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKacaActionPerformed
        setMode(KACA,BtnKaca);
    }//GEN-LAST:event_BtnKacaActionPerformed

    private void BtnProbeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnProbeActionPerformed
        setMode(PROBE,BtnProbe);
    }//GEN-LAST:event_BtnProbeActionPerformed

    private void BtnGarisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGarisActionPerformed
        setMode(GARIS,BtnGaris);
    }//GEN-LAST:event_BtnGarisActionPerformed

    private void BtnSudutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSudutActionPerformed
        setMode(SUDUT,BtnSudut);
    }//GEN-LAST:event_BtnSudutActionPerformed

    private void BtnCobbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCobbActionPerformed
        setMode(COBB,BtnCobb);
    }//GEN-LAST:event_BtnCobbActionPerformed

    private void BtnKotakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKotakActionPerformed
        setMode(KOTAK,BtnKotak);
    }//GEN-LAST:event_BtnKotakActionPerformed

    private void BtnElipsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnElipsActionPerformed
        setMode(ELIPS,BtnElips);
    }//GEN-LAST:event_BtnElipsActionPerformed

    private void BtnTeksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTeksActionPerformed
        setMode(TEKS,BtnTeks);
    }//GEN-LAST:event_BtnTeksActionPerformed

    private void BtnPanahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPanahActionPerformed
        setMode(PANAH,BtnPanah);
    }//GEN-LAST:event_BtnPanahActionPerformed

    private void BtnPenandaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPenandaActionPerformed
        setMode(PENANDA,BtnPenanda);
    }//GEN-LAST:event_BtnPenandaActionPerformed

    private void BtnCropActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCropActionPerformed
        setMode(CROP,BtnCrop);
    }//GEN-LAST:event_BtnCropActionPerformed

    private void BtnKalibrasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKalibrasiActionPerformed
        setMode(KALIBRASI,BtnKalibrasi);
    }//GEN-LAST:event_BtnKalibrasiActionPerformed

    private void BtnPutarKiriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPutarKiriActionPerformed
        ubahGeometri(PUTARKIRI,0,0,0,0);
    }//GEN-LAST:event_BtnPutarKiriActionPerformed

    private void BtnPutarKananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPutarKananActionPerformed
        ubahGeometri(PUTARKANAN,0,0,0,0);
    }//GEN-LAST:event_BtnPutarKananActionPerformed

    private void BtnFlipHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnFlipHActionPerformed
        ubahGeometri(FLIPH,0,0,0,0);
    }//GEN-LAST:event_BtnFlipHActionPerformed

    private void BtnFlipVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnFlipVActionPerformed
        ubahGeometri(FLIPV,0,0,0,0);
    }//GEN-LAST:event_BtnFlipVActionPerformed

    private void BtnInvertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnInvertActionPerformed
        invert=!invert;
        for(Gambar g:daftar){
            g.versi++;
        }
        segarkan();
    }//GEN-LAST:event_BtnInvertActionPerformed

    private void BtnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnResetActionPerformed
        if(ceksukses||aktif==null||aktif.gambar()==null){
            return;
        }
        Gambar g=aktif.gambar();
        if(g.diedit()){
            if(JOptionPane.showConfirmDialog(null,"Batalkan semua perubahan pada gambar ini (putar, flip, crop, kalibrasi dan anotasi)?","Konfirmasi",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION){
                return;
            }
            g.kembalikan();
        }
        invert=false;
        for(Gambar gb:daftar){
            gb.wlDefault();
            if(!gb.gagal.equals("")){
                gb.gagal="";
                for(int f=0;f<gb.frames;f++){
                    gb.dimuat[f]=false;
                }
            }
        }
        CmbPreset.setSelectedIndex(0);
        for(Viewport v:viewport){
            v.zoom=0;
            v.geserx=0;
            v.gesery=0;
        }
        segarkan();
    }//GEN-LAST:event_BtnResetActionPerformed

    private void BtnHapusAnotasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusAnotasiActionPerformed
        hapusAnotasi();
    }//GEN-LAST:event_BtnHapusAnotasiActionPerformed

    private void BtnSebelumActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSebelumActionPerformed
        if(aktif!=null){
            aktif.lompat(aktif.indeks-1);
        }
    }//GEN-LAST:event_BtnSebelumActionPerformed

    private void BtnBerikutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBerikutActionPerformed
        if(aktif!=null){
            aktif.lompat(aktif.indeks+1);
        }
    }//GEN-LAST:event_BtnBerikutActionPerformed

    private void BtnCineActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCineActionPerformed
        if(cine.isRunning()){
            hentikanCine();
        }else if(jumlah>1){
            cine.setDelay(1000/Integer.parseInt(CmbFps.getSelectedItem().toString().replace(" fps","")));
            cine.start();
            BtnCine.setIcon(ikonstop);
            BtnCine.setText("Stop");
            BtnCine.setToolTipText("Stop Cine");
        }
    }//GEN-LAST:event_BtnCineActionPerformed

    private void CmbPresetItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_CmbPresetItemStateChanged
        if(evt.getStateChange()==java.awt.event.ItemEvent.SELECTED&&aktif!=null&&aktif.gambar()!=null){
            terapkanPreset(CmbPreset.getSelectedIndex());
        }
    }//GEN-LAST:event_CmbPresetItemStateChanged

    private void CmbLayoutItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_CmbLayoutItemStateChanged
        if(evt.getStateChange()==java.awt.event.ItemEvent.SELECTED){
            switch (CmbLayout.getSelectedIndex()) {
                case 1:
                    aturLayout(1,2);
                    break;
                case 2:
                    aturLayout(2,1);
                    break;
                case 3:
                    aturLayout(2,2);
                    break;
                default:
                    aturLayout(1,1);
                    break;
            }
        }
    }//GEN-LAST:event_CmbLayoutItemStateChanged

    private void BtnTagActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTagActionPerformed
        if(aktif==null||aktif.gambar()==null){
            JOptionPane.showMessageDialog(null,"Gambar belum dimuat..!!");
        }else{
            final Gambar g=aktif.gambar();
            runBackground(() ->tampilTag(g));
        }
    }//GEN-LAST:event_BtnTagActionPerformed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        simpan();
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        if(menyimpan){
            JOptionPane.showMessageDialog(null,"Penyimpanan ke Orthanc masih berjalan, tunggu sampai selesai..!!");
            return;
        }
        if(adaEdit()){
            if(JOptionPane.showConfirmDialog(null,"Ada perubahan yang belum disimpan ke Orthanc. Tetap keluar?","Konfirmasi",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION){
                return;
            }
        }
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnKeluarActionPerformed(null);
        }
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void TNamaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNamaKeyPressed
        Valid.pindah(evt,BtnTutupTag,TPatientID);
    }//GEN-LAST:event_TNamaKeyPressed

    private void TPatientIDKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPatientIDKeyPressed
        Valid.pindah(evt,TNama,TTglLahir);
    }//GEN-LAST:event_TPatientIDKeyPressed

    private void TTglLahirKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TTglLahirKeyPressed
        Valid.pindah(evt,TPatientID,CmbJk);
    }//GEN-LAST:event_TTglLahirKeyPressed

    private void CmbJkKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CmbJkKeyPressed
        Valid.pindah(evt,TTglLahir,TACSN);
    }//GEN-LAST:event_CmbJkKeyPressed

    private void TACSNKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TACSNKeyPressed
        Valid.pindah(evt,CmbJk,TDeskStudy);
    }//GEN-LAST:event_TACSNKeyPressed

    private void TDeskStudyKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TDeskStudyKeyPressed
        Valid.pindah(evt,TACSN,TPerujuk);
    }//GEN-LAST:event_TDeskStudyKeyPressed

    private void TPerujukKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPerujukKeyPressed
        Valid.pindah(evt,TDeskStudy,TInstitusi);
    }//GEN-LAST:event_TPerujukKeyPressed

    private void TInstitusiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TInstitusiKeyPressed
        Valid.pindah(evt,TPerujuk,TDeskSeries);
    }//GEN-LAST:event_TInstitusiKeyPressed

    private void TDeskSeriesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TDeskSeriesKeyPressed
        Valid.pindah(evt,TInstitusi,TBodyPart);
    }//GEN-LAST:event_TDeskSeriesKeyPressed

    private void TBodyPartKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TBodyPartKeyPressed
        Valid.pindah(evt,TDeskSeries,BtnSimpanTag);
    }//GEN-LAST:event_TBodyPartKeyPressed

    private void BtnSimpanTagActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanTagActionPerformed
        simpanTag();
    }//GEN-LAST:event_BtnSimpanTagActionPerformed

    private void BtnSimpanTagKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanTagKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanTagActionPerformed(null);
        }else{
            Valid.pindah(evt,TBodyPart,BtnTutupTag);
        }
    }//GEN-LAST:event_BtnSimpanTagKeyPressed

    private void BtnTutupTagActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTutupTagActionPerformed
        WindowTag.dispose();
    }//GEN-LAST:event_BtnTutupTagActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            OrthancDICOMEditor dialog = new OrthancDICOMEditor(new javax.swing.JFrame(), true);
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
    private widget.Button BtnBerikut;
    private widget.Button BtnCine;
    private widget.Button BtnCobb;
    private widget.Button BtnCrop;
    private widget.Button BtnElips;
    private widget.Button BtnFlipH;
    private widget.Button BtnFlipV;
    private widget.Button BtnGaris;
    private widget.Button BtnGeser;
    private widget.Button BtnHapusAnotasi;
    private widget.Button BtnInvert;
    private widget.Button BtnKaca;
    private widget.Button BtnKalibrasi;
    private widget.Button BtnKeluar;
    private widget.Button BtnKotak;
    private widget.Button BtnPanah;
    private widget.Button BtnPenanda;
    private widget.Button BtnPilih;
    private widget.Button BtnProbe;
    private widget.Button BtnPutarKanan;
    private widget.Button BtnPutarKiri;
    private widget.Button BtnReset;
    private widget.Button BtnSebelum;
    private widget.Button BtnSimpan;
    private widget.Button BtnSimpanTag;
    private widget.Button BtnSudut;
    private widget.Button BtnTag;
    private widget.Button BtnTeks;
    private widget.Button BtnTutupTag;
    private widget.Button BtnWL;
    private widget.Button BtnZoom;
    private widget.ComboBox CmbFps;
    private widget.ComboBox CmbJk;
    private widget.ComboBox CmbLayout;
    private widget.ComboBox CmbPreset;
    private widget.panelisi FormTag;
    private widget.Label LStatus;
    private widget.panelisi PanelAtas;
    private widget.panelisi PanelBawah;
    private javax.swing.JPanel PanelGambar;
    private widget.panelisi PanelMenu;
    private widget.ScrollPane Scroll;
    private widget.TextBox TACSN;
    private widget.TextBox TBodyPart;
    private widget.TextBox TDeskSeries;
    private widget.TextBox TDeskStudy;
    private widget.TextBox TInstitusi;
    private widget.TextBox TNama;
    private widget.TextBox TPatientID;
    private widget.TextBox TPerujuk;
    private widget.TextBox TTglLahir;
    private javax.swing.JDialog WindowTag;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.Label jLabel1;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel2;
    private widget.Label jLabel3;
    private widget.Label jLabel4;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private widget.Table tbTag;
    // End of variables declaration//GEN-END:variables

    public void setSeries(String Series){
        setToolbar();
        seriesid=Series;
        runBackground(() ->muatSeries(-1));
    }

    private void setToolbar(){
        java.awt.FlowLayout flow=(java.awt.FlowLayout)PanelAtas.getLayout();
        java.awt.Insets in=PanelAtas.getInsets();
        int lebar=internalFrame1.getWidth()-internalFrame1.getInsets().left-internalFrame1.getInsets().right;
        int maks=lebar-in.left-in.right-(flow.getHgap()*2),x=0,tinggibaris=0,tinggi=in.top+in.bottom+flow.getVgap();
        for(java.awt.Component c:PanelAtas.getComponents()){
            java.awt.Dimension d=c.getPreferredSize();
            if(x==0||x+d.width<=maks){
                x=x+(x>0?flow.getHgap():0)+d.width;
                tinggibaris=Math.max(tinggibaris,d.height);
            }else{
                tinggi=tinggi+tinggibaris+flow.getVgap();
                x=d.width;
                tinggibaris=d.height;
            }
        }
        tinggi=tinggi+tinggibaris+flow.getVgap();
        PanelAtas.setPreferredSize(new java.awt.Dimension(lebar,tinggi));
        PanelAtas.revalidate();
        PanelAtas.repaint();
    }

    public boolean isBerubah(){
        return berubah;
    }

    public String getSeries(){
        return seriesid;
    }

    public String getStudy(){
        return studyid;
    }

    private void muatSeries(final int pertahankan){
        final ArrayList<Gambar> baru=new ArrayList<>();
        try {
            root=mapper.readTree(http("GET","/series/"+seriesid,null,null));
            studyid=root.path("ParentStudy").asText();
            modalitas=root.path("MainDicomTags").path("Modality").asText();
            deskripsi=root.path("MainDicomTags").path("SeriesDescription").asText();
            response=mapper.readTree(http("GET","/studies/"+studyid,null,null));
            namapasien=response.path("PatientMainDicomTags").path("PatientName").asText().replace("^"," ").trim();
            idpasien=response.path("PatientMainDicomTags").path("PatientID").asText();
            tgllahir=response.path("PatientMainDicomTags").path("PatientBirthDate").asText();
            jk=response.path("PatientMainDicomTags").path("PatientSex").asText();
            tglstudy=response.path("MainDicomTags").path("StudyDate").asText();
            root=mapper.readTree(http("GET","/series/"+seriesid+"/instances",null,null));
            for(JsonNode list:root){
                Gambar g=new Gambar();
                g.id=list.path("ID").asText();
                g.nomor=angka(list.path("MainDicomTags").path("InstanceNumber").asText(),0);
                g.frames=Math.max(1,(int)angka(list.path("MainDicomTags").path("NumberOfFrames").asText(),1));
                g.data=new int[g.frames][];
                g.minraw=new int[g.frames];
                g.maxraw=new int[g.frames];
                g.akses=new long[g.frames];
                g.dimuat=new boolean[g.frames];
                g.anotasi=new ArrayList[g.frames];
                baru.add(g);
            }
            baru.sort((a,b) -> a.nomor!=b.nomor?Double.compare(a.nomor,b.nomor):a.id.compareTo(b.id));
        } catch (Exception e) {
            System.out.println("Notif : "+e);
            SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(null,"Gagal mengambil data series dari Orthanc..!!\n"+e.getMessage()));
        }
        SwingUtilities.invokeLater(() -> {
            for(Gambar g:daftar){
                g.data=null;
            }
            daftar.clear();
            daftar.addAll(baru);
            memori=0;
            jumlah=0;
            for(Gambar g:daftar){
                jumlah=jumlah+g.frames;
            }
            indeksgambar=new int[jumlah];
            indeksframe=new int[jumlah];
            i=0;
            for(int k=0;k<daftar.size();k++){
                for(int f=0;f<daftar.get(k).frames;f++){
                    indeksgambar[i]=k;
                    indeksframe[i]=f;
                    i++;
                }
            }
            for(int k=0;k<viewport.length;k++){
                viewport[k].indeks=k<jumlah?Math.max(0,Math.min(pertahankan>=0?viewport[k].indeks:k,jumlah-1)):-1;
                viewport[k].cache=null;
                viewport[k].terpilih=null;
                viewport[k].batal();
            }
            internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Olah Gambar DICOM "+namapasien+" ("+idpasien+"), "+modalitas+" "+deskripsi+" ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50,50,50)));
            LStatus.setText(" "+daftar.size()+" instance, "+jumlah+" gambar. Roda mouse: ganti gambar, Ctrl+roda: zoom, tombol kanan: W/L, tombol tengah: geser.");
            segarkan();
        });
    }

    private void tampilTag(Gambar g){
        try {
            root=mapper.readTree(http("GET","/instances/"+g.id+"/tags",null,null));
            response=mapper.readTree(http("GET","/instances/"+g.id+"/simplified-tags",null,null));
            final ArrayList<Object[]> baris=new ArrayList<>();
            root.fieldNames().forEachRemaining(kunci -> {
                JsonNode n=root.path(kunci);
                if(n.path("Type").asText().equals("Sequence")){
                    baris.add(new Object[]{kunci,n.path("Name").asText(),"(Sequence, "+n.path("Value").size()+" item)"});
                }else{
                    baris.add(new Object[]{kunci,n.path("Name").asText(),n.path("Value").asText()});
                }
            });
            final JsonNode tag=response;
            SwingUtilities.invokeLater(() -> {
                Valid.tabelKosong(tabModeTag);
                for(Object[] b:baris){
                    tabModeTag.addRow(b);
                }
                TNama.setText(tag.path("PatientName").asText());
                TPatientID.setText(tag.path("PatientID").asText());
                TTglLahir.setText(tag.path("PatientBirthDate").asText());
                CmbJk.setSelectedItem(tag.path("PatientSex").asText().equals("")?"O":tag.path("PatientSex").asText());
                TACSN.setText(tag.path("AccessionNumber").asText());
                TDeskStudy.setText(tag.path("StudyDescription").asText());
                TPerujuk.setText(tag.path("ReferringPhysicianName").asText());
                TInstitusi.setText(tag.path("InstitutionName").asText());
                TDeskSeries.setText(tag.path("SeriesDescription").asText());
                TBodyPart.setText(tag.path("BodyPartExamined").asText());
                tbTag.putClientProperty("tagawal",tag);
                WindowTag.setSize(internalFrame1.getWidth()-40,internalFrame1.getHeight()-40);
                WindowTag.setLocationRelativeTo(internalFrame1);
                WindowTag.setVisible(true);
                TNama.requestFocus();
            });
        } catch (Exception e) {
            System.out.println("Notif : "+e);
            SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(null,"Gagal mengambil tag DICOM..!!\n"+e.getMessage()));
        }
    }

    private void simpanTag(){
        JsonNode awal=(JsonNode)tbTag.getClientProperty("tagawal");
        if(awal==null){
            return;
        }
        if(TNama.getText().trim().equals("")){
            Valid.textKosong(TNama,"Nama Pasien");
        }else if(TPatientID.getText().trim().equals("")){
            Valid.textKosong(TPatientID,"Patient ID");
        }else if(!tanggalValid(TTglLahir.getText().trim())){
            JOptionPane.showMessageDialog(null,"Tgl.Lahir harus tanggal yang benar dan tidak melebihi hari ini, format yyyymmdd, contoh 19800131..!!");
            TTglLahir.requestFocus();
        }else if(adaEdit()){
            JOptionPane.showMessageDialog(null,"Masih ada perubahan gambar yang belum disimpan. Simpan atau reset dulu gambarnya..!!");
        }else{
            final String uidseries=awal.path("SeriesInstanceUID").asText();
            final String idlama=awal.path("PatientID").asText();
            final String idbaru=TPatientID.getText().trim();
            final ObjectNode pasien=mapper.createObjectNode();
            final ObjectNode study=mapper.createObjectNode();
            final ObjectNode series=mapper.createObjectNode();
            tambahGanti(pasien,"PatientName",awal,TNama.getText().trim());
            tambahGanti(pasien,"PatientBirthDate",awal,TTglLahir.getText().trim());
            tambahGanti(pasien,"PatientSex",awal,(awal.path("PatientSex").asText().equals("")&&CmbJk.getSelectedItem().toString().equals("O"))?"":CmbJk.getSelectedItem().toString());
            tambahGanti(study,"AccessionNumber",awal,TACSN.getText().trim());
            tambahGanti(study,"StudyDescription",awal,TDeskStudy.getText().trim());
            tambahGanti(study,"ReferringPhysicianName",awal,TPerujuk.getText().trim());
            tambahGanti(study,"InstitutionName",awal,TInstitusi.getText().trim());
            tambahGanti(series,"SeriesDescription",awal,TDeskSeries.getText().trim());
            tambahGanti(series,"BodyPartExamined",awal,TBodyPart.getText().trim());
            if(idbaru.equals(idlama)&&pasien.size()==0&&study.size()==0&&series.size()==0){
                JOptionPane.showMessageDialog(null,"Tidak ada tag yang diubah..!!");
                return;
            }
            WindowTag.dispose();
            runBackground(() ->{
                menyimpan=true;
                try {
                    String pesan;
                    boolean ubahpasien=false;
                    String idpasienorthanc=mapper.readTree(http("GET","/studies/"+studyid,null,null)).path("ParentPatient").asText();
                    if(!idbaru.equals(idlama)){
                        //Patient ID baru yang sudah ada di Orthanc: study dipindah ke pasien itu dan data pasien wajib sama dengan data pasien tersebut
                        ObjectNode cari=mapper.createObjectNode();
                        cari.put("Level","Patient");
                        cari.put("Expand",true);
                        cari.putObject("Query").put("PatientID",idbaru);
                        JsonNode tujuan=null;
                        for(JsonNode list:mapper.readTree(http("POST","/tools/find",mapper.writeValueAsBytes(cari),"application/json"))){
                            if(list.path("MainDicomTags").path("PatientID").asText().equals(idbaru)){
                                tujuan=list.path("MainDicomTags");
                            }
                        }
                        study.put("PatientID",idbaru);
                        if(tujuan!=null){
                            study.put("PatientName",tujuan.path("PatientName").asText());
                            study.put("PatientBirthDate",tujuan.path("PatientBirthDate").asText());
                            study.put("PatientSex",tujuan.path("PatientSex").asText());
                            pesan="Patient ID "+idbaru+" sudah ada di Orthanc atas nama "+tujuan.path("PatientName").asText().replace("^"," ")+".\nStudy ini akan dipindah ke pasien tersebut, nama, tgl.lahir dan J.K. mengikuti data pasien itu.\nLanjutkan?";
                        }else{
                            study.put("PatientName",TNama.getText().trim());
                            study.put("PatientBirthDate",TTglLahir.getText().trim());
                            study.put("PatientSex",CmbJk.getSelectedItem().toString());
                            pesan="Study ini akan dipindah ke Patient ID baru "+idbaru+".\nLanjutkan?";
                        }
                    }else if(pasien.size()>0&&mapper.readTree(http("GET","/patients/"+idpasienorthanc,null,null)).path("Studies").size()>1){
                        //pasien punya beberapa study, data pasien hanya bisa diganti di level pasien
                        ubahpasien=true;
                        pesan="Pasien ini punya beberapa study di Orthanc.\nPerubahan nama, tgl.lahir dan J.K. akan diterapkan ke seluruh study pasien ini.\nLanjutkan?";
                    }else{
                        study.setAll(pasien);
                        pesan="Tag yang diubah akan menggantikan data lama di Orthanc untuk "+(study.size()>0?"seluruh study":"series")+" ini.\nLanjutkan?";
                    }
                    final String tanya=pesan;
                    final int[] jawab={JOptionPane.NO_OPTION};
                    SwingUtilities.invokeAndWait(() -> jawab[0]=JOptionPane.showConfirmDialog(null,tanya,"Konfirmasi",JOptionPane.YES_NO_OPTION));
                    if(jawab[0]!=JOptionPane.YES_OPTION){
                        return;
                    }
                    if(series.size()>0){
                        tampilStatus("Mengubah tag series...");
                        http("POST","/series/"+seriesid+"/modify",perintahModify(series,"SeriesInstanceUID"),"application/json");
                    }
                    if(ubahpasien){
                        tampilStatus("Mengubah data pasien...");
                        pasien.put("PatientID",idlama);
                        http("POST","/patients/"+idpasienorthanc+"/modify",perintahModify(pasien,"StudyInstanceUID","SeriesInstanceUID"),"application/json");
                    }
                    if(study.size()>0){
                        tampilStatus("Mengubah tag study...");
                        http("POST","/studies/"+studyid+"/modify",perintahModify(study,"StudyInstanceUID","SeriesInstanceUID"),"application/json");
                    }
                    root=mapper.readTree(http("POST","/tools/lookup",uidseries.getBytes(StandardCharsets.UTF_8),"text/plain"));
                    for(JsonNode list:root){
                        if(list.path("Type").asText().equals("Series")){
                            seriesid=list.path("ID").asText();
                        }
                    }
                    berubah=true;
                    muatSeries(1);
                    SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(null,"Tag DICOM berhasil diganti di Orthanc..!!"));
                } catch (Exception e) {
                    System.out.println("Notif : "+e);
                    SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(null,"Gagal mengubah tag di Orthanc..!!\n"+e.getMessage()));
                } finally {
                    menyimpan=false;
                }
            });
        }
    }

    private boolean tanggalValid(String tanggal){
        if(tanggal.equals("")){
            return true;
        }
        if(!tanggal.matches("\\d{8}")){
            return false;
        }
        try {
            SimpleDateFormat format=new SimpleDateFormat("yyyyMMdd");
            format.setLenient(false);
            return !format.parse(tanggal).after(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    private void tambahGanti(ObjectNode ganti,String nama,JsonNode awal,String nilai){
        if(!awal.path(nama).asText().equals(nilai)){
            ganti.put(nama,nilai);
        }
    }

    private byte[] perintahModify(ObjectNode ganti,String... pertahankan) throws Exception{
        ObjectNode perintah=mapper.createObjectNode();
        perintah.set("Replace",ganti);
        ArrayNode tetap=perintah.putArray("Keep");
        for(String uid:pertahankan){
            tetap.add(uid);
        }
        perintah.put("KeepSource",false);
        perintah.put("Force",true);
        return mapper.writeValueAsBytes(perintah);
    }

    private boolean adaEdit(){
        for(Gambar g:daftar){
            if(g.diedit()){
                return true;
            }
        }
        return false;
    }

    private void simpan(){
        if(ceksukses){
            JOptionPane.showMessageDialog(null,"Masih ada proses yang berjalan, tunggu sebentar..!!");
            return;
        }
        hentikanCine();
        ArrayList<Gambar> pilih=new ArrayList<>();
        boolean adaanotasi=false,adawl=false;
        for(Gambar g:daftar){
            if(g.diedit()){
                pilih.add(g);
            }
            if(g.punyaAnotasi()){
                adaanotasi=true;
            }
            if(g.wlubah&&g.spp==1){
                adawl=true;
            }
        }
        boolean tanam=false;
        if(adaanotasi){
            int jawab=JOptionPane.showConfirmDialog(null,"Tanamkan anotasi dan hasil pengukuran ke dalam gambar?\nJika Tidak, anotasi tidak ikut disimpan.","Konfirmasi",JOptionPane.YES_NO_CANCEL_OPTION);
            if(jawab==JOptionPane.CANCEL_OPTION||jawab==JOptionPane.CLOSED_OPTION){
                return;
            }
            tanam=jawab==JOptionPane.YES_OPTION;
            if(!tanam){
                pilih.clear();
                for(Gambar g:daftar){
                    if(g.ops.size()>0||g.kalibrasi){
                        pilih.add(g);
                    }
                }
            }
        }
        if(pilih.isEmpty()&&adawl){
            if(JOptionPane.showConfirmDialog(null,"Tidak ada gambar yang diedit. Simpan window/level saat ini ke semua gambar series ini?","Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
                for(Gambar g:daftar){
                    if(g.wlubah&&g.spp==1){
                        pilih.add(g);
                    }
                }
            }
        }
        if(pilih.isEmpty()){
            JOptionPane.showMessageDialog(null,"Tidak ada perubahan yang perlu disimpan..!!");
            return;
        }
        if(JOptionPane.showConfirmDialog(null,pilih.size()+" instance akan dikirim ke Orthanc sebagai instance baru, lalu instance lama DIHAPUS.\nLanjutkan?","Konfirmasi",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION){
            return;
        }
        final ArrayList<Salinan> salinan=new ArrayList<>();
        for(Gambar g:pilih){
            salinan.add(new Salinan(g,tanam));
        }
        runBackground(() ->{
            menyimpan=true;
            try {
                kirim(salinan);
            } finally {
                menyimpan=false;
            }
        });
    }

    private void kirim(ArrayList<Salinan> salinan){
        int sukses=0;
        String gagal="";
        for(int k=0;k<salinan.size();k++){
            Salinan s=salinan.get(k);
            try {
                tampilStatus("Menyimpan gambar "+(k+1)+" dari "+salinan.size()+"...");
                s.lengkapi();
                if(s.spp==1&&s.bitsallocated>16){
                    throw new Exception("BitsAllocated "+s.bitsallocated+" belum didukung");
                }
                byte[] asli=http("POST","/instances/"+s.id+"/modify","{\"Transcode\":\"1.2.840.10008.1.2.1\",\"Force\":true}".getBytes(StandardCharsets.UTF_8),"application/json");
                ArrayList<Elemen> meta=new ArrayList<>();
                ArrayList<Elemen> ds=new ArrayList<>();
                baca(asli,meta,ds);
                asli=null;
                aturOverlay(s,ds);
                ByteArrayOutputStream piksel=new ByteArrayOutputStream();
                for(int f=0;f<s.frames;f++){
                    tampilStatus("Menyimpan gambar "+(k+1)+" dari "+salinan.size()+", frame "+(f+1)+" dari "+s.frames+"...");
                    int[] d=s.data[f];
                    if(d==null){
                        d=ambilFrame(s.g,f);
                        int[] ukuran={s.cols,s.rows};
                        for(int[] op:s.ops){
                            d=transformasi(d,ukuran,op);
                        }
                    }
                    if(d.length==0||d.length!=s.rowse*s.colse){
                        throw new Exception("Ukuran gambar tidak sesuai, gambar lama tidak dihapus");
                    }
                    if(s.tanam&&s.anotasi[f]!=null&&s.anotasi[f].size()>0){
                        d=d.clone();
                        tanamAnotasi(s,f,d);
                    }
                    tulisPiksel(s,d,piksel);
                }
                if(piksel.size()%2==1){
                    piksel.write(0);
                }
                aturTag(s,meta,ds,piksel.toByteArray());
                piksel=null;
                byte[] hasil=tulis(meta,ds);
                meta.clear();
                ds.clear();
                JsonNode r=mapper.readTree(http("POST","/instances",hasil,"application/dicom"));
                hasil=null;
                if(r.path("Status").asText().equals("Success")&&!r.path("ID").asText().equals(s.id)){
                    sukses++;
                    try {
                        http("DELETE","/instances/"+s.id,null,null);
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                        gagal=gagal+"\n- Instance baru tersimpan, tetapi instance lama "+s.id+" gagal dihapus : "+e.getMessage();
                    }
                }else{
                    gagal=gagal+"\n- Instance "+s.id+" : "+r.path("Status").asText();
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
                gagal=gagal+"\n- Instance "+s.id+" : "+e.getMessage();
            }
        }
        if(sukses>0){
            berubah=true;
        }
        final int jml=sukses;
        final String pesan=gagal;
        muatSeries(1);
        SwingUtilities.invokeLater(() -> {
            if(pesan.equals("")){
                JOptionPane.showMessageDialog(null,jml+" instance berhasil diganti di Orthanc..!!");
            }else{
                JOptionPane.showMessageDialog(null,jml+" instance berhasil diganti, sebagian gagal :"+pesan);
            }
        });
    }

    private void tulisPiksel(Salinan s,int[] d,ByteArrayOutputStream out){
        byte[] b;
        if(s.spp==3){
            b=new byte[d.length*3];
            for(int p=0;p<d.length;p++){
                b[p*3]=(byte)(d[p]>>16);
                b[p*3+1]=(byte)(d[p]>>8);
                b[p*3+2]=(byte)d[p];
            }
        }else if(s.bitsallocated<=8){
            b=new byte[d.length];
            for(int p=0;p<d.length;p++){
                b[p]=(byte)d[p];
            }
        }else{
            b=new byte[d.length*2];
            for(int p=0;p<d.length;p++){
                b[p*2]=(byte)d[p];
                b[p*2+1]=(byte)(d[p]>>8);
            }
        }
        out.write(b,0,b.length);
    }

    private void aturTag(Salinan s,ArrayList<Elemen> meta,ArrayList<Elemen> ds,byte[] piksel){
        String uid="2.25."+new BigInteger(UUID.randomUUID().toString().replace("-",""),16).toString();
        String sekarang=new SimpleDateFormat("yyyyMMdd").format(new Date());
        String jam=new SimpleDateFormat("HHmmss").format(new Date());
        String proses="";
        for(int[] op:s.ops){
            switch (op[0]) {
                case PUTARKANAN:
                    proses=proses+", putar kanan";
                    break;
                case PUTARKIRI:
                    proses=proses+", putar kiri";
                    break;
                case FLIPH:
                    proses=proses+", flip horizontal";
                    break;
                case FLIPV:
                    proses=proses+", flip vertikal";
                    break;
                default:
                    proses=proses+", crop";
                    break;
            }
        }
        if(s.kalibrasi){
            proses=proses+", kalibrasi";
        }
        if(s.tanam&&s.punyaanotasi){
            proses=proses+", anotasi";
        }
        if(s.wlubah&&s.spp==1){
            proses=proses+", window/level";
        }
        proses=proses.equals("")?"":proses.substring(2);
        String catatan="Diolah di SIMRS Khanza ("+proses+") oleh "+akses.getkode()+" "+sekarang+" "+jam+", mengganti SOPInstanceUID "+s.uidlama;
        set(meta,0x00020003,"UI",teks(uid,true));
        set(meta,0x00020010,"UI",teks("1.2.840.10008.1.2.1",true));
        hapus(meta,0x00020000);
        set(ds,0x00080018,"UI",teks(uid,true));
        set(ds,0x00080012,"DA",teks(sekarang,false));
        set(ds,0x00080013,"TM",teks(jam,false));
        String tipe=nilaiTeks(ds,0x00080008);
        if(tipe.equals("")){
            tipe="DERIVED\\SECONDARY";
        }else if(tipe.startsWith("ORIGINAL")){
            tipe="DERIVED"+tipe.substring(8);
        }else if(!tipe.startsWith("DERIVED")){
            tipe="DERIVED\\"+tipe;
        }
        set(ds,0x00080008,"CS",teks(tipe,false));
        set(ds,0x00082111,"ST",teks(potong(catatan,1024),false));
        String komentar=nilaiTeks(ds,0x00204000);
        set(ds,0x00204000,"LT",teks(potong(komentar.equals("")?catatan:komentar+" | "+catatan,10240),false));
        set(ds,0x00280010,"US",us(s.rowse));
        set(ds,0x00280011,"US",us(s.colse));
        if(s.spp==3){
            set(ds,0x00280002,"US",us(3));
            set(ds,0x00280004,"CS",teks("RGB",false));
            set(ds,0x00280006,"US",us(0));
            set(ds,0x00280100,"US",us(8));
            set(ds,0x00280101,"US",us(8));
            set(ds,0x00280102,"US",us(7));
            set(ds,0x00280103,"US",us(0));
            for(int t:new int[]{0x00281101,0x00281102,0x00281103,0x00281199,0x00281201,0x00281202,0x00281203,0x00281221,0x00281222,0x00281223}){
                hapus(ds,t);
            }
        }else{
            set(ds,0x00280002,"US",us(1));
            if(s.wlubah){
                set(ds,0x00281050,"DS",teks(ds(s.wc),false));
                set(ds,0x00281051,"DS",teks(ds(Math.max(1,s.ww)),false));
                hapus(ds,0x00281055);
                hapus(ds,0x00283010);
            }
        }
        hapus(ds,0x00280106);
        hapus(ds,0x00280107);
        if(s.tanam&&s.punyaanotasi){
            set(ds,0x00280301,"CS",teks("YES",false));
        }
        double[] spasi=s.spasiBaru();
        if(spasi!=null){
            if(cari(ds,0x00280030)>=0||s.kalibrasi){
                set(ds,0x00280030,"DS",teks(ds(spasi[0])+"\\"+ds(spasi[1]),false));
            }
            if(cari(ds,0x00181164)>=0&&!s.kalibrasi){
                double[] imager=s.imagerBaru(nilaiTeks(ds,0x00181164));
                if(imager!=null){
                    set(ds,0x00181164,"DS",teks(ds(imager[0])+"\\"+ds(imager[1]),false));
                }
            }
        }
        if(s.kalibrasi){
            set(ds,0x00280A02,"CS",teks("GEOMETRY",false));
            set(ds,0x00280A04,"LO",teks("Kalibrasi manual SIMRS Khanza",false));
        }
        if(s.ops.size()>0){
            double[][] geo=s.geometriBaru(nilaiTeks(ds,0x00200037),nilaiTeks(ds,0x00200032));
            if(geo!=null){
                set(ds,0x00200037,"DS",teks(ds(geo[0][0])+"\\"+ds(geo[0][1])+"\\"+ds(geo[0][2])+"\\"+ds(geo[1][0])+"\\"+ds(geo[1][1])+"\\"+ds(geo[1][2]),false));
                set(ds,0x00200032,"DS",teks(ds(geo[2][0])+"\\"+ds(geo[2][1])+"\\"+ds(geo[2][2]),false));
            }
        }
        set(ds,0x7FE00010,(s.spp==1&&s.bitsallocated>8)?"OW":"OB",piksel);
    }

    //overlay (group 60xx) harus ikut diputar, dibalik dan dipotong supaya tetap pas dengan gambarnya
    private void aturOverlay(Salinan s,ArrayList<Elemen> ds) throws Exception{
        if(s.ops.isEmpty()){
            return;
        }
        for(int grup=0x60000000;grup<=0x601E0000;grup=grup+0x00020000){
            int data=cari(ds,grup|0x3000);
            if(data<0){
                continue;
            }
            int baris=nilaiUS(ds,grup|0x0010,0),kolom=nilaiUS(ds,grup|0x0011,0);
            byte[] lama=ds.get(data).nilai;
            int asal=cari(ds,grup|0x0050);
            boolean diawal=asal<0||(ds.get(asal).nilai.length>=4&&u16(ds.get(asal).nilai,0)==1&&u16(ds.get(asal).nilai,2)==1);
            int jml=(baris==0||kolom==0)?0:(int)(lama.length*8L/((long)baris*kolom));
            if(baris!=s.rows||kolom!=s.cols||!diawal||jml<1){
                throw new Exception("Overlay DICOM tidak seukuran gambar, belum didukung");
            }
            int k=cari(ds,grup|0x0015);
            jml=Math.min(jml,k<0?1:Math.max(1,(int)angka(nilaiTeks(ds,grup|0x0015),1)));
            byte[] baru=new byte[(int)(((long)s.rowse*s.colse*jml+15)/16*2)];
            for(int f=0;f<jml;f++){
                int[] bit=new int[baris*kolom];
                long mulai=(long)f*bit.length;
                for(int p=0;p<bit.length;p++){
                    bit[p]=(lama[(int)((mulai+p)>>3)]>>((mulai+p)&7))&1;
                }
                int[] ukuran={kolom,baris};
                for(int[] op:s.ops){
                    bit=transformasi(bit,ukuran,op);
                }
                mulai=(long)f*bit.length;
                for(int p=0;p<bit.length;p++){
                    if(bit[p]==1){
                        baru[(int)((mulai+p)>>3)]|=(byte)(1<<((mulai+p)&7));
                    }
                }
            }
            set(ds,grup|0x3000,"OW",baru);
            set(ds,grup|0x0010,"US",us(s.rowse));
            set(ds,grup|0x0011,"US",us(s.colse));
        }
    }

    private void tanamAnotasi(Salinan s,int f,int[] d){
        int w=s.colse,h=s.rowse;
        BufferedImage ov=new BufferedImage(w,h,BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2=ov.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        float tebal=Math.max(1f,Math.min(w,h)/300f);
        float huruf=Math.max(10f,Math.min(w,h)/40f);
        for(Anotasi a:s.anotasi[f]){
            lukisAnotasi(g2,a,s.ukur,d,w,h,new AffineTransform(),tebal,huruf,false);
        }
        g2.dispose();
        int[] o=ov.getRGB(0,0,w,h,null,0,w);
        double hi,lo;
        if(s.spp==1){
            hi=((s.wc+s.ww/2.0)-s.intercept)/s.slope;
            lo=((s.wc-s.ww/2.0)-s.intercept)/s.slope;
            if(s.photometric.equals("MONOCHROME1")){
                double t=hi;
                hi=lo;
                lo=t;
            }
            hi=Math.max(s.minrep,Math.min(s.maxrep,hi));
            lo=Math.max(s.minrep,Math.min(s.maxrep,lo));
        }else{
            hi=0;
            lo=0;
        }
        for(int p=0;p<o.length;p++){
            int a=(o[p]>>>24);
            if(a==0){
                continue;
            }
            double al=a/255.0;
            int r=(o[p]>>16)&255,gg=(o[p]>>8)&255,b=o[p]&255;
            if(s.spp==3){
                int dr=(d[p]>>16)&255,dg=(d[p]>>8)&255,db=d[p]&255;
                d[p]=((int)Math.round(dr*(1-al)+r*al)<<16)|((int)Math.round(dg*(1-al)+gg*al)<<8)|(int)Math.round(db*(1-al)+b*al);
            }else{
                double target=(r*0.299+gg*0.587+b*0.114)>=128?hi:lo;
                d[p]=(int)Math.round(d[p]*(1-al)+target*al);
            }
        }
    }

    private void ubahGeometri(int op,int x0,int y0,int w0,int h0){
        if(ceksukses||aktif==null||aktif.gambar()==null){
            return;
        }
        Gambar g=aktif.gambar();
        if(!g.meta){
            JOptionPane.showMessageDialog(null,"Gambar masih dimuat, tunggu sebentar..!!");
            return;
        }
        int[] op2={op,x0,y0,w0,h0};
        int[] ukuran={g.colse,g.rowse};
        for(int f=0;f<g.frames;f++){
            if(g.data[f]!=null){
                int[] uk={g.colse,g.rowse};
                memori=memori-g.data[f].length;
                g.data[f]=transformasi(g.data[f],uk,op2);
                memori=memori+g.data[f].length;
            }
            if(g.anotasi[f]!=null){
                for(Anotasi a:g.anotasi[f]){
                    for(int p=0;p<a.x.length;p++){
                        double x=a.x[p],y=a.y[p];
                        switch (op) {
                            case PUTARKANAN:
                                a.x[p]=ukuran[1]-y;
                                a.y[p]=x;
                                break;
                            case PUTARKIRI:
                                a.x[p]=y;
                                a.y[p]=ukuran[0]-x;
                                break;
                            case FLIPH:
                                a.x[p]=ukuran[0]-x;
                                break;
                            case FLIPV:
                                a.y[p]=ukuran[1]-y;
                                break;
                            default:
                                a.x[p]=x-x0;
                                a.y[p]=y-y0;
                                break;
                        }
                    }
                }
            }
        }
        g.ops.add(op2);
        g.ukur.ubah(op2,ukuran);
        g.colse=op==PUTARKANAN||op==PUTARKIRI?ukuran[1]:(op==POTONG?w0:ukuran[0]);
        g.rowse=op==PUTARKANAN||op==PUTARKIRI?ukuran[0]:(op==POTONG?h0:ukuran[1]);
        g.versi++;
        segarkan();
    }

    private static int[] transformasi(int[] a,int[] ukuran,int[] op){
        int w=ukuran[0],h=ukuran[1];
        int[] b;
        switch (op[0]) {
            case PUTARKANAN:
                b=new int[w*h];
                for(int y=0;y<w;y++){
                    for(int x=0;x<h;x++){
                        b[y*h+x]=a[(h-1-x)*w+y];
                    }
                }
                ukuran[0]=h;
                ukuran[1]=w;
                break;
            case PUTARKIRI:
                b=new int[w*h];
                for(int y=0;y<w;y++){
                    for(int x=0;x<h;x++){
                        b[y*h+x]=a[x*w+(w-1-y)];
                    }
                }
                ukuran[0]=h;
                ukuran[1]=w;
                break;
            case FLIPH:
                b=new int[w*h];
                for(int y=0;y<h;y++){
                    for(int x=0;x<w;x++){
                        b[y*w+x]=a[y*w+(w-1-x)];
                    }
                }
                break;
            case FLIPV:
                b=new int[w*h];
                for(int y=0;y<h;y++){
                    System.arraycopy(a,(h-1-y)*w,b,y*w,w);
                }
                break;
            default:
                b=new int[op[3]*op[4]];
                for(int y=0;y<op[4];y++){
                    System.arraycopy(a,(y+op[2])*w+op[1],b,y*op[3],op[3]);
                }
                ukuran[0]=op[3];
                ukuran[1]=op[4];
                break;
        }
        return b;
    }

    private void terapkanPreset(int pilihan){
        Gambar ga=aktif.gambar();
        if(ga==null||!ga.meta){
            return;
        }
        for(Gambar g:daftar){
            if(g.spp!=ga.spp){
                continue;
            }
            switch (pilihan) {
                case 0:
                    g.wlDefault();
                    break;
                case 1:
                    g.wlOtomatis();
                    break;
                default:
                    String[] p=CmbPreset.getSelectedItem().toString().replaceAll(".*\\((.*)\\)","$1").split("/");
                    g.wc=angka(p[0],0);
                    g.ww=angka(p[1],1);
                    g.wlubah=true;
                    break;
            }
            g.versi++;
        }
        segarkan();
    }

    private void hapusAnotasi(){
        if(ceksukses||aktif==null||aktif.gambar()==null){
            return;
        }
        Gambar g=aktif.gambar();
        int f=aktif.frame();
        if(aktif.terpilih!=null&&g.anotasi[f]!=null){
            g.anotasi[f].remove(aktif.terpilih);
            aktif.terpilih=null;
        }else if(g.anotasi[f]!=null&&g.anotasi[f].size()>0){
            if(JOptionPane.showConfirmDialog(null,"Hapus semua anotasi di gambar ini?","Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
                g.anotasi[f].clear();
            }
        }
        segarkan();
    }

    private void hentikanCine(){
        if(cine.isRunning()){
            cine.stop();
            BtnCine.setIcon(ikoncine);
            BtnCine.setText("Cine");
            BtnCine.setToolTipText("Cine : putar/stop gambar berurutan");
        }
    }

    private void setMode(int m,widget.Button tombol){
        mode=m;
        for(widget.Button b:new widget.Button[]{BtnPilih,BtnGeser,BtnZoom,BtnWL,BtnKaca,BtnProbe,BtnGaris,BtnSudut,BtnCobb,BtnKotak,BtnElips,BtnKalibrasi,BtnTeks,BtnPanah,BtnPenanda,BtnCrop}){
            b.setGlassColor(b==tombol?WARNAAKTIF:WARNATOMBOL);
            b.repaint();
        }
        for(Viewport v:viewport){
            v.batal();
            v.setCursor(m==GESER?Cursor.getPredefinedCursor(Cursor.MOVE_CURSOR):(m==PILIH?Cursor.getDefaultCursor():Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR)));
        }
        LStatus.setText(" Mode : "+tombol.getToolTipText());
    }

    private void aturLayout(int baris,int kolom){
        int awal=aktif!=null?aktif.indeks:0;
        PanelGambar.removeAll();
        PanelGambar.setLayout(new GridLayout(baris,kolom,2,2));
        viewport=new Viewport[baris*kolom];
        for(int k=0;k<viewport.length;k++){
            viewport[k]=new Viewport();
            viewport[k].indeks=awal+k<jumlah?Math.max(0,awal+k):-1;
            PanelGambar.add(viewport[k]);
        }
        aktif=viewport[0];
        setMode(mode,tombolMode());
        PanelGambar.revalidate();
        PanelGambar.repaint();
        if(getRootPane().getActionMap().get("hapus")==null){
            pasangTombol("DELETE","hapus",() -> hapusAnotasi());
            pasangTombol("ESCAPE","batal",() -> {for(Viewport v:viewport){v.batal();v.repaint();}});
            pasangTombol("PAGE_UP","sebelum",() -> BtnSebelumActionPerformed(null));
            pasangTombol("UP","sebelum2",() -> BtnSebelumActionPerformed(null));
            pasangTombol("PAGE_DOWN","berikut",() -> BtnBerikutActionPerformed(null));
            pasangTombol("DOWN","berikut2",() -> BtnBerikutActionPerformed(null));
        }
    }

    private widget.Button tombolMode(){
        switch (mode) {
            case ZOOM: return BtnZoom;
            case WL: return BtnWL;
            case KACA: return BtnKaca;
            case PILIH: return BtnPilih;
            case PROBE: return BtnProbe;
            case GARIS: return BtnGaris;
            case SUDUT: return BtnSudut;
            case COBB: return BtnCobb;
            case KOTAK: return BtnKotak;
            case ELIPS: return BtnElips;
            case TEKS: return BtnTeks;
            case PANAH: return BtnPanah;
            case PENANDA: return BtnPenanda;
            case CROP: return BtnCrop;
            case KALIBRASI: return BtnKalibrasi;
            default: return BtnGeser;
        }
    }

    private void pasangTombol(String tombol,String nama,Runnable aksi){
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke(tombol),nama);
        getRootPane().getActionMap().put(nama,new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                if(java.awt.KeyboardFocusManager.getCurrentKeyboardFocusManager().getFocusOwner() instanceof javax.swing.text.JTextComponent||WindowTag.isVisible()){
                    return;
                }
                aksi.run();
            }
        });
    }

    private void segarkan(){
        for(Viewport v:viewport){
            v.repaint();
        }
    }

    private void tampilStatus(String teks){
        SwingUtilities.invokeLater(() -> LStatus.setText(" "+teks));
    }

    private void muatFrame(final Gambar g,final int f){
        if(g.dimuat[f]||g.data[f]!=null){
            return;
        }
        g.dimuat[f]=true;
        try {
            executor.submit(() -> {
                try {
                    final int[] d=ambilFrame(g,f);
                    SwingUtilities.invokeLater(() -> simpanFrame(g,f,d));
                } catch (Exception e) {
                    System.out.println("Notif : "+e);
                    SwingUtilities.invokeLater(() -> {
                        g.gagal="Gagal memuat : "+e.getMessage();
                        segarkan();
                    });
                }
            });
        } catch (RejectedExecutionException e) {
            g.dimuat[f]=false;
        }
    }

    private void simpanFrame(Gambar g,int f,int[] d){
        if(g.data==null){
            return;
        }
        int[] ukuran={g.cols,g.rows};
        for(int[] op:g.ops){
            d=transformasi(d,ukuran,op);
        }
        int mn=Integer.MAX_VALUE,mx=Integer.MIN_VALUE;
        if(g.spp==1){
            for(int v:d){
                if(v<mn){mn=v;}
                if(v>mx){mx=v;}
            }
        }else{
            mn=0;
            mx=255;
        }
        g.minraw[f]=mn;
        g.maxraw[f]=mx;
        g.data[f]=d;
        g.dimuat[f]=false;
        g.akses[f]=++jamakses;
        if(!g.punyawl&&!g.wlubah){
            g.wcawal=(mn+mx)/2.0*g.slope+g.intercept;
            g.wwawal=Math.max(1,(mx-mn)*g.slope);
            g.wc=g.wcawal;
            g.ww=g.wwawal;
            g.punyawl=true;
        }
        memori=memori+d.length;
        if(memori>BATASMEMORI){
            buangCache();
        }
        g.versi++;
        segarkan();
    }

    private void buangCache(){
        while(memori>BATASMEMORI*3/4){
            Gambar gb=null;
            int fb=-1;
            long terlama=Long.MAX_VALUE;
            for(Gambar g:daftar){
                for(int f=0;f<g.frames;f++){
                    if(g.data[f]!=null&&g.akses[f]<terlama&&!tampil(g,f)){
                        terlama=g.akses[f];
                        gb=g;
                        fb=f;
                    }
                }
            }
            if(gb==null){
                return;
            }
            memori=memori-gb.data[fb].length;
            gb.data[fb]=null;
        }
    }

    private boolean tampil(Gambar g,int f){
        for(Viewport v:viewport){
            if(v.gambar()==g&&v.frame()==f){
                return true;
            }
        }
        return false;
    }

    private void bacaMeta(Gambar g) throws Exception{
        JsonNode t=mapper.readTree(http("GET","/instances/"+g.id+"/simplified-tags",null,null));
        g.rows=(int)angka(t.path("Rows").asText(),0);
        g.cols=(int)angka(t.path("Columns").asText(),0);
        g.spp=(int)angka(t.path("SamplesPerPixel").asText(),1)==3?3:1;
        g.bitsallocated=(int)angka(t.path("BitsAllocated").asText(),16);
        g.bitsstored=(int)angka(t.path("BitsStored").asText(),g.bitsallocated);
        g.pixelrep=(int)angka(t.path("PixelRepresentation").asText(),0);
        g.photometric=t.path("PhotometricInterpretation").asText().trim();
        if(g.photometric.startsWith("PALETTE")){
            g.spp=3;
        }
        g.slope=angka(t.path("RescaleSlope").asText(),1);
        g.intercept=angka(t.path("RescaleIntercept").asText(),0);
        if(g.slope==0){
            g.slope=1;
        }
        g.modalitas=t.path("Modality").asText();
        g.uid=t.path("SOPInstanceUID").asText();
        double[] ps=angkaDaftar(t.path("PixelSpacing").asText());
        if(ps.length<2){
            ps=angkaDaftar(t.path("ImagerPixelSpacing").asText());
        }
        if(ps.length>=2&&ps[0]>0&&ps[1]>0){
            g.ukur.baris=ps[0];
            g.ukur.kolom=ps[1];
        }
        g.ukur.barisawal=g.ukur.baris;
        g.ukur.kolomawal=g.ukur.kolom;
        double[] wc=angkaDaftar(t.path("WindowCenter").asText());
        double[] ww=angkaDaftar(t.path("WindowWidth").asText());
        if(wc.length>0&&ww.length>0&&ww[0]>0){
            g.wcawal=wc[0];
            g.wwawal=ww[0];
            g.punyawl=true;
        }else if(g.spp==3){
            g.wcawal=127.5;
            g.wwawal=255;
            g.punyawl=true;
        }
        if(g.spp==1&&g.pixelrep==1){
            g.minrep=-(1<<(Math.min(16,g.bitsstored)-1));
            g.maxrep=(1<<(Math.min(16,g.bitsstored)-1))-1;
        }else{
            g.minrep=0;
            g.maxrep=(1<<Math.min(16,g.spp==3?8:g.bitsstored))-1;
        }
        g.ukur.ct=g.modalitas.equals("CT");
        g.ukur.slope=g.slope;
        g.ukur.intercept=g.intercept;
        g.ukur.spp=g.spp;
        final Gambar gb=g;
        SwingUtilities.invokeLater(() -> {
            gb.colse=gb.cols;
            gb.rowse=gb.rows;
            if(!gb.wlubah){
                gb.wc=gb.wcawal;
                gb.ww=gb.wwawal;
            }
            gb.meta=true;
        });
        g.metabg=true;
    }

    private int[] ambilFrame(Gambar g,int f) throws Exception{
        if(!g.metabg){
            bacaMeta(g);
        }
        byte[] b;
        try {
            b=http("GET","/instances/"+g.id+"/frames/"+f+"/numpy?rescale=false",null,null);
        } catch (Exception e) {
            b=null;
        }
        if(b!=null&&b.length>10&&(b[0]&255)==0x93&&b[1]=='N'){
            int versi=b[6];
            int panjang,mulai;
            if(versi==1){
                panjang=(b[8]&255)|((b[9]&255)<<8);
                mulai=10;
            }else{
                panjang=(b[8]&255)|((b[9]&255)<<8)|((b[10]&255)<<16)|((b[11]&255)<<24);
                mulai=12;
            }
            String header=new String(b,mulai,panjang,StandardCharsets.ISO_8859_1);
            String descr=header.replaceAll("(?s).*'descr'\\s*:\\s*'([^']*)'.*","$1");
            String[] shape=header.replaceAll("(?s).*'shape'\\s*:\\s*\\(([^)]*)\\).*","$1").replace(" ","").split(",");
            int h=Integer.parseInt(shape[0]),w=Integer.parseInt(shape[1]);
            int c=shape.length>2&&!shape[2].equals("")?Integer.parseInt(shape[2]):1;
            int p=mulai+panjang;
            int n=h*w;
            int[] d=new int[n];
            boolean le=!descr.startsWith(">");
            String tipe=descr.substring(1);
            boolean bertanda=tipe.startsWith("i"),pecahan=tipe.equals("f4");
            if(c!=g.spp||(c==3&&!tipe.equals("u1"))){
                throw new Exception("Format warna "+g.photometric+" "+descr+" belum didukung");
            }
            if(c==3){
                for(int k=0;k<n;k++){
                    d[k]=((b[p]&255)<<16)|((b[p+1]&255)<<8)|(b[p+2]&255);
                    p=p+3;
                }
            }else if(tipe.equals("u1")||tipe.equals("i1")){
                for(int k=0;k<n;k++){
                    d[k]=bertanda?b[p+k]:(b[p+k]&255);
                }
            }else if(tipe.equals("u2")||tipe.equals("i2")){
                for(int k=0;k<n;k++){
                    int v=le?((b[p]&255)|((b[p+1]&255)<<8)):(((b[p]&255)<<8)|(b[p+1]&255));
                    d[k]=bertanda?(short)v:v;
                    p=p+2;
                }
            }else if(tipe.equals("u4")||tipe.equals("i4")||tipe.equals("f4")){
                for(int k=0;k<n;k++){
                    int v=le?((b[p]&255)|((b[p+1]&255)<<8)|((b[p+2]&255)<<16)|((b[p+3]&255)<<24)):(((b[p]&255)<<24)|((b[p+1]&255)<<16)|((b[p+2]&255)<<8)|(b[p+3]&255));
                    d[k]=pecahan?Math.round(Float.intBitsToFloat(v)):v;
                    p=p+4;
                }
            }else{
                throw new Exception("Format piksel "+descr+" belum didukung");
            }
            if(h!=g.rows||w!=g.cols){
                throw new Exception("Ukuran frame "+w+" x "+h+" tidak sama dengan tag "+g.cols+" x "+g.rows);
            }
            return d;
        }
        BufferedImage bi;
        if(g.spp==3){
            bi=ImageIO.read(new ByteArrayInputStream(http("GET","/instances/"+g.id+"/frames/"+f+"/preview",null,null)));
            return bi.getRGB(0,0,bi.getWidth(),bi.getHeight(),null,0,bi.getWidth());
        }
        bi=ImageIO.read(new ByteArrayInputStream(http("GET","/instances/"+g.id+"/frames/"+f+(g.pixelrep==1?"/image-int16":"/image-uint16"),null,null)));
        Raster r=bi.getRaster();
        int[] d=r.getPixels(0,0,bi.getWidth(),bi.getHeight(),(int[])null);
        if(g.pixelrep==1){
            for(int k=0;k<d.length;k++){
                d[k]=(short)d[k];
            }
        }
        return d;
    }

    private byte[] http(String metode,String path,byte[] isi,String tipe) throws Exception{
        HttpURLConnection con=(HttpURLConnection)java.net.URI.create(urlorthanc+path).toURL().openConnection();
        if(con instanceof HttpsURLConnection){
            if(sslcontext==null){
                sslcontext=SSLContext.getInstance("TLS");
                sslcontext.init(null,new TrustManager[]{new X509TrustManager() {
                    @Override public X509Certificate[] getAcceptedIssuers() {return new X509Certificate[0];}
                    @Override public void checkClientTrusted(X509Certificate[] c,String a) {}
                    @Override public void checkServerTrusted(X509Certificate[] c,String a) {}
                }},new java.security.SecureRandom());
            }
            ((HttpsURLConnection)con).setSSLSocketFactory(sslcontext.getSocketFactory());
            ((HttpsURLConnection)con).setHostnameVerifier((h,s) -> true);
        }
        int kode;
        ByteArrayOutputStream bo=new ByteArrayOutputStream();
        try {
            con.setRequestMethod(metode);
            con.setRequestProperty("Authorization","Basic "+orthanc.Auth());
            con.setConnectTimeout(15000);
            con.setReadTimeout(600000);
            if(isi!=null){
                con.setDoOutput(true);
                con.setRequestProperty("Content-Type",tipe);
                con.setFixedLengthStreamingMode(isi.length);
                try (OutputStream os=con.getOutputStream()) {
                    os.write(isi);
                }
            }
            kode=con.getResponseCode();
            try (InputStream is=kode<400?con.getInputStream():con.getErrorStream()) {
                if(is!=null){
                    byte[] buf=new byte[65536];
                    int n;
                    while((n=is.read(buf))>0){
                        bo.write(buf,0,n);
                    }
                }
            }
        } finally {
            con.disconnect();
        }
        if(kode>=400){
            throw new Exception("HTTP "+kode+" "+metode+" "+path+" "+new String(bo.toByteArray(),StandardCharsets.UTF_8).replaceAll("\\s+"," "));
        }
        return bo.toByteArray();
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

    private static double angka(String s,double bawaan){
        try {
            return Double.parseDouble(s.trim().split("\\\\")[0]);
        } catch (Exception e) {
            return bawaan;
        }
    }

    private static double[] angkaDaftar(String s){
        if(s==null||s.trim().equals("")){
            return new double[0];
        }
        String[] p=s.trim().split("\\\\");
        double[] d=new double[p.length];
        try {
            for(int k=0;k<p.length;k++){
                d[k]=Double.parseDouble(p[k].trim());
            }
        } catch (Exception e) {
            return new double[0];
        }
        return d;
    }

    private static String ds(double v){
        String s=String.format(Locale.US,"%.6f",v).replaceAll("0+$","").replaceAll("\\.$","");
        if(s.equals("-0")){
            s="0";
        }
        if(s.length()>16){
            s=String.format(Locale.US,"%.8g",v).trim();
        }
        return s;
    }

    private static String potong(String s,int maks){
        return s.length()>maks?s.substring(0,maks):s;
    }

    /* ======================= DICOM explicit VR little endian ======================= */

    private static final class Elemen {
        int tag;
        String vr;
        byte[] nilai;
        boolean tanpapanjang;
    }

    private static boolean vrPanjang(String vr){
        return vr.equals("OB")||vr.equals("OD")||vr.equals("OF")||vr.equals("OL")||vr.equals("OV")||vr.equals("OW")||vr.equals("SQ")||vr.equals("SV")||vr.equals("UC")||vr.equals("UN")||vr.equals("UR")||vr.equals("UT")||vr.equals("UV");
    }

    private static int u16(byte[] b,int p){
        return (b[p]&255)|((b[p+1]&255)<<8);
    }

    private static long u32(byte[] b,int p){
        return ((long)(b[p]&255))|((long)(b[p+1]&255)<<8)|((long)(b[p+2]&255)<<16)|((long)(b[p+3]&255)<<24);
    }

    private static void baca(byte[] b,ArrayList<Elemen> meta,ArrayList<Elemen> ds) throws Exception{
        if(b.length<132||b[128]!='D'||b[129]!='I'||b[130]!='C'||b[131]!='M'){
            throw new Exception("File DICOM dari Orthanc tidak valid");
        }
        int p=132;
        while(p<b.length){
            int tag=(u16(b,p)<<16)|u16(b,p+2);
            if((tag>>>16)!=0x0002&&meta!=null){
                break;
            }
            p=bacaElemen(b,p,(tag>>>16)==0x0002?meta:ds);
        }
        while(p<b.length){
            p=bacaElemen(b,p,ds);
        }
    }

    private static int bacaElemen(byte[] b,int p,ArrayList<Elemen> daftar) throws Exception{
        Elemen e=new Elemen();
        e.tag=(u16(b,p)<<16)|u16(b,p+2);
        e.vr=new String(b,p+4,2,StandardCharsets.ISO_8859_1);
        long panjang;
        int mulai;
        if(vrPanjang(e.vr)){
            panjang=u32(b,p+8);
            mulai=p+12;
        }else{
            panjang=u16(b,p+6);
            mulai=p+8;
        }
        int akhir;
        if(panjang==0xFFFFFFFFL){
            e.tanpapanjang=true;
            akhir=lewatiTanpaPanjang(b,mulai);
            e.nilai=java.util.Arrays.copyOfRange(b,mulai,akhir-8);
        }else{
            akhir=(int)(mulai+panjang);
            if(akhir>b.length){
                throw new Exception("Elemen DICOM terpotong");
            }
            e.nilai=java.util.Arrays.copyOfRange(b,mulai,akhir);
        }
        if((e.tag&0xFFFF)!=0x0000||(e.tag>>>16)==0x0002){
            daftar.add(e);
        }
        return akhir;
    }

    private static int lewatiTanpaPanjang(byte[] b,int p) throws Exception{
        while(p+8<=b.length){
            int tag=(u16(b,p)<<16)|u16(b,p+2);
            long panjang=u32(b,p+4);
            if(tag==0xFFFEE0DD){
                return p+8;
            }
            if(tag==0xFFFEE000){
                if(panjang==0xFFFFFFFFL){
                    p=p+8;
                    while(true){
                        int t2=(u16(b,p)<<16)|u16(b,p+2);
                        if(t2==0xFFFEE00D){
                            p=p+8;
                            break;
                        }
                        p=bacaElemen(b,p,new ArrayList<>());
                    }
                }else{
                    p=(int)(p+8+panjang);
                }
            }else{
                throw new Exception("Struktur sequence DICOM tidak dikenali");
            }
        }
        throw new Exception("Sequence DICOM tidak berakhir");
    }

    private static byte[] tulis(ArrayList<Elemen> meta,ArrayList<Elemen> ds) throws Exception{
        ByteArrayOutputStream m=new ByteArrayOutputStream();
        meta.sort((a,b) -> Integer.compareUnsigned(a.tag,b.tag));
        for(Elemen e:meta){
            tulisElemen(m,e);
        }
        ByteArrayOutputStream out=new ByteArrayOutputStream();
        out.write(new byte[128]);
        out.write(new byte[]{'D','I','C','M'});
        Elemen gl=new Elemen();
        gl.tag=0x00020000;
        gl.vr="UL";
        int n=m.size();
        gl.nilai=new byte[]{(byte)n,(byte)(n>>8),(byte)(n>>16),(byte)(n>>24)};
        tulisElemen(out,gl);
        m.writeTo(out);
        ds.sort((a,b) -> Integer.compareUnsigned(a.tag,b.tag));
        for(Elemen e:ds){
            tulisElemen(out,e);
        }
        return out.toByteArray();
    }

    private static void tulisElemen(ByteArrayOutputStream out,Elemen e){
        out.write(e.tag>>>16&255);
        out.write(e.tag>>>24&255);
        out.write(e.tag&255);
        out.write(e.tag>>>8&255);
        out.write(e.vr.charAt(0));
        out.write(e.vr.charAt(1));
        long n=e.tanpapanjang?0xFFFFFFFFL:e.nilai.length;
        if(vrPanjang(e.vr)){
            out.write(0);
            out.write(0);
            out.write((int)(n&255));
            out.write((int)(n>>8&255));
            out.write((int)(n>>16&255));
            out.write((int)(n>>24&255));
        }else{
            out.write((int)(n&255));
            out.write((int)(n>>8&255));
        }
        out.write(e.nilai,0,e.nilai.length);
        if(e.tanpapanjang){
            out.write(new byte[]{(byte)0xFE,(byte)0xFF,(byte)0xDD,(byte)0xE0,0,0,0,0},0,8);
        }
    }

    private static int cari(ArrayList<Elemen> ds,int tag){
        for(int k=0;k<ds.size();k++){
            if(ds.get(k).tag==tag){
                return k;
            }
        }
        return -1;
    }

    private static void set(ArrayList<Elemen> ds,int tag,String vr,byte[] nilai){
        int k=cari(ds,tag);
        Elemen e=k>=0?ds.get(k):new Elemen();
        e.tag=tag;
        if(k<0){
            e.vr=vr;
            ds.add(e);
        }else if(tag==0x7FE00010){
            e.vr=vr;
        }
        e.nilai=nilai;
        e.tanpapanjang=false;
    }

    private static void hapus(ArrayList<Elemen> ds,int tag){
        int k=cari(ds,tag);
        if(k>=0){
            ds.remove(k);
        }
    }

    private static int nilaiUS(ArrayList<Elemen> ds,int tag,int bawaan){
        int k=cari(ds,tag);
        return k<0||ds.get(k).nilai.length<2?bawaan:u16(ds.get(k).nilai,0);
    }

    private static String nilaiTeks(ArrayList<Elemen> ds,int tag){
        int k=cari(ds,tag);
        return k<0?"":new String(ds.get(k).nilai,StandardCharsets.ISO_8859_1).replace("\0","").trim();
    }

    private static byte[] teks(String s,boolean uid){
        byte[] b=s.getBytes(StandardCharsets.ISO_8859_1);
        if(b.length%2==1){
            b=java.util.Arrays.copyOf(b,b.length+1);
            b[b.length-1]=(byte)(uid?0:' ');
        }
        return b;
    }

    private static byte[] us(int v){
        return new byte[]{(byte)v,(byte)(v>>8)};
    }

    /* ======================= anotasi & pengukuran ======================= */

    private static final class Ukur {
        double baris=0,kolom=0,barisawal=0,kolomawal=0,slope=1,intercept=0;
        boolean ct=false,kalibrasi=false;
        int spp=1;
        double[] tf={1,0,0,0,1,0};

        void ubah(int[] op,int[] ukuran){
            int w=ukuran[0],h=ukuran[1];
            double a=tf[0],b=tf[1],c=tf[2],d=tf[3],e=tf[4],f=tf[5];
            switch (op[0]) {
                case PUTARKANAN:
                    tf=new double[]{-b,a,b*(h-1)+c,-e,d,e*(h-1)+f};
                    double t=baris;
                    baris=kolom;
                    kolom=t;
                    break;
                case PUTARKIRI:
                    tf=new double[]{b,-a,a*(w-1)+c,e,-d,d*(w-1)+f};
                    double t2=baris;
                    baris=kolom;
                    kolom=t2;
                    break;
                case FLIPH:
                    tf=new double[]{-a,b,a*(w-1)+c,-d,e,d*(w-1)+f};
                    break;
                case FLIPV:
                    tf=new double[]{a,-b,b*(h-1)+c,d,-e,e*(h-1)+f};
                    break;
                default:
                    tf=new double[]{a,b,c+a*op[1]+b*op[2],d,e,f+d*op[1]+e*op[2]};
                    break;
            }
        }

        Ukur salin(){
            Ukur u=new Ukur();
            u.baris=baris;
            u.kolom=kolom;
            u.barisawal=barisawal;
            u.kolomawal=kolomawal;
            u.slope=slope;
            u.intercept=intercept;
            u.ct=ct;
            u.kalibrasi=kalibrasi;
            u.spp=spp;
            u.tf=tf.clone();
            return u;
        }
    }

    private static final class Anotasi {
        int jenis;
        double[] x,y,xlabel,ylabel;
        double barislabel,kolomlabel;
        int[] datalabel;
        String[] label;
        String teks="";

        Anotasi(int jenis,int titik){
            this.jenis=jenis;
            x=new double[titik];
            y=new double[titik];
        }

        Anotasi salin(){
            Anotasi a=new Anotasi(jenis,x.length);
            a.x=x.clone();
            a.y=y.clone();
            a.teks=teks;
            return a;
        }
    }

    private static double nilaiModalitas(Ukur u,int[] d,int w,int h,double x,double y){
        int px=(int)Math.floor(x),py=(int)Math.floor(y);
        if(d==null||px<0||py<0||px>=w||py>=h){
            return Double.NaN;
        }
        int v=d[py*w+px];
        if(u.spp==3){
            return ((v>>16&255)*0.299+(v>>8&255)*0.587+(v&255)*0.114);
        }
        return v*u.slope+u.intercept;
    }

    private static String satuanNilai(Ukur u){
        return u.ct?" HU":"";
    }

    private static String jarak(Ukur u,double x1,double y1,double x2,double y2){
        if(u.kolom>0&&u.baris>0){
            double mm=Math.hypot((x2-x1)*u.kolom,(y2-y1)*u.baris);
            return mm>=100?String.format(Locale.US,"%.1f cm",mm/10):String.format(Locale.US,"%.1f mm",mm);
        }
        return String.format(Locale.US,"%.1f px",Math.hypot(x2-x1,y2-y1));
    }

    private static double sudut(Ukur u,double ax,double ay,double bx,double by){
        double kx=u.kolom>0?u.kolom:1,ky=u.baris>0?u.baris:1;
        return Math.atan2(ay*ky,ax*kx)-Math.atan2(by*ky,bx*kx);
    }

    private static String[] label(Anotasi a,Ukur u,int[] d,int w,int h){
        switch (a.jenis) {
            case GARIS:
                return new String[]{jarak(u,a.x[0],a.y[0],a.x[1],a.y[1])};
            case SUDUT:{
                double s=Math.abs(Math.toDegrees(sudut(u,a.x[0]-a.x[1],a.y[0]-a.y[1],a.x[2]-a.x[1],a.y[2]-a.y[1])));
                if(s>180){
                    s=360-s;
                }
                return new String[]{String.format(Locale.US,"%.1f°",s)};
            }
            case COBB:{
                double s=Math.abs(Math.toDegrees(sudut(u,a.x[1]-a.x[0],a.y[1]-a.y[0],a.x[3]-a.x[2],a.y[3]-a.y[2])))%180;
                if(s>90){
                    s=180-s;
                }
                return new String[]{String.format(Locale.US,"Cobb %.1f°",s)};
            }
            case KOTAK:
            case ELIPS:{
                if(a.label!=null&&a.datalabel==d&&a.barislabel==u.baris&&a.kolomlabel==u.kolom&&java.util.Arrays.equals(a.x,a.xlabel)&&java.util.Arrays.equals(a.y,a.ylabel)){
                    return a.label;
                }
                double x0=Math.min(a.x[0],a.x[1]),x1=Math.max(a.x[0],a.x[1]),y0=Math.min(a.y[0],a.y[1]),y1=Math.max(a.y[0],a.y[1]);
                double cx=(x0+x1)/2,cy=(y0+y1)/2,rx=(x1-x0)/2,ry=(y1-y0)/2;
                int n=0;
                double jml=0,jml2=0,mn=Double.MAX_VALUE,mx=-Double.MAX_VALUE;
                if(d!=null){
                    for(int py=Math.max(0,(int)Math.floor(y0));py<Math.min(h,(int)Math.ceil(y1));py++){
                        for(int px=Math.max(0,(int)Math.floor(x0));px<Math.min(w,(int)Math.ceil(x1));px++){
                            if(a.jenis==ELIPS&&rx>0&&ry>0){
                                double ex=(px+0.5-cx)/rx,ey=(py+0.5-cy)/ry;
                                if(ex*ex+ey*ey>1){
                                    continue;
                                }
                            }
                            double v=nilaiModalitas(u,d,w,h,px+0.5,py+0.5);
                            n++;
                            jml=jml+v;
                            jml2=jml2+v*v;
                            mn=Math.min(mn,v);
                            mx=Math.max(mx,v);
                        }
                    }
                }
                a.datalabel=d;
                a.barislabel=u.baris;
                a.kolomlabel=u.kolom;
                a.xlabel=a.x.clone();
                a.ylabel=a.y.clone();
                if(n==0){
                    a.label=new String[]{"ROI kosong"};
                    return a.label;
                }
                double rata=jml/n,sd=Math.sqrt(Math.max(0,jml2/n-rata*rata));
                String luas;
                if(u.kolom>0&&u.baris>0){
                    double mm2=n*u.kolom*u.baris;
                    luas=mm2>=100?String.format(Locale.US,"Luas %.2f cm²",mm2/100):String.format(Locale.US,"Luas %.1f mm²",mm2);
                }else{
                    luas="Luas "+n+" px²";
                }
                a.label=new String[]{String.format(Locale.US,"Rata2 %.1f%s  SD %.1f",rata,satuanNilai(u),sd),String.format(Locale.US,"Min %.0f  Maks %.0f",mn,mx),luas};
                return a.label;
            }
            case PROBE:{
                double v=nilaiModalitas(u,d,w,h,a.x[0],a.y[0]);
                return new String[]{Double.isNaN(v)?"-":String.format(Locale.US,"%.1f%s",v,satuanNilai(u))};
            }
            case TEKS:
            case PENANDA:
                return new String[]{a.teks};
            default:
                return new String[0];
        }
    }

    private static void lukisAnotasi(Graphics2D g2,Anotasi a,Ukur u,int[] d,int w,int h,AffineTransform at,float tebal,float huruf,boolean terpilih){
        Point2D[] p=new Point2D[a.x.length];
        for(int k=0;k<p.length;k++){
            p[k]=at.transform(new Point2D.Double(a.x[k],a.y[k]),null);
        }
        Color warna=terpilih?WARNAPILIH:(a.jenis==KOTAK||a.jenis==ELIPS?WARNAROI:WARNAGARIS);
        java.util.ArrayList<Shape> bentuk=new java.util.ArrayList<>();
        switch (a.jenis) {
            case GARIS:
            case KALIBRASI:
            case CROP:
                if(a.jenis==CROP){
                    bentuk.add(new Rectangle2D.Double(Math.min(p[0].getX(),p[1].getX()),Math.min(p[0].getY(),p[1].getY()),Math.abs(p[1].getX()-p[0].getX()),Math.abs(p[1].getY()-p[0].getY())));
                }else{
                    bentuk.add(new Line2D.Double(p[0],p[1]));
                    double ux=p[1].getX()-p[0].getX(),uy=p[1].getY()-p[0].getY(),l=Math.max(1,Math.hypot(ux,uy));
                    double nx=-uy/l*tebal*4,ny=ux/l*tebal*4;
                    bentuk.add(new Line2D.Double(p[0].getX()-nx,p[0].getY()-ny,p[0].getX()+nx,p[0].getY()+ny));
                    bentuk.add(new Line2D.Double(p[1].getX()-nx,p[1].getY()-ny,p[1].getX()+nx,p[1].getY()+ny));
                }
                break;
            case SUDUT:
                bentuk.add(new Line2D.Double(p[1],p[0]));
                bentuk.add(new Line2D.Double(p[1],p[2]));
                break;
            case COBB:
                bentuk.add(new Line2D.Double(p[0],p[1]));
                bentuk.add(new Line2D.Double(p[2],p[3]));
                break;
            case KOTAK:
                bentuk.add(new Rectangle2D.Double(Math.min(p[0].getX(),p[1].getX()),Math.min(p[0].getY(),p[1].getY()),Math.abs(p[1].getX()-p[0].getX()),Math.abs(p[1].getY()-p[0].getY())));
                break;
            case ELIPS:
                bentuk.add(new Ellipse2D.Double(Math.min(p[0].getX(),p[1].getX()),Math.min(p[0].getY(),p[1].getY()),Math.abs(p[1].getX()-p[0].getX()),Math.abs(p[1].getY()-p[0].getY())));
                break;
            case PANAH:{
                bentuk.add(new Line2D.Double(p[0],p[1]));
                double sd=Math.atan2(p[1].getY()-p[0].getY(),p[1].getX()-p[0].getX()),pj=tebal*10;
                bentuk.add(new Line2D.Double(p[1].getX(),p[1].getY(),p[1].getX()-pj*Math.cos(sd-0.45),p[1].getY()-pj*Math.sin(sd-0.45)));
                bentuk.add(new Line2D.Double(p[1].getX(),p[1].getY(),p[1].getX()-pj*Math.cos(sd+0.45),p[1].getY()-pj*Math.sin(sd+0.45)));
                break;
            }
            case PENANDA:
                bentuk.add(new Ellipse2D.Double(p[0].getX()-tebal*5,p[0].getY()-tebal*5,tebal*10,tebal*10));
                break;
            case PROBE:
                bentuk.add(new Line2D.Double(p[0].getX()-tebal*5,p[0].getY(),p[0].getX()+tebal*5,p[0].getY()));
                bentuk.add(new Line2D.Double(p[0].getX(),p[0].getY()-tebal*5,p[0].getX(),p[0].getY()+tebal*5));
                break;
            default:
                break;
        }
        g2.setStroke(new BasicStroke(tebal*2.5f,BasicStroke.CAP_ROUND,BasicStroke.JOIN_ROUND));
        g2.setColor(WARNABAYANG);
        for(Shape s:bentuk){
            g2.draw(s);
        }
        if(a.jenis==KALIBRASI||a.jenis==CROP){
            g2.setStroke(new BasicStroke(tebal,BasicStroke.CAP_BUTT,BasicStroke.JOIN_MITER,10f,new float[]{tebal*5,tebal*4},0f));
        }else{
            g2.setStroke(new BasicStroke(tebal,BasicStroke.CAP_ROUND,BasicStroke.JOIN_ROUND));
        }
        g2.setColor(warna);
        for(Shape s:bentuk){
            g2.draw(s);
        }
        if(terpilih){
            for(Point2D t:p){
                g2.fill(new Rectangle2D.Double(t.getX()-3,t.getY()-3,6,6));
            }
        }
        String[] teks=label(a,u,d,w,h);
        if(teks.length==0||(teks.length==1&&teks[0].equals(""))){
            return;
        }
        g2.setFont(new Font("Tahoma",Font.BOLD,Math.round(huruf)));
        FontMetrics fm=g2.getFontMetrics();
        double tx,ty;
        switch (a.jenis) {
            case GARIS:
                tx=(p[0].getX()+p[1].getX())/2+tebal*6;
                ty=(p[0].getY()+p[1].getY())/2-tebal*4;
                break;
            case SUDUT:
                tx=p[1].getX()+tebal*8;
                ty=p[1].getY();
                break;
            case COBB:
                tx=Math.max(Math.max(p[0].getX(),p[1].getX()),Math.max(p[2].getX(),p[3].getX()))+tebal*6;
                ty=(p[0].getY()+p[1].getY()+p[2].getY()+p[3].getY())/4;
                break;
            case KOTAK:
            case ELIPS:
                tx=Math.max(p[0].getX(),p[1].getX())+tebal*6;
                ty=Math.min(p[0].getY(),p[1].getY())+fm.getAscent();
                break;
            case PENANDA:
                tx=p[0].getX()+tebal*7;
                ty=p[0].getY()+fm.getAscent()/2.0;
                break;
            default:
                tx=p[0].getX()+(a.jenis==TEKS?0:tebal*7);
                ty=p[0].getY();
                break;
        }
        if(tx+fm.stringWidth(teks[0])>w&&at.isIdentity()){
            tx=Math.max(0,w-fm.stringWidth(teks[0])-2);
        }
        for(String t:teks){
            int ix=(int)Math.round(tx),iy=(int)Math.round(ty);
            g2.setColor(Color.BLACK);
            int o=Math.max(1,Math.round(tebal));
            g2.drawString(t,ix-o,iy);
            g2.drawString(t,ix+o,iy);
            g2.drawString(t,ix,iy-o);
            g2.drawString(t,ix,iy+o);
            g2.setColor(a.jenis==TEKS?Color.WHITE:warna);
            g2.drawString(t,ix,iy);
            ty=ty+fm.getHeight();
        }
    }

    /* ======================= data gambar ======================= */

    private final class Gambar {
        String id="",photometric="MONOCHROME2",modalitas="",uid="",gagal="";
        double nomor=0,slope=1,intercept=0,wc=0,ww=1,wcawal=0,wwawal=1;
        int rows=0,cols=0,rowse=0,colse=0,frames=1,spp=1,bitsallocated=16,bitsstored=16,pixelrep=0,minrep=0,maxrep=65535,versi=0;
        boolean meta=false,metabg=false,punyawl=false,wlubah=false,kalibrasi=false;
        int[][] data;
        int[] minraw,maxraw;
        long[] akses;
        boolean[] dimuat;
        ArrayList<Anotasi>[] anotasi;
        final ArrayList<int[]> ops=new ArrayList<>();
        final Ukur ukur=new Ukur();

        boolean punyaAnotasi(){
            if(anotasi==null){
                return false;
            }
            for(ArrayList<Anotasi> a:anotasi){
                if(a!=null&&a.size()>0){
                    return true;
                }
            }
            return false;
        }

        boolean diedit(){
            return ops.size()>0||kalibrasi||punyaAnotasi();
        }

        void wlDefault(){
            wc=wcawal;
            ww=wwawal;
            wlubah=false;
            versi++;
        }

        void wlOtomatis(){
            int mn=Integer.MAX_VALUE,mx=Integer.MIN_VALUE;
            for(int f=0;f<frames;f++){
                if(data[f]!=null){
                    mn=Math.min(mn,minraw[f]);
                    mx=Math.max(mx,maxraw[f]);
                }
            }
            if(mn<=mx){
                wc=(mn+mx)/2.0*slope+intercept;
                ww=Math.max(1,(mx-mn)*slope);
                wlubah=true;
            }
        }

        void kembalikan(){
            ops.clear();
            for(int f=0;f<frames;f++){
                if(data[f]!=null){
                    memori=memori-data[f].length;
                }
                data[f]=null;
                if(anotasi[f]!=null){
                    anotasi[f].clear();
                }
            }
            colse=cols;
            rowse=rows;
            kalibrasi=false;
            ukur.kalibrasi=false;
            ukur.baris=ukur.barisawal;
            ukur.kolom=ukur.kolomawal;
            ukur.tf=new double[]{1,0,0,0,1,0};
            versi++;
        }
    }

    private final class Salinan {
        final Gambar g;
        final String id;
        String uidlama,photometric;
        int spp,bitsallocated,rowse,colse,minrep,maxrep,rows,cols;
        double slope,intercept;
        final int frames;
        final double wc,ww;
        final boolean tanam,kalibrasi,wlubah,punyaanotasi,meta;
        final int[][] data;
        final ArrayList<int[]> ops;
        final ArrayList<Anotasi>[] anotasi;
        Ukur ukur;

        Salinan(Gambar g,boolean tanam){
            this.g=g;
            id=g.id;
            meta=g.meta;
            frames=g.frames;
            salinMeta();
            rowse=g.rowse;
            colse=g.colse;
            wc=g.wc;
            ww=g.ww;
            this.tanam=tanam;
            kalibrasi=g.kalibrasi;
            wlubah=g.wlubah;
            punyaanotasi=g.punyaAnotasi();
            data=g.data.clone();
            ops=new ArrayList<>(g.ops);
            anotasi=new ArrayList[frames];
            for(int f=0;f<frames;f++){
                if(g.anotasi[f]!=null){
                    anotasi[f]=new ArrayList<>();
                    for(Anotasi a:g.anotasi[f]){
                        anotasi[f].add(a.salin());
                    }
                }
            }
        }

        private void salinMeta(){
            uidlama=g.uid;
            photometric=g.photometric;
            spp=g.spp;
            bitsallocated=g.bitsallocated;
            rows=g.rows;
            cols=g.cols;
            minrep=g.minrep;
            maxrep=g.maxrep;
            slope=g.slope;
            intercept=g.intercept;
            ukur=g.ukur.salin();
        }

        //gambar yang belum pernah dibuka belum punya ukuran, ambil dulu dari Orthanc sebelum disimpan
        void lengkapi() throws Exception{
            if(!meta){
                if(!g.metabg){
                    bacaMeta(g);
                }
                salinMeta();
                rowse=rows;
                colse=cols;
            }
        }

        double[] spasiBaru(){
            if(ukur.baris>0&&ukur.kolom>0&&(ops.size()>0||kalibrasi)){
                return new double[]{ukur.baris,ukur.kolom};
            }
            return null;
        }

        double[] imagerBaru(String asli){
            double[] v=angkaDaftar(asli);
            if(v.length<2){
                return null;
            }
            boolean tukar=false;
            for(int[] op:ops){
                if(op[0]==PUTARKANAN||op[0]==PUTARKIRI){
                    tukar=!tukar;
                }
            }
            return tukar?new double[]{v[1],v[0]}:v;
        }

        double[][] geometriBaru(String iop,String ipp){
            double[] o=angkaDaftar(iop),q=angkaDaftar(ipp);
            if(o.length<6||q.length<3){
                return null;
            }
            double dx=ukur.kolomawal>0?ukur.kolomawal:1,dy=ukur.barisawal>0?ukur.barisawal:1;
            double[] t=ukur.tf;
            double[] r=new double[3],c=new double[3],p=new double[3];
            for(int k=0;k<3;k++){
                r[k]=t[0]*dx*o[k]+t[3]*dy*o[k+3];
                c[k]=t[1]*dx*o[k]+t[4]*dy*o[k+3];
                p[k]=q[k]+t[2]*dx*o[k]+t[5]*dy*o[k+3];
            }
            double lr=Math.sqrt(r[0]*r[0]+r[1]*r[1]+r[2]*r[2]),lc=Math.sqrt(c[0]*c[0]+c[1]*c[1]+c[2]*c[2]);
            for(int k=0;k<3;k++){
                r[k]=r[k]/lr;
                c[k]=c[k]/lc;
            }
            return new double[][]{r,c,p};
        }
    }

    /* ======================= viewport ======================= */

    private final class Viewport extends JComponent {
        int indeks=0,tahap=0,seret=0,titikseret=-1,versicache=-1,gambarcache=-1,framecache=-1;
        double zoom=0,geserx=0,gesery=0,awalx,awaly,awalwc,awalww,awalzoom,awalgx,awalgy;
        double[] awalpx,awalpy;
        boolean kaca=false;
        int mx=-1,my=-1;
        Anotasi baru,terpilih;
        BufferedImage cache;

        Viewport(){
            setOpaque(true);
            setBackground(Color.BLACK);
            setFocusable(true);
            MouseAdapter ma=new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    tekan(e);
                }
                @Override
                public void mouseDragged(MouseEvent e) {
                    tarik(e);
                }
                @Override
                public void mouseReleased(MouseEvent e) {
                    lepas(e);
                }
                @Override
                public void mouseMoved(MouseEvent e) {
                    mx=e.getX();
                    my=e.getY();
                    if(baru!=null&&tahap>0){
                        Point2D q=keGambar(e.getX(),e.getY());
                        for(int k=tahap;k<baru.x.length;k++){
                            baru.x[k]=q.getX();
                            baru.y[k]=q.getY();
                        }
                    }
                    repaint();
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    mx=-1;
                    repaint();
                }
                @Override
                public void mouseClicked(MouseEvent e) {
                    if(e.getClickCount()==2&&mode==PILIH&&terpilih!=null&&(terpilih.jenis==TEKS||terpilih.jenis==PENANDA)){
                        String t=JOptionPane.showInputDialog(null,"Teks :",terpilih.teks);
                        if(t!=null&&!t.trim().equals("")){
                            terpilih.teks=t.trim();
                            repaint();
                        }
                    }
                }
                @Override
                public void mouseWheelMoved(MouseWheelEvent e) {
                    if(e.isControlDown()||e.isMetaDown()){
                        perbesar(Math.pow(1.1,-e.getWheelRotation()),e.getX(),e.getY());
                    }else{
                        lompat(indeks+(e.getWheelRotation()>0?1:-1));
                    }
                }
            };
            addMouseListener(ma);
            addMouseMotionListener(ma);
            addMouseWheelListener(ma);
        }

        Gambar gambar(){
            return indeks>=0&&indeks<jumlah&&indeksgambar.length>indeks?daftar.get(indeksgambar[indeks]):null;
        }

        int frame(){
            return indeks>=0&&indeks<indeksframe.length?indeksframe[indeks]:0;
        }

        void lompat(int n){
            if(jumlah==0){
                return;
            }
            n=Math.max(0,Math.min(jumlah-1,n));
            if(n!=indeks){
                batal();
                terpilih=null;
                indeks=n;
                repaint();
            }
        }

        void batal(){
            baru=null;
            tahap=0;
            seret=0;
        }

        double skala(Gambar g){
            if(zoom>0){
                return zoom;
            }
            return Math.max(0.01,Math.min((getWidth()-4.0)/Math.max(1,g.colse),(getHeight()-4.0)/(Math.max(1,g.rowse)*rasio(g))));
        }

        double rasio(Gambar g){
            if(g.ukur.baris>0&&g.ukur.kolom>0&&Math.abs(g.ukur.baris/g.ukur.kolom-1)>0.01){
                return g.ukur.baris/g.ukur.kolom;
            }
            return 1;
        }

        AffineTransform transform(Gambar g){
            double s=skala(g);
            AffineTransform at=new AffineTransform();
            at.translate(getWidth()/2.0+geserx,getHeight()/2.0+gesery);
            at.scale(s,s*rasio(g));
            at.translate(-g.colse/2.0,-g.rowse/2.0);
            return at;
        }

        Point2D keGambar(int x,int y){
            Gambar g=gambar();
            if(g==null){
                return new Point2D.Double(0,0);
            }
            try {
                return transform(g).inverseTransform(new Point2D.Double(x,y),null);
            } catch (NoninvertibleTransformException e) {
                return new Point2D.Double(0,0);
            }
        }

        void perbesar(double faktor,int x,int y){
            Gambar g=gambar();
            if(g==null||!g.meta){
                return;
            }
            double s=skala(g);
            double z=Math.max(0.02,Math.min(40,s*faktor));
            double cx=getWidth()/2.0+geserx,cy=getHeight()/2.0+gesery;
            geserx=geserx+(x-cx)*(1-z/s);
            gesery=gesery+(y-cy)*(1-z/s);
            zoom=z;
            repaint();
        }

        void tekan(MouseEvent e){
            requestFocusInWindow();
            if(aktif!=this){
                Viewport lama=aktif;
                aktif=this;
                if(lama!=null){
                    lama.repaint();
                }
            }
            Gambar g=gambar();
            if(g==null||!g.meta||ceksukses){
                return;
            }
            int f=frame();
            awalx=e.getX();
            awaly=e.getY();
            awalwc=g.wc;
            awalww=g.ww;
            awalzoom=skala(g);
            awalgx=geserx;
            awalgy=gesery;
            Point2D q=keGambar(e.getX(),e.getY());
            if(SwingUtilities.isMiddleMouseButton(e)){
                seret=GESER;
                return;
            }
            if(SwingUtilities.isRightMouseButton(e)){
                if(baru!=null){
                    batal();
                    repaint();
                }else{
                    seret=WL;
                }
                return;
            }
            switch (mode) {
                case GESER:
                case ZOOM:
                case WL:
                    seret=mode;
                    break;
                case KACA:
                    kaca=true;
                    mx=e.getX();
                    my=e.getY();
                    break;
                case PILIH:{
                    terpilih=null;
                    titikseret=-1;
                    if(g.anotasi[f]!=null){
                        AffineTransform at=transform(g);
                        for(int k=g.anotasi[f].size()-1;k>=0&&terpilih==null;k--){
                            Anotasi a=g.anotasi[f].get(k);
                            for(int t=0;t<a.x.length;t++){
                                Point2D s=at.transform(new Point2D.Double(a.x[t],a.y[t]),null);
                                if(s.distance(e.getX(),e.getY())<8){
                                    terpilih=a;
                                    titikseret=t;
                                    break;
                                }
                            }
                            if(terpilih==null&&kena(a,at,e.getX(),e.getY())){
                                terpilih=a;
                            }
                        }
                    }
                    if(terpilih!=null){
                        seret=PILIH;
                        awalpx=terpilih.x.clone();
                        awalpy=terpilih.y.clone();
                    }
                    repaint();
                    break;
                }
                case TEKS:
                case PENANDA:
                case PROBE:{
                    Anotasi a=new Anotasi(mode,1);
                    a.x[0]=q.getX();
                    a.y[0]=q.getY();
                    if(mode==TEKS){
                        String t=JOptionPane.showInputDialog(null,"Teks anotasi :");
                        if(t==null||t.trim().equals("")){
                            return;
                        }
                        a.teks=t.trim();
                    }else if(mode==PENANDA){
                        int n=1;
                        if(g.anotasi[f]!=null){
                            for(Anotasi b:g.anotasi[f]){
                                if(b.jenis==PENANDA){
                                    n++;
                                }
                            }
                        }
                        a.teks=""+n;
                    }
                    tambah(g,f,a);
                    break;
                }
                case SUDUT:{
                    if(baru==null){
                        baru=new Anotasi(SUDUT,3);
                        tahap=0;
                    }
                    baru.x[tahap]=q.getX();
                    baru.y[tahap]=q.getY();
                    tahap++;
                    for(int k=tahap;k<3;k++){
                        baru.x[k]=q.getX();
                        baru.y[k]=q.getY();
                    }
                    if(tahap==3){
                        tambah(g,f,baru);
                        batal();
                    }
                    repaint();
                    break;
                }
                case COBB:{
                    if(baru==null){
                        baru=new Anotasi(COBB,4);
                        tahap=0;
                    }
                    baru.x[tahap]=q.getX();
                    baru.y[tahap]=q.getY();
                    for(int k=tahap+1;k<4;k++){
                        baru.x[k]=q.getX();
                        baru.y[k]=q.getY();
                    }
                    tahap++;
                    seret=COBB;
                    repaint();
                    break;
                }
                default:{
                    baru=new Anotasi(mode,2);
                    baru.x[0]=q.getX();
                    baru.y[0]=q.getY();
                    baru.x[1]=q.getX();
                    baru.y[1]=q.getY();
                    tahap=1;
                    seret=mode;
                    break;
                }
            }
        }

        boolean kena(Anotasi a,AffineTransform at,int x,int y){
            Point2D[] p=new Point2D[a.x.length];
            for(int k=0;k<p.length;k++){
                p[k]=at.transform(new Point2D.Double(a.x[k],a.y[k]),null);
            }
            switch (a.jenis) {
                case KOTAK:
                case ELIPS:
                    return new Rectangle2D.Double(Math.min(p[0].getX(),p[1].getX()),Math.min(p[0].getY(),p[1].getY()),Math.abs(p[1].getX()-p[0].getX()),Math.abs(p[1].getY()-p[0].getY())).contains(x,y);
                case SUDUT:
                    return Line2D.ptSegDist(p[0].getX(),p[0].getY(),p[1].getX(),p[1].getY(),x,y)<6||Line2D.ptSegDist(p[1].getX(),p[1].getY(),p[2].getX(),p[2].getY(),x,y)<6;
                case COBB:
                    return Line2D.ptSegDist(p[0].getX(),p[0].getY(),p[1].getX(),p[1].getY(),x,y)<6||Line2D.ptSegDist(p[2].getX(),p[2].getY(),p[3].getX(),p[3].getY(),x,y)<6;
                case TEKS:
                    return p[0].distance(x,y)<40&&y<=p[0].getY()+4&&y>=p[0].getY()-16&&x>=p[0].getX()-4;
                case GARIS:
                case PANAH:
                    return Line2D.ptSegDist(p[0].getX(),p[0].getY(),p[1].getX(),p[1].getY(),x,y)<6;
                default:
                    return p[0].distance(x,y)<10;
            }
        }

        void tarik(MouseEvent e){
            Gambar g=gambar();
            if(g==null||!g.meta){
                return;
            }
            mx=e.getX();
            my=e.getY();
            double dx=e.getX()-awalx,dy=e.getY()-awaly;
            Point2D q=keGambar(e.getX(),e.getY());
            switch (seret) {
                case GESER:
                    geserx=awalgx+dx;
                    gesery=awalgy+dy;
                    break;
                case ZOOM:{
                    double z=Math.max(0.02,Math.min(40,awalzoom*Math.exp(-dy*0.01)));
                    zoom=z;
                    geserx=awalgx*z/awalzoom;
                    gesery=awalgy*z/awalzoom;
                    break;
                }
                case WL:{
                    double langkah=Math.max(1,awalww/300.0);
                    double ww=Math.max(1,awalww+dx*langkah),wc=awalwc-dy*langkah;
                    for(Gambar gb:daftar){
                        if(gb.spp==g.spp){
                            gb.wc=wc;
                            gb.ww=ww;
                            gb.wlubah=true;
                            gb.versi++;
                        }
                    }
                    segarkan();
                    tampilStatus("W : "+Math.round(ww)+"  L : "+Math.round(wc));
                    return;
                }
                case PILIH:
                    if(terpilih!=null){
                        Point2D a=keGambar((int)awalx,(int)awaly);
                        double gx=q.getX()-a.getX(),gy=q.getY()-a.getY();
                        for(int k=0;k<terpilih.x.length;k++){
                            if(titikseret<0||titikseret==k){
                                terpilih.x[k]=awalpx[k]+gx;
                                terpilih.y[k]=awalpy[k]+gy;
                            }
                        }
                    }
                    break;
                case COBB:
                    if(baru!=null){
                        for(int k=tahap;k<4;k++){
                            baru.x[k]=q.getX();
                            baru.y[k]=q.getY();
                        }
                    }
                    break;
                default:
                    if(baru!=null&&tahap==1){
                        baru.x[1]=q.getX();
                        baru.y[1]=q.getY();
                    }
                    break;
            }
            repaint();
        }

        void lepas(MouseEvent e){
            Gambar g=gambar();
            kaca=false;
            if(g==null||!g.meta){
                seret=0;
                return;
            }
            int f=frame();
            int s=seret;
            seret=0;
            if(s==COBB&&baru!=null){
                tahap++;
                if(tahap>=4){
                    tambah(g,f,baru);
                    batal();
                }
            }else if(baru!=null&&tahap==1&&s!=0&&s!=GESER&&s!=ZOOM&&s!=WL&&s!=PILIH){
                Anotasi a=baru;
                batal();
                if(Math.hypot(a.x[1]-a.x[0],a.y[1]-a.y[0])<2){
                    repaint();
                    return;
                }
                if(a.jenis==CROP){
                    int x0=(int)Math.max(0,Math.floor(Math.min(a.x[0],a.x[1]))),y0=(int)Math.max(0,Math.floor(Math.min(a.y[0],a.y[1])));
                    int x1=(int)Math.min(g.colse,Math.ceil(Math.max(a.x[0],a.x[1]))),y1=(int)Math.min(g.rowse,Math.ceil(Math.max(a.y[0],a.y[1])));
                    if(x1-x0>=8&&y1-y0>=8&&JOptionPane.showConfirmDialog(null,"Potong gambar menjadi "+(x1-x0)+" x "+(y1-y0)+" piksel?","Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
                        ubahGeometri(POTONG,x0,y0,x1-x0,y1-y0);
                        zoom=0;
                        geserx=0;
                        gesery=0;
                    }
                }else if(a.jenis==KALIBRASI){
                    double px=Math.hypot(a.x[1]-a.x[0],a.y[1]-a.y[0]);
                    String t=JOptionPane.showInputDialog(null,"Panjang sebenarnya garis ini (mm) :","");
                    double mm=t==null?0:angka(t.replace(",","."),0);
                    if(mm>0){
                        g.ukur.baris=mm/px;
                        g.ukur.kolom=mm/px;
                        g.ukur.kalibrasi=true;
                        g.kalibrasi=true;
                        tampilStatus("Kalibrasi : 1 piksel = "+ds(mm/px)+" mm");
                    }
                }else{
                    tambah(g,f,a);
                }
            }
            repaint();
        }

        void tambah(Gambar g,int f,Anotasi a){
            if(g.anotasi[f]==null){
                g.anotasi[f]=new ArrayList<>();
            }
            g.anotasi[f].add(a);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics gr) {
            Graphics2D g2=(Graphics2D)gr.create();
            g2.setColor(Color.BLACK);
            g2.fillRect(0,0,getWidth(),getHeight());
            Gambar g=gambar();
            if(g==null){
                g2.setColor(Color.GRAY);
                g2.drawString(jumlah==0?"Memuat data series...":"",10,20);
                g2.dispose();
                return;
            }
            int f=frame();
            int[] d=g.data[f];
            if(d==null||!g.meta){
                muatFrame(g,f);
                g2.setColor(Color.LIGHT_GRAY);
                g2.drawString(g.gagal.equals("")?"Memuat gambar...":g.gagal,10,20);
                pasangInfo(g2,g,f);
                g2.dispose();
                return;
            }
            g.akses[f]=++jamakses;
            for(int k=1;k<=3;k++){
                if(indeks+k<jumlah){
                    Gambar gn=daftar.get(indeksgambar[indeks+k]);
                    if(gn.data[indeksframe[indeks+k]]==null){
                        muatFrame(gn,indeksframe[indeks+k]);
                        break;
                    }
                }
            }
            if(cache==null||versicache!=g.versi||gambarcache!=indeksgambar[indeks]||framecache!=f){
                cache=render(g,f,d);
                versicache=g.versi;
                gambarcache=indeksgambar[indeks];
                framecache=f;
            }
            AffineTransform at=transform(g);
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,skala(g)<1?RenderingHints.VALUE_INTERPOLATION_BILINEAR:RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
            g2.drawImage(cache,at,null);
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            if(g.anotasi[f]!=null){
                for(Anotasi a:g.anotasi[f]){
                    lukisAnotasi(g2,a,g.ukur,d,g.colse,g.rowse,at,1.5f,12f,a==terpilih);
                }
            }
            if(baru!=null){
                lukisAnotasi(g2,baru,g.ukur,d,g.colse,g.rowse,at,1.5f,12f,false);
            }
            if(kaca&&mx>=0){
                int r=90;
                Shape klip=new Ellipse2D.Double(mx-r,my-r,r*2,r*2);
                Graphics2D gk=(Graphics2D)g2.create();
                gk.setClip(klip);
                gk.setColor(Color.BLACK);
                gk.fill(klip);
                AffineTransform ak=new AffineTransform();
                ak.translate(mx,my);
                ak.scale(3,3);
                ak.translate(-mx,-my);
                ak.concatenate(at);
                gk.setRenderingHint(RenderingHints.KEY_INTERPOLATION,RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
                gk.drawImage(cache,ak,null);
                gk.dispose();
                g2.setColor(WARNAGARIS);
                g2.setStroke(new BasicStroke(2f));
                g2.draw(klip);
            }
            pasangInfo(g2,g,f);
            if(mx>=0){
                Point2D q=keGambar(mx,my);
                double v=nilaiModalitas(g.ukur,d,g.colse,g.rowse,q.getX(),q.getY());
                if(!Double.isNaN(v)){
                    String t="X "+(int)Math.floor(q.getX())+"  Y "+(int)Math.floor(q.getY())+"  Nilai "+(g.spp==3?Integer.toHexString(d[(int)Math.floor(q.getY())*g.colse+(int)Math.floor(q.getX())]&0xFFFFFF).toUpperCase():String.format(Locale.US,"%.1f%s",v,satuanNilai(g.ukur)));
                    tulisInfo(g2,t,getWidth()-g2.getFontMetrics().stringWidth(t)-8,getHeight()-8);
                }
            }
            if(viewport.length>1&&aktif==this){
                g2.setColor(WARNABINGKAI);
                g2.setStroke(new BasicStroke(2f));
                g2.drawRect(1,1,getWidth()-3,getHeight()-3);
            }
            g2.dispose();
        }

        void pasangInfo(Graphics2D g2,Gambar g,int f){
            g2.setFont(HURUFINFO);
            int tinggi=g2.getFontMetrics().getHeight();
            tulisInfo(g2,namapasien,8,tinggi);
            tulisInfo(g2,idpasien+(jk.equals("")?"":"  "+jk)+(tgllahir.equals("")?"":"  "+tgllahir),8,tinggi*2);
            String kanan1=modalitas+"  "+tglstudy,kanan2=deskripsi;
            tulisInfo(g2,kanan1,getWidth()-g2.getFontMetrics().stringWidth(kanan1)-8,tinggi);
            tulisInfo(g2,kanan2,getWidth()-g2.getFontMetrics().stringWidth(kanan2)-8,tinggi*2);
            tulisInfo(g2,"Gambar "+(indeksgambar[indeks]+1)+"/"+daftar.size()+(g.frames>1?"  Frame "+(f+1)+"/"+g.frames:""),8,getHeight()-tinggi*2-8);
            if(g.meta){
                tulisInfo(g2,(g.spp==1?"W "+Math.round(g.ww)+"  L "+Math.round(g.wc):"Kontras "+Math.round(g.ww)+"  Terang "+Math.round(g.wc))+"  Zoom "+String.format(Locale.US,"%.2f",skala(g))+"x"+(invert?"  Invert":"")+(g.diedit()?"  [diedit]":""),8,getHeight()-tinggi-8);
                tulisInfo(g2,g.colse+" x "+g.rowse+(g.ukur.kolom>0?String.format(Locale.US,"  %.3f mm/px",g.ukur.kolom)+(g.kalibrasi?" (kalibrasi)":""):"  tanpa spasi piksel"),8,getHeight()-8);
            }
        }

        void tulisInfo(Graphics2D g2,String t,int x,int y){
            g2.setColor(Color.BLACK);
            g2.drawString(t,x+1,y+1);
            g2.setColor(WARNAINFO);
            g2.drawString(t,x,y);
        }

        BufferedImage render(Gambar g,int f,int[] d){
            int w=g.colse,h=g.rowse;
            BufferedImage bi=new BufferedImage(w,h,BufferedImage.TYPE_INT_RGB);
            int[] px=((java.awt.image.DataBufferInt)bi.getRaster().getDataBuffer()).getData();
            boolean balik=invert^g.photometric.equals("MONOCHROME1");
            double c=g.wc,lebar=Math.max(1,g.ww);
            if(g.spp==3){
                int[] lut=new int[256];
                for(int v=0;v<256;v++){
                    int y=jendela(v,c,lebar);
                    lut[v]=invert?255-y:y;
                }
                for(int p=0;p<d.length&&p<px.length;p++){
                    px[p]=(lut[d[p]>>16&255]<<16)|(lut[d[p]>>8&255]<<8)|lut[d[p]&255];
                }
            }else{
                int mn=g.minraw[f],mx2=g.maxraw[f];
                if(mx2-mn<=262144){
                    int[] lut=new int[mx2-mn+1];
                    for(int v=mn;v<=mx2;v++){
                        int y=jendela(v*g.slope+g.intercept,c,lebar);
                        if(balik){
                            y=255-y;
                        }
                        lut[v-mn]=y*0x010101;
                    }
                    for(int p=0;p<d.length&&p<px.length;p++){
                        px[p]=lut[d[p]-mn];
                    }
                }else{
                    for(int p=0;p<d.length&&p<px.length;p++){
                        int y=jendela(d[p]*g.slope+g.intercept,c,lebar);
                        px[p]=(balik?255-y:y)*0x010101;
                    }
                }
            }
            return bi;
        }

        int jendela(double m,double c,double w){
            if(w<=1){
                return m<c?0:255;
            }
            if(m<=c-0.5-(w-1)/2){
                return 0;
            }
            if(m>c-0.5+(w-1)/2){
                return 255;
            }
            return (int)Math.round(((m-(c-0.5))/(w-1)+0.5)*255);
        }
    }
}
