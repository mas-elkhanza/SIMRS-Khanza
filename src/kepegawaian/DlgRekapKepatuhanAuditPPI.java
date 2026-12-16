package kepegawaian;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.WarnaTable;
import fungsi.koneksiDB;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.text.DecimalFormat;
import javax.swing.ImageIcon;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.axis.NumberTickUnit;
import org.jfree.chart.labels.StandardCategoryItemLabelGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.chart.title.TextTitle;
import org.jfree.data.category.DefaultCategoryDataset;

/**
 *
 * @author perpustakaan
 */
public final class DlgRekapKepatuhanAuditPPI extends javax.swing.JDialog {
    private final DefaultTableModel tabModeAPD,tabModeJabatan,tabModeDepartemen,tabModePetugas,tabModeTindakan,tabModeFasilitasAPD,tabModeRuangFasilitasAPD,tabModeBendaTajam,tabModeRuangBendaTajam,tabModeLimbah,tabModeRuangLimbah,
                                    tabModeLimbahCair,tabModeRuangLimbahCair,tabModeDarah,tabModeRuangDarah,tabModePenempatanPasien,tabModeRuangPenempatanPasien,tabModeLinenKotor,tabModeRuangLinenKotor,tabModeSterilisasi,tabModeRuangSterilisasi,
                                    tabModeKamarJenazah;
    private Connection koneksi=koneksiDB.condb();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0,triwulan=0;
    private String namaperiode="",periodeawal="",periodeakhir="";
    private YearMonth bulanawal;
    private final DateTimeFormatter formatbulan=DateTimeFormatter.ofPattern("MMMM yyyy",Locale.forLanguageTag("id"));
    private StringBuilder htmlContent,iyembuilder;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private final ObjectMapper mapper = new ObjectMapper();
    private JsonNode root;
    private FileReader myObj;
    private FileWriter fileWriter;
    private File file;
    private JsonNode dataaudit,datapegawai,datadepartemen,dataruang;
    private int j=0,jumlahjabatan=0,jumlahtindakan=0,jumlahkelompok=0,indekspegawai=-1,indeksruang=-1,periode=0,kelompok=0,awal=0,akhir=0,tengah=0,banding=0;
    private int[] jumlah,audit,na,lengkap,auditdinilai,departemenpegawai,jabatanpegawai,pegawaiaudit;
    private int[][] ya,dinilai;
    private boolean[] cocokpegawai,cocokruang,sudahdihitung;
    private boolean[][] sudahdihitungperiode,sudahdihitungtindakan;
    private boolean adaya=false,adatidak=false;
    private String cari="",itemtidak="",tahun="";
    private String[] daftarjabatan,daftartindakan;
    private Integer[] urutan;

    /** Creates new form DlgRekapKepatuhanAuditPPI
     * @param parent
     * @param modal */
    public DlgRekapKepatuhanAuditPPI(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);

        tabModeAPD=new DefaultTableModel(null,new Object[]{
                "Periode","Petugas Diaudit","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Audit Lengkap","% Audit Lengkap","Topi","Masker","Kacamata","Sarung Tangan","Apron","Sepatu","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbAPD.setModel(tabModeAPD);
        tbAPD.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbAPD.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 15; i++) {
            TableColumn column = tbAPD.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(85);
            }else if(i==2){
                column.setPreferredWidth(60);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(75);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(95);
            }else if(i==8){
                column.setPreferredWidth(55);
            }else if(i==9){
                column.setPreferredWidth(55);
            }else if(i==10){
                column.setPreferredWidth(60);
            }else if(i==11){
                column.setPreferredWidth(90);
            }else if(i==12){
                column.setPreferredWidth(55);
            }else if(i==13){
                column.setPreferredWidth(55);
            }else if(i==14){
                column.setPreferredWidth(40);
            }
        }
        tbAPD.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeJabatan=new DefaultTableModel(null,new Object[]{
                "Jabatan","Jml.Petugas","Audit","Dinilai","Ya","%","Audit Lengkap","% Lengkap","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianJabatan.setModel(tabModeJabatan);
        tbRincianJabatan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianJabatan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 9; i++) {
            TableColumn column = tbRincianJabatan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(150);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(45);
            }else if(i==3){
                column.setPreferredWidth(50);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(45);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(60);
            }else if(i==8){
                column.setPreferredWidth(300);
            }
        }
        tbRincianJabatan.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeDepartemen=new DefaultTableModel(null,new Object[]{
                "Departemen","Jml.Petugas","Audit","Dinilai","Ya","%","Audit Lengkap","% Lengkap","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianDepartemen.setModel(tabModeDepartemen);
        tbRincianDepartemen.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianDepartemen.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 9; i++) {
            TableColumn column = tbRincianDepartemen.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(150);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(45);
            }else if(i==3){
                column.setPreferredWidth(50);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(45);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(60);
            }else if(i==8){
                column.setPreferredWidth(300);
            }
        }
        tbRincianDepartemen.setDefaultRenderer(Object.class, new WarnaTable());

        tabModePetugas=new DefaultTableModel(null,new Object[]{
                "Petugas","Jml.Petugas","Audit","Dinilai","Ya","%","Audit Lengkap","% Lengkap","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianPetugas.setModel(tabModePetugas);
        tbRincianPetugas.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianPetugas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 9; i++) {
            TableColumn column = tbRincianPetugas.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(150);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(45);
            }else if(i==3){
                column.setPreferredWidth(50);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(45);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(60);
            }else if(i==8){
                column.setPreferredWidth(300);
            }
        }
        tbRincianPetugas.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeTindakan=new DefaultTableModel(null,new Object[]{
                "Tindakan","Jml.Petugas","Audit","Dinilai","Ya","%","Audit Lengkap","% Lengkap","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianTindakan.setModel(tabModeTindakan);
        tbRincianTindakan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianTindakan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 9; i++) {
            TableColumn column = tbRincianTindakan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(150);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(45);
            }else if(i==3){
                column.setPreferredWidth(50);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(45);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(60);
            }else if(i==8){
                column.setPreferredWidth(300);
            }
        }
        tbRincianTindakan.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeFasilitasAPD=new DefaultTableModel(null,new Object[]{
                "Periode","Ruang Diaudit","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Audit Lengkap","% Audit Lengkap","Kebijakan Limbah","Masker","Sarung Tangan","Topi","Gaun","Sepatu Boot","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbFasilitasAPD.setModel(tabModeFasilitasAPD);
        tbFasilitasAPD.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbFasilitasAPD.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 15; i++) {
            TableColumn column = tbFasilitasAPD.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(85);
            }else if(i==2){
                column.setPreferredWidth(60);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(75);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(95);
            }else if(i==8){
                column.setPreferredWidth(108);
            }else if(i==9){
                column.setPreferredWidth(55);
            }else if(i==10){
                column.setPreferredWidth(90);
            }else if(i==11){
                column.setPreferredWidth(55);
            }else if(i==12){
                column.setPreferredWidth(55);
            }else if(i==13){
                column.setPreferredWidth(78);
            }else if(i==14){
                column.setPreferredWidth(40);
            }
        }
        tbFasilitasAPD.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRuangFasilitasAPD=new DefaultTableModel(null,new Object[]{
                "Ruang","Audit","Dinilai","Ya","%","Audit Lengkap","% Lengkap","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianRuangFasilitasAPD.setModel(tabModeRuangFasilitasAPD);
        tbRincianRuangFasilitasAPD.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianRuangFasilitasAPD.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbRincianRuangFasilitasAPD.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(140);
            }else if(i==1){
                column.setPreferredWidth(45);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(45);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(60);
            }else if(i==7){
                column.setPreferredWidth(300);
            }
        }
        tbRincianRuangFasilitasAPD.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeBendaTajam=new DefaultTableModel(null,new Object[]{
                "Periode","Ruang Diaudit","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Audit Lengkap","% Audit Lengkap","Needle Injeksi","Canula IV","Benda Tajam/Jarum","Ganti 3/4 Penuh","Safety Box Bersih","Safety Box Tertutup","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbBendaTajam.setModel(tabModeBendaTajam);
        tbBendaTajam.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBendaTajam.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 15; i++) {
            TableColumn column = tbBendaTajam.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(85);
            }else if(i==2){
                column.setPreferredWidth(60);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(75);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(95);
            }else if(i==8){
                column.setPreferredWidth(96);
            }else if(i==9){
                column.setPreferredWidth(66);
            }else if(i==10){
                column.setPreferredWidth(114);
            }else if(i==11){
                column.setPreferredWidth(102);
            }else if(i==12){
                column.setPreferredWidth(114);
            }else if(i==13){
                column.setPreferredWidth(126);
            }else if(i==14){
                column.setPreferredWidth(40);
            }
        }
        tbBendaTajam.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRuangBendaTajam=new DefaultTableModel(null,new Object[]{
                "Ruang","Audit","Dinilai","Ya","%","Audit Lengkap","% Lengkap","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianRuangBendaTajam.setModel(tabModeRuangBendaTajam);
        tbRincianRuangBendaTajam.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianRuangBendaTajam.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbRincianRuangBendaTajam.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(140);
            }else if(i==1){
                column.setPreferredWidth(45);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(45);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(60);
            }else if(i==7){
                column.setPreferredWidth(300);
            }
        }
        tbRincianRuangBendaTajam.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeLimbah=new DefaultTableModel(null,new Object[]{
                "Periode","Ruang Diaudit","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Audit Lengkap","% Audit Lengkap","Pemisahan Limbah","Kantong Kuning","Kantong Hitam","Diikat 3/4 Penuh","Dibawa Ke TPS","Kotak Sampah Bersih","Desinfeksi Tempat Sampah","Desinfeksi TPS","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbLimbah.setModel(tabModeLimbah);
        tbLimbah.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbLimbah.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 17; i++) {
            TableColumn column = tbLimbah.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(85);
            }else if(i==2){
                column.setPreferredWidth(60);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(75);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(95);
            }else if(i==8){
                column.setPreferredWidth(108);
            }else if(i==9){
                column.setPreferredWidth(96);
            }else if(i==10){
                column.setPreferredWidth(90);
            }else if(i==11){
                column.setPreferredWidth(108);
            }else if(i==12){
                column.setPreferredWidth(90);
            }else if(i==13){
                column.setPreferredWidth(126);
            }else if(i==14){
                column.setPreferredWidth(156);
            }else if(i==15){
                column.setPreferredWidth(96);
            }else if(i==16){
                column.setPreferredWidth(40);
            }
        }
        tbLimbah.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRuangLimbah=new DefaultTableModel(null,new Object[]{
                "Ruang","Audit","Dinilai","Ya","%","Audit Lengkap","% Lengkap","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianRuangLimbah.setModel(tabModeRuangLimbah);
        tbRincianRuangLimbah.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianRuangLimbah.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbRincianRuangLimbah.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(140);
            }else if(i==1){
                column.setPreferredWidth(45);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(45);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(60);
            }else if(i==7){
                column.setPreferredWidth(300);
            }
        }
        tbRincianRuangLimbah.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeLimbahCair=new DefaultTableModel(null,new Object[]{
                "Periode","Ruang Diaudit","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Audit Lengkap","% Audit Lengkap","HH Sebelum","APD","Spoelhock/WC","Disiram Air Mengalir","Lepas APD","HH Sesudah","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbLimbahCair.setModel(tabModeLimbahCair);
        tbLimbahCair.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbLimbahCair.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 15; i++) {
            TableColumn column = tbLimbahCair.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(85);
            }else if(i==2){
                column.setPreferredWidth(60);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(75);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(95);
            }else if(i==8){
                column.setPreferredWidth(72);
            }else if(i==9){
                column.setPreferredWidth(55);
            }else if(i==10){
                column.setPreferredWidth(84);
            }else if(i==11){
                column.setPreferredWidth(132);
            }else if(i==12){
                column.setPreferredWidth(66);
            }else if(i==13){
                column.setPreferredWidth(72);
            }else if(i==14){
                column.setPreferredWidth(40);
            }
        }
        tbLimbahCair.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRuangLimbahCair=new DefaultTableModel(null,new Object[]{
                "Ruang","Audit","Dinilai","Ya","%","Audit Lengkap","% Lengkap","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianRuangLimbahCair.setModel(tabModeRuangLimbahCair);
        tbRincianRuangLimbahCair.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianRuangLimbahCair.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbRincianRuangLimbahCair.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(140);
            }else if(i==1){
                column.setPreferredWidth(45);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(45);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(60);
            }else if(i==7){
                column.setPreferredWidth(300);
            }
        }
        tbRincianRuangLimbahCair.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeDarah=new DefaultTableModel(null,new Object[]{
                "Periode","Ruang Diaudit","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Audit Lengkap","% Audit Lengkap","APD","Tidak Ada Di Lantai","Tempat Pembuangan","Clorin/Spill Kit","APD Ke Limbah Infeksius","HH Sesudah","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbDarah.setModel(tabModeDarah);
        tbDarah.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbDarah.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 15; i++) {
            TableColumn column = tbDarah.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(85);
            }else if(i==2){
                column.setPreferredWidth(60);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(75);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(95);
            }else if(i==8){
                column.setPreferredWidth(55);
            }else if(i==9){
                column.setPreferredWidth(126);
            }else if(i==10){
                column.setPreferredWidth(114);
            }else if(i==11){
                column.setPreferredWidth(108);
            }else if(i==12){
                column.setPreferredWidth(150);
            }else if(i==13){
                column.setPreferredWidth(72);
            }else if(i==14){
                column.setPreferredWidth(40);
            }
        }
        tbDarah.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRuangDarah=new DefaultTableModel(null,new Object[]{
                "Ruang","Audit","Dinilai","Ya","%","Audit Lengkap","% Lengkap","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianRuangDarah.setModel(tabModeRuangDarah);
        tbRincianRuangDarah.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianRuangDarah.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbRincianRuangDarah.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(140);
            }else if(i==1){
                column.setPreferredWidth(45);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(45);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(60);
            }else if(i==7){
                column.setPreferredWidth(300);
            }
        }
        tbRincianRuangDarah.setDefaultRenderer(Object.class, new WarnaTable());

        tabModePenempatanPasien=new DefaultTableModel(null,new Object[]{
                "Periode","Ruang Diaudit","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Audit Lengkap","% Audit Lengkap","Kebersihan Tangan","APD Sesuai Transmisi","Penempatan Sesuai Transmisi","Isolasi Tekanan Negatif","Info Pintu Isolasi","Konsultasi Komite PPI","Edukasi Transmisi","Lepas APD","HH Setelah Kontak","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbPenempatanPasien.setModel(tabModePenempatanPasien);
        tbPenempatanPasien.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPenempatanPasien.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 18; i++) {
            TableColumn column = tbPenempatanPasien.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(85);
            }else if(i==2){
                column.setPreferredWidth(60);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(75);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(95);
            }else if(i==8){
                column.setPreferredWidth(114);
            }else if(i==9){
                column.setPreferredWidth(132);
            }else if(i==10){
                column.setPreferredWidth(174);
            }else if(i==11){
                column.setPreferredWidth(150);
            }else if(i==12){
                column.setPreferredWidth(120);
            }else if(i==13){
                column.setPreferredWidth(138);
            }else if(i==14){
                column.setPreferredWidth(114);
            }else if(i==15){
                column.setPreferredWidth(66);
            }else if(i==16){
                column.setPreferredWidth(114);
            }else if(i==17){
                column.setPreferredWidth(40);
            }
        }
        tbPenempatanPasien.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRuangPenempatanPasien=new DefaultTableModel(null,new Object[]{
                "Ruang","Audit","Dinilai","Ya","%","Audit Lengkap","% Lengkap","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianRuangPenempatanPasien.setModel(tabModeRuangPenempatanPasien);
        tbRincianRuangPenempatanPasien.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianRuangPenempatanPasien.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbRincianRuangPenempatanPasien.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(140);
            }else if(i==1){
                column.setPreferredWidth(45);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(45);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(60);
            }else if(i==7){
                column.setPreferredWidth(300);
            }
        }
        tbRincianRuangPenempatanPasien.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeLinenKotor=new DefaultTableModel(null,new Object[]{
                "Periode","Ruang Diaudit","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Audit Lengkap","% Audit Lengkap","Ambil Setelah Pasien Pulang","Diambil Laundry Dengan Benar","Wadah Sesuai","Masuk Bak Dengan Benar","Bak Penampung Tersedia","Plastik Tersedia","Diambil Sesuai Jadwal","Troli Khusus","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbLinenKotor.setModel(tabModeLinenKotor);
        tbLinenKotor.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbLinenKotor.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 17; i++) {
            TableColumn column = tbLinenKotor.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(85);
            }else if(i==2){
                column.setPreferredWidth(60);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(75);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(95);
            }else if(i==8){
                column.setPreferredWidth(174);
            }else if(i==9){
                column.setPreferredWidth(180);
            }else if(i==10){
                column.setPreferredWidth(84);
            }else if(i==11){
                column.setPreferredWidth(144);
            }else if(i==12){
                column.setPreferredWidth(144);
            }else if(i==13){
                column.setPreferredWidth(108);
            }else if(i==14){
                column.setPreferredWidth(138);
            }else if(i==15){
                column.setPreferredWidth(84);
            }else if(i==16){
                column.setPreferredWidth(40);
            }
        }
        tbLinenKotor.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRuangLinenKotor=new DefaultTableModel(null,new Object[]{
                "Ruang","Audit","Dinilai","Ya","%","Audit Lengkap","% Lengkap","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianRuangLinenKotor.setModel(tabModeRuangLinenKotor);
        tbRincianRuangLinenKotor.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianRuangLinenKotor.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbRincianRuangLinenKotor.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(140);
            }else if(i==1){
                column.setPreferredWidth(45);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(45);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(60);
            }else if(i==7){
                column.setPreferredWidth(300);
            }
        }
        tbRincianRuangLinenKotor.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeSterilisasi=new DefaultTableModel(null,new Object[]{
                "Periode","Ruang Diaudit","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Audit Lengkap","% Audit Lengkap","APD Lengkap","Rendam Seluruh Permukaan","Enzymatic 10-15 Menit","Sikat Lembut","Bilas Air Mengalir","Dikeringkan","Lepas APD","Kebersihan Tangan","Pengepakan & Label","Dibawa Ke Ruang Steril","Simpan Lemari Tertutup","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbSterilisasi.setModel(tabModeSterilisasi);
        tbSterilisasi.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbSterilisasi.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 20; i++) {
            TableColumn column = tbSterilisasi.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(85);
            }else if(i==2){
                column.setPreferredWidth(60);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(75);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(95);
            }else if(i==8){
                column.setPreferredWidth(78);
            }else if(i==9){
                column.setPreferredWidth(156);
            }else if(i==10){
                column.setPreferredWidth(138);
            }else if(i==11){
                column.setPreferredWidth(84);
            }else if(i==12){
                column.setPreferredWidth(120);
            }else if(i==13){
                column.setPreferredWidth(78);
            }else if(i==14){
                column.setPreferredWidth(66);
            }else if(i==15){
                column.setPreferredWidth(114);
            }else if(i==16){
                column.setPreferredWidth(120);
            }else if(i==17){
                column.setPreferredWidth(144);
            }else if(i==18){
                column.setPreferredWidth(144);
            }else if(i==19){
                column.setPreferredWidth(40);
            }
        }
        tbSterilisasi.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRuangSterilisasi=new DefaultTableModel(null,new Object[]{
                "Ruang","Audit","Dinilai","Ya","%","Audit Lengkap","% Lengkap","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianRuangSterilisasi.setModel(tabModeRuangSterilisasi);
        tbRincianRuangSterilisasi.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianRuangSterilisasi.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbRincianRuangSterilisasi.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(140);
            }else if(i==1){
                column.setPreferredWidth(45);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(45);
            }else if(i==4){
                column.setPreferredWidth(45);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(60);
            }else if(i==7){
                column.setPreferredWidth(300);
            }
        }
        tbRincianRuangSterilisasi.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeKamarJenazah=new DefaultTableModel(null,new Object[]{
                "Periode","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Audit Lengkap","% Audit Lengkap","Tempat Limbah","Tempat Linen","APD Lengkap","APD Sesuai Indikasi","Wastafel","Handrub","Peralatan Jenazah","Keranda Bersih","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbKamarJenazah.setModel(tabModeKamarJenazah);
        tbKamarJenazah.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbKamarJenazah.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 16; i++) {
            TableColumn column = tbKamarJenazah.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(60);
            }else if(i==2){
                column.setPreferredWidth(65);
            }else if(i==3){
                column.setPreferredWidth(45);
            }else if(i==4){
                column.setPreferredWidth(75);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(95);
            }else if(i==7){
                column.setPreferredWidth(90);
            }else if(i==8){
                column.setPreferredWidth(84);
            }else if(i==9){
                column.setPreferredWidth(78);
            }else if(i==10){
                column.setPreferredWidth(126);
            }else if(i==11){
                column.setPreferredWidth(60);
            }else if(i==12){
                column.setPreferredWidth(55);
            }else if(i==13){
                column.setPreferredWidth(114);
            }else if(i==14){
                column.setPreferredWidth(96);
            }else if(i==15){
                column.setPreferredWidth(40);
            }
        }
        tbKamarJenazah.setDefaultRenderer(Object.class, new WarnaTable());

        Valid.LoadTahun(ThnCari);

        ChkAccorAPD.setSelected(false);
        ChkAccorFasilitasAPD.setSelected(false);
        ChkAccorBendaTajam.setSelected(false);
        ChkAccorLimbah.setSelected(false);
        ChkAccorLimbahCair.setSelected(false);
        ChkAccorDarah.setSelected(false);
        ChkAccorPenempatanPasien.setSelected(false);
        ChkAccorLinenKotor.setSelected(false);
        ChkAccorSterilisasi.setSelected(false);
        isMenuAPD();
        isMenuFasilitasAPD();
        isMenuBendaTajam();
        isMenuLimbah();
        isMenuLimbahCair();
        isMenuDarah();
        isMenuPenempatanPasien();
        isMenuLinenKotor();
        isMenuSterilisasi();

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
        internalFrame1 = new widget.InternalFrame();
        TabRawat = new widget.TabPane();
        internalFrameAPD = new widget.InternalFrame();
        ScrollAPD = new widget.ScrollPane();
        tbAPD = new widget.Table();
        PanelAccorAPD = new widget.PanelBiasa();
        ChkAccorAPD = new widget.CekBox();
        TabRincian = new widget.TabPane();
        ScrollJabatan = new widget.ScrollPane();
        tbRincianJabatan = new widget.Table();
        ScrollDepartemen = new widget.ScrollPane();
        tbRincianDepartemen = new widget.Table();
        ScrollPetugas = new widget.ScrollPane();
        tbRincianPetugas = new widget.Table();
        ScrollTindakan = new widget.ScrollPane();
        tbRincianTindakan = new widget.Table();
        internalFrameFasilitasAPD = new widget.InternalFrame();
        ScrollFasilitasAPD = new widget.ScrollPane();
        tbFasilitasAPD = new widget.Table();
        PanelAccorFasilitasAPD = new widget.PanelBiasa();
        ChkAccorFasilitasAPD = new widget.CekBox();
        ScrollRuangFasilitasAPD = new widget.ScrollPane();
        tbRincianRuangFasilitasAPD = new widget.Table();
        internalFrameBendaTajam = new widget.InternalFrame();
        ScrollBendaTajam = new widget.ScrollPane();
        tbBendaTajam = new widget.Table();
        PanelAccorBendaTajam = new widget.PanelBiasa();
        ChkAccorBendaTajam = new widget.CekBox();
        ScrollRuangBendaTajam = new widget.ScrollPane();
        tbRincianRuangBendaTajam = new widget.Table();
        internalFrameLimbah = new widget.InternalFrame();
        ScrollLimbah = new widget.ScrollPane();
        tbLimbah = new widget.Table();
        PanelAccorLimbah = new widget.PanelBiasa();
        ChkAccorLimbah = new widget.CekBox();
        ScrollRuangLimbah = new widget.ScrollPane();
        tbRincianRuangLimbah = new widget.Table();
        internalFrameLimbahCair = new widget.InternalFrame();
        ScrollLimbahCair = new widget.ScrollPane();
        tbLimbahCair = new widget.Table();
        PanelAccorLimbahCair = new widget.PanelBiasa();
        ChkAccorLimbahCair = new widget.CekBox();
        ScrollRuangLimbahCair = new widget.ScrollPane();
        tbRincianRuangLimbahCair = new widget.Table();
        internalFrameDarah = new widget.InternalFrame();
        ScrollDarah = new widget.ScrollPane();
        tbDarah = new widget.Table();
        PanelAccorDarah = new widget.PanelBiasa();
        ChkAccorDarah = new widget.CekBox();
        ScrollRuangDarah = new widget.ScrollPane();
        tbRincianRuangDarah = new widget.Table();
        internalFramePenempatanPasien = new widget.InternalFrame();
        ScrollPenempatanPasien = new widget.ScrollPane();
        tbPenempatanPasien = new widget.Table();
        PanelAccorPenempatanPasien = new widget.PanelBiasa();
        ChkAccorPenempatanPasien = new widget.CekBox();
        ScrollRuangPenempatanPasien = new widget.ScrollPane();
        tbRincianRuangPenempatanPasien = new widget.Table();
        internalFrameLinenKotor = new widget.InternalFrame();
        ScrollLinenKotor = new widget.ScrollPane();
        tbLinenKotor = new widget.Table();
        PanelAccorLinenKotor = new widget.PanelBiasa();
        ChkAccorLinenKotor = new widget.CekBox();
        ScrollRuangLinenKotor = new widget.ScrollPane();
        tbRincianRuangLinenKotor = new widget.Table();
        internalFrameSterilisasi = new widget.InternalFrame();
        ScrollSterilisasi = new widget.ScrollPane();
        tbSterilisasi = new widget.Table();
        PanelAccorSterilisasi = new widget.PanelBiasa();
        ChkAccorSterilisasi = new widget.CekBox();
        ScrollRuangSterilisasi = new widget.ScrollPane();
        tbRincianRuangSterilisasi = new widget.Table();
        internalFrameKamarJenazah = new widget.InternalFrame();
        ScrollKamarJenazah = new widget.ScrollPane();
        tbKamarJenazah = new widget.Table();
        panelGlass5 = new widget.panelisi();
        label11 = new widget.Label();
        ThnCari = new widget.ComboBox();
        jLabel8 = new widget.Label();
        CmbPeriode = new widget.ComboBox();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnGrafik = new widget.Button();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Kepatuhan Audit PPI ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        TabRawat.setBackground(new java.awt.Color(254, 255, 254));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

        internalFrameAPD.setBorder(null);
        internalFrameAPD.setName("internalFrameAPD"); // NOI18N
        internalFrameAPD.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollAPD.setName("ScrollAPD"); // NOI18N
        ScrollAPD.setOpaque(true);
        ScrollAPD.setPreferredSize(new java.awt.Dimension(44, 44));

        tbAPD.setName("tbAPD"); // NOI18N
        tbAPD.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbAPDMouseClicked(evt);
            }
        });
        tbAPD.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbAPDKeyReleased(evt);
            }
        });
        ScrollAPD.setViewportView(tbAPD);

        internalFrameAPD.add(ScrollAPD, java.awt.BorderLayout.CENTER);

        PanelAccorAPD.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorAPD.setName("PanelAccorAPD"); // NOI18N
        PanelAccorAPD.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorAPD.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorAPD.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorAPD.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorAPD.setSelected(true);
        ChkAccorAPD.setFocusable(false);
        ChkAccorAPD.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorAPD.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorAPD.setName("ChkAccorAPD"); // NOI18N
        ChkAccorAPD.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorAPD.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorAPD.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorAPD.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorAPD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorAPDActionPerformed(evt);
            }
        });
        PanelAccorAPD.add(ChkAccorAPD, java.awt.BorderLayout.WEST);

        TabRincian.setBackground(new java.awt.Color(254, 255, 254));
        TabRincian.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Kepatuhan :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        TabRincian.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRincian.setName("TabRincian"); // NOI18N
        TabRincian.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRincianMouseClicked(evt);
            }
        });

        ScrollJabatan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollJabatan.setName("ScrollJabatan"); // NOI18N

        tbRincianJabatan.setName("tbRincianJabatan"); // NOI18N
        ScrollJabatan.setViewportView(tbRincianJabatan);

        TabRincian.addTab("Per Jabatan", ScrollJabatan);

        ScrollDepartemen.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollDepartemen.setName("ScrollDepartemen"); // NOI18N

        tbRincianDepartemen.setName("tbRincianDepartemen"); // NOI18N
        ScrollDepartemen.setViewportView(tbRincianDepartemen);

        TabRincian.addTab("Per Departemen", ScrollDepartemen);

        ScrollPetugas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollPetugas.setName("ScrollPetugas"); // NOI18N

        tbRincianPetugas.setName("tbRincianPetugas"); // NOI18N
        ScrollPetugas.setViewportView(tbRincianPetugas);

        TabRincian.addTab("Per Petugas", ScrollPetugas);

        ScrollTindakan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollTindakan.setName("ScrollTindakan"); // NOI18N

        tbRincianTindakan.setName("tbRincianTindakan"); // NOI18N
        ScrollTindakan.setViewportView(tbRincianTindakan);

        TabRincian.addTab("Per Tindakan", ScrollTindakan);

        PanelAccorAPD.add(TabRincian, java.awt.BorderLayout.CENTER);

        internalFrameAPD.add(PanelAccorAPD, java.awt.BorderLayout.EAST);

        TabRawat.addTab("APD APD", internalFrameAPD);

        internalFrameFasilitasAPD.setBorder(null);
        internalFrameFasilitasAPD.setName("internalFrameFasilitasAPD"); // NOI18N
        internalFrameFasilitasAPD.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollFasilitasAPD.setName("ScrollFasilitasAPD"); // NOI18N
        ScrollFasilitasAPD.setOpaque(true);
        ScrollFasilitasAPD.setPreferredSize(new java.awt.Dimension(44, 44));

        tbFasilitasAPD.setName("tbFasilitasAPD"); // NOI18N
        tbFasilitasAPD.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbFasilitasAPDMouseClicked(evt);
            }
        });
        tbFasilitasAPD.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbFasilitasAPDKeyReleased(evt);
            }
        });
        ScrollFasilitasAPD.setViewportView(tbFasilitasAPD);

        internalFrameFasilitasAPD.add(ScrollFasilitasAPD, java.awt.BorderLayout.CENTER);

        PanelAccorFasilitasAPD.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorFasilitasAPD.setName("PanelAccorFasilitasAPD"); // NOI18N
        PanelAccorFasilitasAPD.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorFasilitasAPD.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorFasilitasAPD.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorFasilitasAPD.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorFasilitasAPD.setSelected(true);
        ChkAccorFasilitasAPD.setFocusable(false);
        ChkAccorFasilitasAPD.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorFasilitasAPD.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorFasilitasAPD.setName("ChkAccorFasilitasAPD"); // NOI18N
        ChkAccorFasilitasAPD.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorFasilitasAPD.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorFasilitasAPD.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorFasilitasAPD.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorFasilitasAPD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorFasilitasAPDActionPerformed(evt);
            }
        });
        PanelAccorFasilitasAPD.add(ChkAccorFasilitasAPD, java.awt.BorderLayout.WEST);

        ScrollRuangFasilitasAPD.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Per Ruang :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollRuangFasilitasAPD.setName("ScrollRuangFasilitasAPD"); // NOI18N

        tbRincianRuangFasilitasAPD.setName("tbRincianRuangFasilitasAPD"); // NOI18N
        ScrollRuangFasilitasAPD.setViewportView(tbRincianRuangFasilitasAPD);

        PanelAccorFasilitasAPD.add(ScrollRuangFasilitasAPD, java.awt.BorderLayout.CENTER);

        internalFrameFasilitasAPD.add(PanelAccorFasilitasAPD, java.awt.BorderLayout.EAST);

        TabRawat.addTab("FasilitasAPD APD", internalFrameFasilitasAPD);

        internalFrameBendaTajam.setBorder(null);
        internalFrameBendaTajam.setName("internalFrameBendaTajam"); // NOI18N
        internalFrameBendaTajam.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollBendaTajam.setName("ScrollBendaTajam"); // NOI18N
        ScrollBendaTajam.setOpaque(true);
        ScrollBendaTajam.setPreferredSize(new java.awt.Dimension(44, 44));

        tbBendaTajam.setName("tbBendaTajam"); // NOI18N
        tbBendaTajam.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbBendaTajamMouseClicked(evt);
            }
        });
        tbBendaTajam.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbBendaTajamKeyReleased(evt);
            }
        });
        ScrollBendaTajam.setViewportView(tbBendaTajam);

        internalFrameBendaTajam.add(ScrollBendaTajam, java.awt.BorderLayout.CENTER);

        PanelAccorBendaTajam.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorBendaTajam.setName("PanelAccorBendaTajam"); // NOI18N
        PanelAccorBendaTajam.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorBendaTajam.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorBendaTajam.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorBendaTajam.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorBendaTajam.setSelected(true);
        ChkAccorBendaTajam.setFocusable(false);
        ChkAccorBendaTajam.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorBendaTajam.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorBendaTajam.setName("ChkAccorBendaTajam"); // NOI18N
        ChkAccorBendaTajam.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorBendaTajam.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorBendaTajam.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorBendaTajam.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorBendaTajam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorBendaTajamActionPerformed(evt);
            }
        });
        PanelAccorBendaTajam.add(ChkAccorBendaTajam, java.awt.BorderLayout.WEST);

        ScrollRuangBendaTajam.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Per Ruang :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollRuangBendaTajam.setName("ScrollRuangBendaTajam"); // NOI18N

        tbRincianRuangBendaTajam.setName("tbRincianRuangBendaTajam"); // NOI18N
        ScrollRuangBendaTajam.setViewportView(tbRincianRuangBendaTajam);

        PanelAccorBendaTajam.add(ScrollRuangBendaTajam, java.awt.BorderLayout.CENTER);

        internalFrameBendaTajam.add(PanelAccorBendaTajam, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Benda Tajam", internalFrameBendaTajam);

        internalFrameLimbah.setBorder(null);
        internalFrameLimbah.setName("internalFrameLimbah"); // NOI18N
        internalFrameLimbah.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollLimbah.setName("ScrollLimbah"); // NOI18N
        ScrollLimbah.setOpaque(true);
        ScrollLimbah.setPreferredSize(new java.awt.Dimension(44, 44));

        tbLimbah.setName("tbLimbah"); // NOI18N
        tbLimbah.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbLimbahMouseClicked(evt);
            }
        });
        tbLimbah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbLimbahKeyReleased(evt);
            }
        });
        ScrollLimbah.setViewportView(tbLimbah);

        internalFrameLimbah.add(ScrollLimbah, java.awt.BorderLayout.CENTER);

        PanelAccorLimbah.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorLimbah.setName("PanelAccorLimbah"); // NOI18N
        PanelAccorLimbah.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorLimbah.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorLimbah.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorLimbah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorLimbah.setSelected(true);
        ChkAccorLimbah.setFocusable(false);
        ChkAccorLimbah.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorLimbah.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorLimbah.setName("ChkAccorLimbah"); // NOI18N
        ChkAccorLimbah.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorLimbah.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorLimbah.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorLimbah.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorLimbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorLimbahActionPerformed(evt);
            }
        });
        PanelAccorLimbah.add(ChkAccorLimbah, java.awt.BorderLayout.WEST);

        ScrollRuangLimbah.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Per Ruang :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollRuangLimbah.setName("ScrollRuangLimbah"); // NOI18N

        tbRincianRuangLimbah.setName("tbRincianRuangLimbah"); // NOI18N
        ScrollRuangLimbah.setViewportView(tbRincianRuangLimbah);

        PanelAccorLimbah.add(ScrollRuangLimbah, java.awt.BorderLayout.CENTER);

        internalFrameLimbah.add(PanelAccorLimbah, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Pembuangan Limbah", internalFrameLimbah);

        internalFrameLimbahCair.setBorder(null);
        internalFrameLimbahCair.setName("internalFrameLimbahCair"); // NOI18N
        internalFrameLimbahCair.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollLimbahCair.setName("ScrollLimbahCair"); // NOI18N
        ScrollLimbahCair.setOpaque(true);
        ScrollLimbahCair.setPreferredSize(new java.awt.Dimension(44, 44));

        tbLimbahCair.setName("tbLimbahCair"); // NOI18N
        tbLimbahCair.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbLimbahCairMouseClicked(evt);
            }
        });
        tbLimbahCair.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbLimbahCairKeyReleased(evt);
            }
        });
        ScrollLimbahCair.setViewportView(tbLimbahCair);

        internalFrameLimbahCair.add(ScrollLimbahCair, java.awt.BorderLayout.CENTER);

        PanelAccorLimbahCair.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorLimbahCair.setName("PanelAccorLimbahCair"); // NOI18N
        PanelAccorLimbahCair.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorLimbahCair.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorLimbahCair.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorLimbahCair.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorLimbahCair.setSelected(true);
        ChkAccorLimbahCair.setFocusable(false);
        ChkAccorLimbahCair.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorLimbahCair.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorLimbahCair.setName("ChkAccorLimbahCair"); // NOI18N
        ChkAccorLimbahCair.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorLimbahCair.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorLimbahCair.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorLimbahCair.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorLimbahCair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorLimbahCairActionPerformed(evt);
            }
        });
        PanelAccorLimbahCair.add(ChkAccorLimbahCair, java.awt.BorderLayout.WEST);

        ScrollRuangLimbahCair.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Per Ruang :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollRuangLimbahCair.setName("ScrollRuangLimbahCair"); // NOI18N

        tbRincianRuangLimbahCair.setName("tbRincianRuangLimbahCair"); // NOI18N
        ScrollRuangLimbahCair.setViewportView(tbRincianRuangLimbahCair);

        PanelAccorLimbahCair.add(ScrollRuangLimbahCair, java.awt.BorderLayout.CENTER);

        internalFrameLimbahCair.add(PanelAccorLimbahCair, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Limbah Cair Infeksius", internalFrameLimbahCair);

        internalFrameDarah.setBorder(null);
        internalFrameDarah.setName("internalFrameDarah"); // NOI18N
        internalFrameDarah.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollDarah.setName("ScrollDarah"); // NOI18N
        ScrollDarah.setOpaque(true);
        ScrollDarah.setPreferredSize(new java.awt.Dimension(44, 44));

        tbDarah.setName("tbDarah"); // NOI18N
        tbDarah.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbDarahMouseClicked(evt);
            }
        });
        tbDarah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbDarahKeyReleased(evt);
            }
        });
        ScrollDarah.setViewportView(tbDarah);

        internalFrameDarah.add(ScrollDarah, java.awt.BorderLayout.CENTER);

        PanelAccorDarah.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorDarah.setName("PanelAccorDarah"); // NOI18N
        PanelAccorDarah.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorDarah.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorDarah.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorDarah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorDarah.setSelected(true);
        ChkAccorDarah.setFocusable(false);
        ChkAccorDarah.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorDarah.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorDarah.setName("ChkAccorDarah"); // NOI18N
        ChkAccorDarah.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorDarah.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorDarah.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorDarah.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorDarah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorDarahActionPerformed(evt);
            }
        });
        PanelAccorDarah.add(ChkAccorDarah, java.awt.BorderLayout.WEST);

        ScrollRuangDarah.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Per Ruang :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollRuangDarah.setName("ScrollRuangDarah"); // NOI18N

        tbRincianRuangDarah.setName("tbRincianRuangDarah"); // NOI18N
        ScrollRuangDarah.setViewportView(tbRincianRuangDarah);

        PanelAccorDarah.add(ScrollRuangDarah, java.awt.BorderLayout.CENTER);

        internalFrameDarah.add(PanelAccorDarah, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Penanganan Darah", internalFrameDarah);

        internalFramePenempatanPasien.setBorder(null);
        internalFramePenempatanPasien.setName("internalFramePenempatanPasien"); // NOI18N
        internalFramePenempatanPasien.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollPenempatanPasien.setName("ScrollPenempatanPasien"); // NOI18N
        ScrollPenempatanPasien.setOpaque(true);
        ScrollPenempatanPasien.setPreferredSize(new java.awt.Dimension(44, 44));

        tbPenempatanPasien.setName("tbPenempatanPasien"); // NOI18N
        tbPenempatanPasien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPenempatanPasienMouseClicked(evt);
            }
        });
        tbPenempatanPasien.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbPenempatanPasienKeyReleased(evt);
            }
        });
        ScrollPenempatanPasien.setViewportView(tbPenempatanPasien);

        internalFramePenempatanPasien.add(ScrollPenempatanPasien, java.awt.BorderLayout.CENTER);

        PanelAccorPenempatanPasien.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorPenempatanPasien.setName("PanelAccorPenempatanPasien"); // NOI18N
        PanelAccorPenempatanPasien.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorPenempatanPasien.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorPenempatanPasien.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorPenempatanPasien.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorPenempatanPasien.setSelected(true);
        ChkAccorPenempatanPasien.setFocusable(false);
        ChkAccorPenempatanPasien.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorPenempatanPasien.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorPenempatanPasien.setName("ChkAccorPenempatanPasien"); // NOI18N
        ChkAccorPenempatanPasien.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorPenempatanPasien.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorPenempatanPasien.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorPenempatanPasien.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorPenempatanPasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorPenempatanPasienActionPerformed(evt);
            }
        });
        PanelAccorPenempatanPasien.add(ChkAccorPenempatanPasien, java.awt.BorderLayout.WEST);

        ScrollRuangPenempatanPasien.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Per Ruang :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollRuangPenempatanPasien.setName("ScrollRuangPenempatanPasien"); // NOI18N

        tbRincianRuangPenempatanPasien.setName("tbRincianRuangPenempatanPasien"); // NOI18N
        ScrollRuangPenempatanPasien.setViewportView(tbRincianRuangPenempatanPasien);

        PanelAccorPenempatanPasien.add(ScrollRuangPenempatanPasien, java.awt.BorderLayout.CENTER);

        internalFramePenempatanPasien.add(PanelAccorPenempatanPasien, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Penempatan Pasien", internalFramePenempatanPasien);

        internalFrameLinenKotor.setBorder(null);
        internalFrameLinenKotor.setName("internalFrameLinenKotor"); // NOI18N
        internalFrameLinenKotor.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollLinenKotor.setName("ScrollLinenKotor"); // NOI18N
        ScrollLinenKotor.setOpaque(true);
        ScrollLinenKotor.setPreferredSize(new java.awt.Dimension(44, 44));

        tbLinenKotor.setName("tbLinenKotor"); // NOI18N
        tbLinenKotor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbLinenKotorMouseClicked(evt);
            }
        });
        tbLinenKotor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbLinenKotorKeyReleased(evt);
            }
        });
        ScrollLinenKotor.setViewportView(tbLinenKotor);

        internalFrameLinenKotor.add(ScrollLinenKotor, java.awt.BorderLayout.CENTER);

        PanelAccorLinenKotor.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorLinenKotor.setName("PanelAccorLinenKotor"); // NOI18N
        PanelAccorLinenKotor.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorLinenKotor.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorLinenKotor.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorLinenKotor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorLinenKotor.setSelected(true);
        ChkAccorLinenKotor.setFocusable(false);
        ChkAccorLinenKotor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorLinenKotor.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorLinenKotor.setName("ChkAccorLinenKotor"); // NOI18N
        ChkAccorLinenKotor.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorLinenKotor.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorLinenKotor.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorLinenKotor.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorLinenKotor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorLinenKotorActionPerformed(evt);
            }
        });
        PanelAccorLinenKotor.add(ChkAccorLinenKotor, java.awt.BorderLayout.WEST);

        ScrollRuangLinenKotor.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Per Ruang :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollRuangLinenKotor.setName("ScrollRuangLinenKotor"); // NOI18N

        tbRincianRuangLinenKotor.setName("tbRincianRuangLinenKotor"); // NOI18N
        ScrollRuangLinenKotor.setViewportView(tbRincianRuangLinenKotor);

        PanelAccorLinenKotor.add(ScrollRuangLinenKotor, java.awt.BorderLayout.CENTER);

        internalFrameLinenKotor.add(PanelAccorLinenKotor, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Linen Kotor", internalFrameLinenKotor);

        internalFrameSterilisasi.setBorder(null);
        internalFrameSterilisasi.setName("internalFrameSterilisasi"); // NOI18N
        internalFrameSterilisasi.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollSterilisasi.setName("ScrollSterilisasi"); // NOI18N
        ScrollSterilisasi.setOpaque(true);
        ScrollSterilisasi.setPreferredSize(new java.awt.Dimension(44, 44));

        tbSterilisasi.setName("tbSterilisasi"); // NOI18N
        tbSterilisasi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbSterilisasiMouseClicked(evt);
            }
        });
        tbSterilisasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbSterilisasiKeyReleased(evt);
            }
        });
        ScrollSterilisasi.setViewportView(tbSterilisasi);

        internalFrameSterilisasi.add(ScrollSterilisasi, java.awt.BorderLayout.CENTER);

        PanelAccorSterilisasi.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorSterilisasi.setName("PanelAccorSterilisasi"); // NOI18N
        PanelAccorSterilisasi.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorSterilisasi.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorSterilisasi.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorSterilisasi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorSterilisasi.setSelected(true);
        ChkAccorSterilisasi.setFocusable(false);
        ChkAccorSterilisasi.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorSterilisasi.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorSterilisasi.setName("ChkAccorSterilisasi"); // NOI18N
        ChkAccorSterilisasi.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorSterilisasi.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorSterilisasi.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorSterilisasi.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorSterilisasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorSterilisasiActionPerformed(evt);
            }
        });
        PanelAccorSterilisasi.add(ChkAccorSterilisasi, java.awt.BorderLayout.WEST);

        ScrollRuangSterilisasi.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Per Ruang :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollRuangSterilisasi.setName("ScrollRuangSterilisasi"); // NOI18N

        tbRincianRuangSterilisasi.setName("tbRincianRuangSterilisasi"); // NOI18N
        ScrollRuangSterilisasi.setViewportView(tbRincianRuangSterilisasi);

        PanelAccorSterilisasi.add(ScrollRuangSterilisasi, java.awt.BorderLayout.CENTER);

        internalFrameSterilisasi.add(PanelAccorSterilisasi, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Sterilisasi Alat", internalFrameSterilisasi);

        internalFrameKamarJenazah.setBorder(null);
        internalFrameKamarJenazah.setName("internalFrameKamarJenazah"); // NOI18N
        internalFrameKamarJenazah.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollKamarJenazah.setName("ScrollKamarJenazah"); // NOI18N
        ScrollKamarJenazah.setOpaque(true);
        ScrollKamarJenazah.setPreferredSize(new java.awt.Dimension(44, 44));

        tbKamarJenazah.setName("tbKamarJenazah"); // NOI18N
        ScrollKamarJenazah.setViewportView(tbKamarJenazah);

        internalFrameKamarJenazah.add(ScrollKamarJenazah, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Kamar Jenazah", internalFrameKamarJenazah);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tahun :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(45, 23));
        panelGlass5.add(label11);

        ThnCari.setName("ThnCari"); // NOI18N
        ThnCari.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass5.add(ThnCari);

        jLabel8.setText("Periode :");
        jLabel8.setName("jLabel8"); // NOI18N
        jLabel8.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass5.add(jLabel8);

        CmbPeriode.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Bulanan", "Triwulan" }));
        CmbPeriode.setName("CmbPeriode"); // NOI18N
        CmbPeriode.setPreferredSize(new java.awt.Dimension(90, 23));
        CmbPeriode.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CmbPeriodeKeyPressed(evt);
            }
        });
        panelGlass5.add(CmbPeriode);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass5.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(170, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass5.add(TCari);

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
        panelGlass5.add(BtnCari);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('M');
        BtnAll.setToolTipText("Alt+M");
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
        panelGlass5.add(BtnAll);

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass5.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass5.add(LCount);

        BtnGrafik.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Bar Chart (copy).png"))); // NOI18N
        BtnGrafik.setMnemonic('G');
        BtnGrafik.setToolTipText("Alt+G");
        BtnGrafik.setName("BtnGrafik"); // NOI18N
        BtnGrafik.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnGrafik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnGrafikActionPerformed(evt);
            }
        });
        BtnGrafik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnGrafikKeyPressed(evt);
            }
        });
        panelGlass5.add(BtnGrafik);

        BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnPrint.setMnemonic('T');
        BtnPrint.setToolTipText("Alt+T");
        BtnPrint.setName("BtnPrint"); // NOI18N
        BtnPrint.setPreferredSize(new java.awt.Dimension(28, 23));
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

        BtnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluar.setMnemonic('K');
        BtnKeluar.setToolTipText("Alt+K");
        BtnKeluar.setName("BtnKeluar"); // NOI18N
        BtnKeluar.setPreferredSize(new java.awt.Dimension(28, 23));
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

        internalFrame1.add(panelGlass5, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        if(ceksukses==false){
            if(((TabRawat.getSelectedIndex()==0)&&(tabModeAPD.getRowCount()==0))||((TabRawat.getSelectedIndex()==1)&&(tabModeFasilitasAPD.getRowCount()==0))||((TabRawat.getSelectedIndex()==2)&&(tabModeBendaTajam.getRowCount()==0))||((TabRawat.getSelectedIndex()==3)&&(tabModeLimbah.getRowCount()==0))||((TabRawat.getSelectedIndex()==4)&&(tabModeLimbahCair.getRowCount()==0))||((TabRawat.getSelectedIndex()==5)&&(tabModeDarah.getRowCount()==0))||((TabRawat.getSelectedIndex()==6)&&(tabModePenempatanPasien.getRowCount()==0))||((TabRawat.getSelectedIndex()==7)&&(tabModeLinenKotor.getRowCount()==0))||((TabRawat.getSelectedIndex()==8)&&(tabModeSterilisasi.getRowCount()==0))||((TabRawat.getSelectedIndex()==9)&&(tabModeKamarJenazah.getRowCount()==0))){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            }else{
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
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
                    if(TabRawat.getSelectedIndex()==0){
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PENGGUNAAN APD<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Petugas Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Topi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Masker</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Kacamata</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Sarung Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Apron</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Sepatu</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeAPD.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbAPD.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='820px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditAPD.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PENGGUNAAN APD<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Petugas Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Topi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Masker</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Kacamata</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Sarung Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Apron</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Sepatu</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeAPD.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbAPD.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='820px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditAPD.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PENGGUNAAN APD<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Petugas Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Topi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Masker</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Kacamata</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Sarung Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Apron</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Sepatu</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeAPD.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbAPD.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbAPD.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='820px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditAPD.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Petugas Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Audit Lengkap\";\"% Audit Lengkap\";\"Topi\";\"Masker\";\"Kacamata\";\"Sarung Tangan\";\"Apron\";\"Sepatu\";\"NA\"\n");
                                for (i = 0; i < tabModeAPD.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbAPD.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbAPD.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbAPD.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbAPD.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbAPD.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbAPD.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbAPD.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbAPD.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbAPD.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbAPD.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbAPD.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbAPD.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbAPD.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbAPD.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbAPD.getValueAt(i,14),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanAuditAPD.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }else if(TabRawat.getSelectedIndex()==1){
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT FASILITAS ALAT PELINDUNG DIRI (APD)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Kebijakan Limbah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Masker</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Sarung Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Topi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Gaun</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Sepatu Boot</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeFasilitasAPD.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='876px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditFasilitasAPD.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT FASILITAS ALAT PELINDUNG DIRI (APD)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Kebijakan Limbah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Masker</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Sarung Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Topi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Gaun</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Sepatu Boot</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeFasilitasAPD.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='876px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditFasilitasAPD.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT FASILITAS ALAT PELINDUNG DIRI (APD)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Kebijakan Limbah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Masker</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Sarung Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Topi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Gaun</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Sepatu Boot</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeFasilitasAPD.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitasAPD.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='876px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditFasilitasAPD.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Ruang Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Audit Lengkap\";\"% Audit Lengkap\";\"Kebijakan Limbah\";\"Masker\";\"Sarung Tangan\";\"Topi\";\"Gaun\";\"Sepatu Boot\";\"NA\"\n");
                                for (i = 0; i < tabModeFasilitasAPD.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbFasilitasAPD.getValueAt(i,14),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanAuditFasilitasAPD.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }else if(TabRawat.getSelectedIndex()==2){
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PEMBUANGAN BENDA TAJAM & JARUM<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Needle Injeksi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Canula IV</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Benda Tajam/Jarum</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Ganti 3/4 Penuh</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Safety Box Bersih</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>Safety Box Tertutup</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeBendaTajam.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbBendaTajam.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1015px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditBendaTajam.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PEMBUANGAN BENDA TAJAM & JARUM<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Needle Injeksi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Canula IV</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Benda Tajam/Jarum</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Ganti 3/4 Penuh</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Safety Box Bersih</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>Safety Box Tertutup</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeBendaTajam.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbBendaTajam.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1015px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditBendaTajam.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PEMBUANGAN BENDA TAJAM & JARUM<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Needle Injeksi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Canula IV</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Benda Tajam/Jarum</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Ganti 3/4 Penuh</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Safety Box Bersih</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>Safety Box Tertutup</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeBendaTajam.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbBendaTajam.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbBendaTajam.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1015px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditBendaTajam.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Ruang Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Audit Lengkap\";\"% Audit Lengkap\";\"Needle Injeksi\";\"Canula IV\";\"Benda Tajam/Jarum\";\"Ganti 3/4 Penuh\";\"Safety Box Bersih\";\"Safety Box Tertutup\";\"NA\"\n");
                                for (i = 0; i < tabModeBendaTajam.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbBendaTajam.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbBendaTajam.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbBendaTajam.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbBendaTajam.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbBendaTajam.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbBendaTajam.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbBendaTajam.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbBendaTajam.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbBendaTajam.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbBendaTajam.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbBendaTajam.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbBendaTajam.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbBendaTajam.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbBendaTajam.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbBendaTajam.getValueAt(i,14),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanAuditBendaTajam.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }else if(TabRawat.getSelectedIndex()==3){
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PEMBUANGAN LIMBAH<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Pemisahan Limbah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Kantong Kuning</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Kantong Hitam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Diikat 3/4 Penuh</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Dibawa Ke TPS</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>Kotak Sampah Bersih</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='124px'><b>Desinfeksi Tempat Sampah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Desinfeksi TPS</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeLimbah.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbLimbah.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1216px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditLimbah.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PEMBUANGAN LIMBAH<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Pemisahan Limbah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Kantong Kuning</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Kantong Hitam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Diikat 3/4 Penuh</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Dibawa Ke TPS</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>Kotak Sampah Bersih</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='124px'><b>Desinfeksi Tempat Sampah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Desinfeksi TPS</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeLimbah.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbLimbah.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1216px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditLimbah.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PEMBUANGAN LIMBAH<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Pemisahan Limbah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Kantong Kuning</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Kantong Hitam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Diikat 3/4 Penuh</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Dibawa Ke TPS</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>Kotak Sampah Bersih</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='124px'><b>Desinfeksi Tempat Sampah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Desinfeksi TPS</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeLimbah.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbLimbah.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbah.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1216px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditLimbah.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Ruang Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Audit Lengkap\";\"% Audit Lengkap\";\"Pemisahan Limbah\";\"Kantong Kuning\";\"Kantong Hitam\";\"Diikat 3/4 Penuh\";\"Dibawa Ke TPS\";\"Kotak Sampah Bersih\";\"Desinfeksi Tempat Sampah\";\"Desinfeksi TPS\";\"NA\"\n");
                                for (i = 0; i < tabModeLimbah.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbLimbah.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,14),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,15),"")).append("\";\"").append(Objects.toString(tbLimbah.getValueAt(i,16),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanAuditLimbah.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }else if(TabRawat.getSelectedIndex()==4){
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PEMBUANGAN LIMBAH CAIR INFEKSIUS<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sebelum</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Spoelhock/WC</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='105px'><b>Disiram Air Mengalir</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Lepas APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sesudah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeLimbahCair.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbLimbahCair.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='906px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditLimbahCair.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PEMBUANGAN LIMBAH CAIR INFEKSIUS<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sebelum</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Spoelhock/WC</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='105px'><b>Disiram Air Mengalir</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Lepas APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sesudah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeLimbahCair.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbLimbahCair.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='906px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditLimbahCair.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PEMBUANGAN LIMBAH CAIR INFEKSIUS<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sebelum</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Spoelhock/WC</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='105px'><b>Disiram Air Mengalir</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Lepas APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sesudah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeLimbahCair.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbLimbahCair.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLimbahCair.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='906px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditLimbahCair.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Ruang Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Audit Lengkap\";\"% Audit Lengkap\";\"HH Sebelum\";\"APD\";\"Spoelhock/WC\";\"Disiram Air Mengalir\";\"Lepas APD\";\"HH Sesudah\";\"NA\"\n");
                                for (i = 0; i < tabModeLimbahCair.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbLimbahCair.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbLimbahCair.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbLimbahCair.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbLimbahCair.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbLimbahCair.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbLimbahCair.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbLimbahCair.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbLimbahCair.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbLimbahCair.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbLimbahCair.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbLimbahCair.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbLimbahCair.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbLimbahCair.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbLimbahCair.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbLimbahCair.getValueAt(i,14),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanAuditLimbahCair.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }else if(TabRawat.getSelectedIndex()==5){
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PENANGANAN & PEMBUANGAN DARAH<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>Tidak Ada Di Lantai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Tempat Pembuangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Clorin/Spill Kit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>APD Ke Limbah Infeksius</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sesudah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeDarah.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbDarah.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1022px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditDarah.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PENANGANAN & PEMBUANGAN DARAH<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>Tidak Ada Di Lantai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Tempat Pembuangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Clorin/Spill Kit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>APD Ke Limbah Infeksius</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sesudah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeDarah.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbDarah.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1022px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditDarah.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PENANGANAN & PEMBUANGAN DARAH<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>Tidak Ada Di Lantai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Tempat Pembuangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Clorin/Spill Kit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>APD Ke Limbah Infeksius</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sesudah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeDarah.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbDarah.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbDarah.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1022px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditDarah.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Ruang Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Audit Lengkap\";\"% Audit Lengkap\";\"APD\";\"Tidak Ada Di Lantai\";\"Tempat Pembuangan\";\"Clorin/Spill Kit\";\"APD Ke Limbah Infeksius\";\"HH Sesudah\";\"NA\"\n");
                                for (i = 0; i < tabModeDarah.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbDarah.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbDarah.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbDarah.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbDarah.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbDarah.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbDarah.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbDarah.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbDarah.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbDarah.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbDarah.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbDarah.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbDarah.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbDarah.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbDarah.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbDarah.getValueAt(i,14),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanAuditDarah.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }else if(TabRawat.getSelectedIndex()==6){
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='18' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PENEMPATAN PASIEN<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Kebersihan Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='105px'><b>APD Sesuai Transmisi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='139px'><b>Penempatan Sesuai Transmisi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Isolasi Tekanan Negatif</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Info Pintu Isolasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Konsultasi Komite PPI</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Edukasi Transmisi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Lepas APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>HH Setelah Kontak</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModePenempatanPasien.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,16),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,17),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='18'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1419px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditPenempatanPasien.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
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
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PENEMPATAN PASIEN<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Kebersihan Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='105px'><b>APD Sesuai Transmisi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='139px'><b>Penempatan Sesuai Transmisi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Isolasi Tekanan Negatif</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Info Pintu Isolasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Konsultasi Komite PPI</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Edukasi Transmisi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Lepas APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>HH Setelah Kontak</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModePenempatanPasien.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,16),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,17),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='18'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1419px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditPenempatanPasien.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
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
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PENEMPATAN PASIEN<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Kebersihan Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='105px'><b>APD Sesuai Transmisi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='139px'><b>Penempatan Sesuai Transmisi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Isolasi Tekanan Negatif</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Info Pintu Isolasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Konsultasi Komite PPI</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Edukasi Transmisi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Lepas APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>HH Setelah Kontak</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModePenempatanPasien.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,16),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPenempatanPasien.getValueAt(i,17),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='18'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1419px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditPenempatanPasien.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Ruang Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Audit Lengkap\";\"% Audit Lengkap\";\"Kebersihan Tangan\";\"APD Sesuai Transmisi\";\"Penempatan Sesuai Transmisi\";\"Isolasi Tekanan Negatif\";\"Info Pintu Isolasi\";\"Konsultasi Komite PPI\";\"Edukasi Transmisi\";\"Lepas APD\";\"HH Setelah Kontak\";\"NA\"\n");
                                for (i = 0; i < tabModePenempatanPasien.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,14),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,15),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,16),"")).append("\";\"").append(Objects.toString(tbPenempatanPasien.getValueAt(i,17),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanAuditPenempatanPasien.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }else if(TabRawat.getSelectedIndex()==7){
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PENGELOLAAN LINEN KOTOR<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='139px'><b>Ambil Setelah Pasien Pulang</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='144px'><b>Diambil Laundry Dengan Benar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Wadah Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Masuk Bak Dengan Benar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Bak Penampung Tersedia</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Plastik Tersedia</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Diambil Sesuai Jadwal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Troli Khusus</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeLinenKotor.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbLinenKotor.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1367px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditLinenKotor.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PENGELOLAAN LINEN KOTOR<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='139px'><b>Ambil Setelah Pasien Pulang</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='144px'><b>Diambil Laundry Dengan Benar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Wadah Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Masuk Bak Dengan Benar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Bak Penampung Tersedia</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Plastik Tersedia</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Diambil Sesuai Jadwal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Troli Khusus</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeLinenKotor.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbLinenKotor.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1367px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditLinenKotor.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT PENGELOLAAN LINEN KOTOR<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='139px'><b>Ambil Setelah Pasien Pulang</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='144px'><b>Diambil Laundry Dengan Benar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Wadah Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Masuk Bak Dengan Benar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Bak Penampung Tersedia</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Plastik Tersedia</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Diambil Sesuai Jadwal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Troli Khusus</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeLinenKotor.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbLinenKotor.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbLinenKotor.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1367px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditLinenKotor.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Ruang Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Audit Lengkap\";\"% Audit Lengkap\";\"Ambil Setelah Pasien Pulang\";\"Diambil Laundry Dengan Benar\";\"Wadah Sesuai\";\"Masuk Bak Dengan Benar\";\"Bak Penampung Tersedia\";\"Plastik Tersedia\";\"Diambil Sesuai Jadwal\";\"Troli Khusus\";\"NA\"\n");
                                for (i = 0; i < tabModeLinenKotor.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbLinenKotor.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,14),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,15),"")).append("\";\"").append(Objects.toString(tbLinenKotor.getValueAt(i,16),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanAuditLinenKotor.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }else if(TabRawat.getSelectedIndex()==8){
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='20' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT STERILISASI ALAT<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>APD Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='124px'><b>Rendam Seluruh Permukaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Enzymatic 10-15 Menit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Sikat Lembut</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Bilas Air Mengalir</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Dikeringkan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Lepas APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Kebersihan Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Pengepakan & Label</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Dibawa Ke Ruang Steril</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Simpan Lemari Tertutup</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeSterilisasi.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbSterilisasi.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,16),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,17),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,18),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,19),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='20'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1514px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditSterilisasi.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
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
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT STERILISASI ALAT<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>APD Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='124px'><b>Rendam Seluruh Permukaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Enzymatic 10-15 Menit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Sikat Lembut</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Bilas Air Mengalir</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Dikeringkan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Lepas APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Kebersihan Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Pengepakan & Label</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Dibawa Ke Ruang Steril</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Simpan Lemari Tertutup</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeSterilisasi.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbSterilisasi.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,16),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,17),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,18),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,19),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='20'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1514px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditSterilisasi.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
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
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT STERILISASI ALAT<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>APD Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='124px'><b>Rendam Seluruh Permukaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Enzymatic 10-15 Menit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Sikat Lembut</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Bilas Air Mengalir</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Dikeringkan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Lepas APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Kebersihan Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Pengepakan & Label</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Dibawa Ke Ruang Steril</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Simpan Lemari Tertutup</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeSterilisasi.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbSterilisasi.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,16),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,17),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,18),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbSterilisasi.getValueAt(i,19),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='20'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1514px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditSterilisasi.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Ruang Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Audit Lengkap\";\"% Audit Lengkap\";\"APD Lengkap\";\"Rendam Seluruh Permukaan\";\"Enzymatic 10-15 Menit\";\"Sikat Lembut\";\"Bilas Air Mengalir\";\"Dikeringkan\";\"Lepas APD\";\"Kebersihan Tangan\";\"Pengepakan & Label\";\"Dibawa Ke Ruang Steril\";\"Simpan Lemari Tertutup\";\"NA\"\n");
                                for (i = 0; i < tabModeSterilisasi.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbSterilisasi.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,14),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,15),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,16),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,17),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,18),"")).append("\";\"").append(Objects.toString(tbSterilisasi.getValueAt(i,19),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanAuditSterilisasi.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }else if(TabRawat.getSelectedIndex()==9){
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='16' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT KAMAR JENAZAH<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Tempat Limbah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Tempat Linen</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>APD Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>APD Sesuai Indikasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Wastafel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Handrub</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Peralatan Jenazah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Keranda Bersih</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeKamarJenazah.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,15),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='16'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1016px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditKamarJenazah.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='16' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT KAMAR JENAZAH<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Tempat Limbah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Tempat Linen</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>APD Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>APD Sesuai Indikasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Wastafel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Handrub</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Peralatan Jenazah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Keranda Bersih</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeKamarJenazah.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,15),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='16'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1016px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditKamarJenazah.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='16' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP AUDIT KAMAR JENAZAH<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Audit Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Tempat Limbah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Tempat Linen</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>APD Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>APD Sesuai Indikasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Wastafel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Handrub</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Peralatan Jenazah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Keranda Bersih</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeKamarJenazah.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKamarJenazah.getValueAt(i,15),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='16'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1016px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanAuditKamarJenazah.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Audit Lengkap\";\"% Audit Lengkap\";\"Tempat Limbah\";\"Tempat Linen\";\"APD Lengkap\";\"APD Sesuai Indikasi\";\"Wastafel\";\"Handrub\";\"Peralatan Jenazah\";\"Keranda Bersih\";\"NA\"\n");
                                for (i = 0; i < tabModeKamarJenazah.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,14),"")).append("\";\"").append(Objects.toString(tbKamarJenazah.getValueAt(i,15),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanAuditKamarJenazah.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }
                }catch(Exception e){
                    System.out.println("Notifikasi : "+e);
                }
                this.setCursor(Cursor.getDefaultCursor());
            }
        }else{
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnGrafikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGrafikActionPerformed
        if(ceksukses==false){
            if(((TabRawat.getSelectedIndex()==0)&&(tabModeAPD.getRowCount()==0))||((TabRawat.getSelectedIndex()==1)&&(tabModeFasilitasAPD.getRowCount()==0))||((TabRawat.getSelectedIndex()==2)&&(tabModeBendaTajam.getRowCount()==0))||((TabRawat.getSelectedIndex()==3)&&(tabModeLimbah.getRowCount()==0))||((TabRawat.getSelectedIndex()==4)&&(tabModeLimbahCair.getRowCount()==0))||((TabRawat.getSelectedIndex()==5)&&(tabModeDarah.getRowCount()==0))||((TabRawat.getSelectedIndex()==6)&&(tabModePenempatanPasien.getRowCount()==0))||((TabRawat.getSelectedIndex()==7)&&(tabModeLinenKotor.getRowCount()==0))||((TabRawat.getSelectedIndex()==8)&&(tabModeSterilisasi.getRowCount()==0))||((TabRawat.getSelectedIndex()==9)&&(tabModeKamarJenazah.getRowCount()==0))){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa dibuat grafik...!!!!");
            }else{
                DefaultCategoryDataset dcd;
                JFreeChart freeChart;
                CategoryPlot areagrafik;
                NumberAxis sumbupersen;
                LineAndShapeRenderer rendergaris;
                BarRenderer renderbatang;
                ChartFrame cf;
                String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih grafik..!","Pilihan Grafik",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Grafik Garis","Grafik Batang"},"Grafik Garis");
                if(pilihan==null){
                    pilihan="";
                }
                if(TabRawat.getSelectedIndex()==0){
                    switch (pilihan) {
                        case "Grafik Garis":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeAPD.getRowCount()-1;i++){
                                if(tbAPD.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbAPD.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbAPD.getValueAt(i,5).toString()),"% Kepatuhan",tbAPD.getValueAt(i,0).toString());
                                }
                                if(tbAPD.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbAPD.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbAPD.getValueAt(i,7).toString()),"% Audit Lengkap",tbAPD.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Kepatuhan APD","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            rendergaris=(LineAndShapeRenderer)areagrafik.getRenderer();
                            rendergaris.setSeriesPaint(0,new Color(0,0,0));
                            rendergaris.setSeriesPaint(1,new Color(214,39,40));
                            rendergaris.setSeriesStroke(0,new BasicStroke(3.5f));
                            rendergaris.setSeriesStroke(1,new BasicStroke(2.5f));
                            rendergaris.setBaseShapesVisible(true);
                            rendergaris.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            rendergaris.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeAPD.getRowCount()-1;i++){
                                if(tbAPD.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbAPD.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbAPD.getValueAt(i,5).toString()),"% Kepatuhan",tbAPD.getValueAt(i,0).toString());
                                }
                                if(tbAPD.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbAPD.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbAPD.getValueAt(i,7).toString()),"% Audit Lengkap",tbAPD.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Kepatuhan APD","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            renderbatang=(BarRenderer)areagrafik.getRenderer();
                            renderbatang.setSeriesPaint(0,new Color(0,0,0));
                            renderbatang.setSeriesPaint(1,new Color(214,39,40));
                            renderbatang.setShadowVisible(false);
                            renderbatang.setItemMargin(0.05);
                            renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            renderbatang.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                    }
                }else if(TabRawat.getSelectedIndex()==1){
                    switch (pilihan) {
                        case "Grafik Garis":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeFasilitasAPD.getRowCount()-1;i++){
                                if(tbFasilitasAPD.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbFasilitasAPD.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitasAPD.getValueAt(i,5).toString()),"% Kepatuhan",tbFasilitasAPD.getValueAt(i,0).toString());
                                }
                                if(tbFasilitasAPD.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbFasilitasAPD.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitasAPD.getValueAt(i,7).toString()),"% Audit Lengkap",tbFasilitasAPD.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Fasilitas APD","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            rendergaris=(LineAndShapeRenderer)areagrafik.getRenderer();
                            rendergaris.setSeriesPaint(0,new Color(0,0,0));
                            rendergaris.setSeriesPaint(1,new Color(214,39,40));
                            rendergaris.setSeriesStroke(0,new BasicStroke(3.5f));
                            rendergaris.setSeriesStroke(1,new BasicStroke(2.5f));
                            rendergaris.setBaseShapesVisible(true);
                            rendergaris.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            rendergaris.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeFasilitasAPD.getRowCount()-1;i++){
                                if(tbFasilitasAPD.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbFasilitasAPD.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitasAPD.getValueAt(i,5).toString()),"% Kepatuhan",tbFasilitasAPD.getValueAt(i,0).toString());
                                }
                                if(tbFasilitasAPD.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbFasilitasAPD.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitasAPD.getValueAt(i,7).toString()),"% Audit Lengkap",tbFasilitasAPD.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Fasilitas APD","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            renderbatang=(BarRenderer)areagrafik.getRenderer();
                            renderbatang.setSeriesPaint(0,new Color(0,0,0));
                            renderbatang.setSeriesPaint(1,new Color(214,39,40));
                            renderbatang.setShadowVisible(false);
                            renderbatang.setItemMargin(0.05);
                            renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            renderbatang.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                    }
                }else if(TabRawat.getSelectedIndex()==2){
                    switch (pilihan) {
                        case "Grafik Garis":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeBendaTajam.getRowCount()-1;i++){
                                if(tbBendaTajam.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbBendaTajam.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbBendaTajam.getValueAt(i,5).toString()),"% Kepatuhan",tbBendaTajam.getValueAt(i,0).toString());
                                }
                                if(tbBendaTajam.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbBendaTajam.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbBendaTajam.getValueAt(i,7).toString()),"% Audit Lengkap",tbBendaTajam.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Benda Tajam","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            rendergaris=(LineAndShapeRenderer)areagrafik.getRenderer();
                            rendergaris.setSeriesPaint(0,new Color(0,0,0));
                            rendergaris.setSeriesPaint(1,new Color(214,39,40));
                            rendergaris.setSeriesStroke(0,new BasicStroke(3.5f));
                            rendergaris.setSeriesStroke(1,new BasicStroke(2.5f));
                            rendergaris.setBaseShapesVisible(true);
                            rendergaris.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            rendergaris.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeBendaTajam.getRowCount()-1;i++){
                                if(tbBendaTajam.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbBendaTajam.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbBendaTajam.getValueAt(i,5).toString()),"% Kepatuhan",tbBendaTajam.getValueAt(i,0).toString());
                                }
                                if(tbBendaTajam.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbBendaTajam.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbBendaTajam.getValueAt(i,7).toString()),"% Audit Lengkap",tbBendaTajam.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Benda Tajam","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            renderbatang=(BarRenderer)areagrafik.getRenderer();
                            renderbatang.setSeriesPaint(0,new Color(0,0,0));
                            renderbatang.setSeriesPaint(1,new Color(214,39,40));
                            renderbatang.setShadowVisible(false);
                            renderbatang.setItemMargin(0.05);
                            renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            renderbatang.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                    }
                }else if(TabRawat.getSelectedIndex()==3){
                    switch (pilihan) {
                        case "Grafik Garis":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeLimbah.getRowCount()-1;i++){
                                if(tbLimbah.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbLimbah.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbLimbah.getValueAt(i,5).toString()),"% Kepatuhan",tbLimbah.getValueAt(i,0).toString());
                                }
                                if(tbLimbah.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbLimbah.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbLimbah.getValueAt(i,7).toString()),"% Audit Lengkap",tbLimbah.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Pembuangan Limbah","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            rendergaris=(LineAndShapeRenderer)areagrafik.getRenderer();
                            rendergaris.setSeriesPaint(0,new Color(0,0,0));
                            rendergaris.setSeriesPaint(1,new Color(214,39,40));
                            rendergaris.setSeriesStroke(0,new BasicStroke(3.5f));
                            rendergaris.setSeriesStroke(1,new BasicStroke(2.5f));
                            rendergaris.setBaseShapesVisible(true);
                            rendergaris.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            rendergaris.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeLimbah.getRowCount()-1;i++){
                                if(tbLimbah.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbLimbah.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbLimbah.getValueAt(i,5).toString()),"% Kepatuhan",tbLimbah.getValueAt(i,0).toString());
                                }
                                if(tbLimbah.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbLimbah.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbLimbah.getValueAt(i,7).toString()),"% Audit Lengkap",tbLimbah.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Pembuangan Limbah","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            renderbatang=(BarRenderer)areagrafik.getRenderer();
                            renderbatang.setSeriesPaint(0,new Color(0,0,0));
                            renderbatang.setSeriesPaint(1,new Color(214,39,40));
                            renderbatang.setShadowVisible(false);
                            renderbatang.setItemMargin(0.05);
                            renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            renderbatang.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                    }
                }else if(TabRawat.getSelectedIndex()==4){
                    switch (pilihan) {
                        case "Grafik Garis":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeLimbahCair.getRowCount()-1;i++){
                                if(tbLimbahCair.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbLimbahCair.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbLimbahCair.getValueAt(i,5).toString()),"% Kepatuhan",tbLimbahCair.getValueAt(i,0).toString());
                                }
                                if(tbLimbahCair.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbLimbahCair.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbLimbahCair.getValueAt(i,7).toString()),"% Audit Lengkap",tbLimbahCair.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Limbah Cair Infeksius","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            rendergaris=(LineAndShapeRenderer)areagrafik.getRenderer();
                            rendergaris.setSeriesPaint(0,new Color(0,0,0));
                            rendergaris.setSeriesPaint(1,new Color(214,39,40));
                            rendergaris.setSeriesStroke(0,new BasicStroke(3.5f));
                            rendergaris.setSeriesStroke(1,new BasicStroke(2.5f));
                            rendergaris.setBaseShapesVisible(true);
                            rendergaris.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            rendergaris.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeLimbahCair.getRowCount()-1;i++){
                                if(tbLimbahCair.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbLimbahCair.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbLimbahCair.getValueAt(i,5).toString()),"% Kepatuhan",tbLimbahCair.getValueAt(i,0).toString());
                                }
                                if(tbLimbahCair.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbLimbahCair.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbLimbahCair.getValueAt(i,7).toString()),"% Audit Lengkap",tbLimbahCair.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Limbah Cair Infeksius","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            renderbatang=(BarRenderer)areagrafik.getRenderer();
                            renderbatang.setSeriesPaint(0,new Color(0,0,0));
                            renderbatang.setSeriesPaint(1,new Color(214,39,40));
                            renderbatang.setShadowVisible(false);
                            renderbatang.setItemMargin(0.05);
                            renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            renderbatang.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                    }
                }else if(TabRawat.getSelectedIndex()==5){
                    switch (pilihan) {
                        case "Grafik Garis":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeDarah.getRowCount()-1;i++){
                                if(tbDarah.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbDarah.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbDarah.getValueAt(i,5).toString()),"% Kepatuhan",tbDarah.getValueAt(i,0).toString());
                                }
                                if(tbDarah.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbDarah.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbDarah.getValueAt(i,7).toString()),"% Audit Lengkap",tbDarah.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Penanganan Darah","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            rendergaris=(LineAndShapeRenderer)areagrafik.getRenderer();
                            rendergaris.setSeriesPaint(0,new Color(0,0,0));
                            rendergaris.setSeriesPaint(1,new Color(214,39,40));
                            rendergaris.setSeriesStroke(0,new BasicStroke(3.5f));
                            rendergaris.setSeriesStroke(1,new BasicStroke(2.5f));
                            rendergaris.setBaseShapesVisible(true);
                            rendergaris.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            rendergaris.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeDarah.getRowCount()-1;i++){
                                if(tbDarah.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbDarah.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbDarah.getValueAt(i,5).toString()),"% Kepatuhan",tbDarah.getValueAt(i,0).toString());
                                }
                                if(tbDarah.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbDarah.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbDarah.getValueAt(i,7).toString()),"% Audit Lengkap",tbDarah.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Penanganan Darah","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            renderbatang=(BarRenderer)areagrafik.getRenderer();
                            renderbatang.setSeriesPaint(0,new Color(0,0,0));
                            renderbatang.setSeriesPaint(1,new Color(214,39,40));
                            renderbatang.setShadowVisible(false);
                            renderbatang.setItemMargin(0.05);
                            renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            renderbatang.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                    }
                }else if(TabRawat.getSelectedIndex()==6){
                    switch (pilihan) {
                        case "Grafik Garis":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModePenempatanPasien.getRowCount()-1;i++){
                                if(tbPenempatanPasien.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbPenempatanPasien.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbPenempatanPasien.getValueAt(i,5).toString()),"% Kepatuhan",tbPenempatanPasien.getValueAt(i,0).toString());
                                }
                                if(tbPenempatanPasien.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbPenempatanPasien.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbPenempatanPasien.getValueAt(i,7).toString()),"% Audit Lengkap",tbPenempatanPasien.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Penempatan Pasien","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            rendergaris=(LineAndShapeRenderer)areagrafik.getRenderer();
                            rendergaris.setSeriesPaint(0,new Color(0,0,0));
                            rendergaris.setSeriesPaint(1,new Color(214,39,40));
                            rendergaris.setSeriesStroke(0,new BasicStroke(3.5f));
                            rendergaris.setSeriesStroke(1,new BasicStroke(2.5f));
                            rendergaris.setBaseShapesVisible(true);
                            rendergaris.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            rendergaris.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModePenempatanPasien.getRowCount()-1;i++){
                                if(tbPenempatanPasien.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbPenempatanPasien.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbPenempatanPasien.getValueAt(i,5).toString()),"% Kepatuhan",tbPenempatanPasien.getValueAt(i,0).toString());
                                }
                                if(tbPenempatanPasien.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbPenempatanPasien.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbPenempatanPasien.getValueAt(i,7).toString()),"% Audit Lengkap",tbPenempatanPasien.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Penempatan Pasien","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            renderbatang=(BarRenderer)areagrafik.getRenderer();
                            renderbatang.setSeriesPaint(0,new Color(0,0,0));
                            renderbatang.setSeriesPaint(1,new Color(214,39,40));
                            renderbatang.setShadowVisible(false);
                            renderbatang.setItemMargin(0.05);
                            renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            renderbatang.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                    }
                }else if(TabRawat.getSelectedIndex()==7){
                    switch (pilihan) {
                        case "Grafik Garis":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeLinenKotor.getRowCount()-1;i++){
                                if(tbLinenKotor.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbLinenKotor.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbLinenKotor.getValueAt(i,5).toString()),"% Kepatuhan",tbLinenKotor.getValueAt(i,0).toString());
                                }
                                if(tbLinenKotor.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbLinenKotor.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbLinenKotor.getValueAt(i,7).toString()),"% Audit Lengkap",tbLinenKotor.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Linen Kotor","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            rendergaris=(LineAndShapeRenderer)areagrafik.getRenderer();
                            rendergaris.setSeriesPaint(0,new Color(0,0,0));
                            rendergaris.setSeriesPaint(1,new Color(214,39,40));
                            rendergaris.setSeriesStroke(0,new BasicStroke(3.5f));
                            rendergaris.setSeriesStroke(1,new BasicStroke(2.5f));
                            rendergaris.setBaseShapesVisible(true);
                            rendergaris.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            rendergaris.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeLinenKotor.getRowCount()-1;i++){
                                if(tbLinenKotor.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbLinenKotor.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbLinenKotor.getValueAt(i,5).toString()),"% Kepatuhan",tbLinenKotor.getValueAt(i,0).toString());
                                }
                                if(tbLinenKotor.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbLinenKotor.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbLinenKotor.getValueAt(i,7).toString()),"% Audit Lengkap",tbLinenKotor.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Linen Kotor","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            renderbatang=(BarRenderer)areagrafik.getRenderer();
                            renderbatang.setSeriesPaint(0,new Color(0,0,0));
                            renderbatang.setSeriesPaint(1,new Color(214,39,40));
                            renderbatang.setShadowVisible(false);
                            renderbatang.setItemMargin(0.05);
                            renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            renderbatang.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                    }
                }else if(TabRawat.getSelectedIndex()==8){
                    switch (pilihan) {
                        case "Grafik Garis":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeSterilisasi.getRowCount()-1;i++){
                                if(tbSterilisasi.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbSterilisasi.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbSterilisasi.getValueAt(i,5).toString()),"% Kepatuhan",tbSterilisasi.getValueAt(i,0).toString());
                                }
                                if(tbSterilisasi.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbSterilisasi.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbSterilisasi.getValueAt(i,7).toString()),"% Audit Lengkap",tbSterilisasi.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Sterilisasi Alat","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            rendergaris=(LineAndShapeRenderer)areagrafik.getRenderer();
                            rendergaris.setSeriesPaint(0,new Color(0,0,0));
                            rendergaris.setSeriesPaint(1,new Color(214,39,40));
                            rendergaris.setSeriesStroke(0,new BasicStroke(3.5f));
                            rendergaris.setSeriesStroke(1,new BasicStroke(2.5f));
                            rendergaris.setBaseShapesVisible(true);
                            rendergaris.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            rendergaris.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeSterilisasi.getRowCount()-1;i++){
                                if(tbSterilisasi.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbSterilisasi.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbSterilisasi.getValueAt(i,5).toString()),"% Kepatuhan",tbSterilisasi.getValueAt(i,0).toString());
                                }
                                if(tbSterilisasi.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbSterilisasi.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbSterilisasi.getValueAt(i,7).toString()),"% Audit Lengkap",tbSterilisasi.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Sterilisasi Alat","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            renderbatang=(BarRenderer)areagrafik.getRenderer();
                            renderbatang.setSeriesPaint(0,new Color(0,0,0));
                            renderbatang.setSeriesPaint(1,new Color(214,39,40));
                            renderbatang.setShadowVisible(false);
                            renderbatang.setItemMargin(0.05);
                            renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            renderbatang.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                    }
                }else if(TabRawat.getSelectedIndex()==9){
                    switch (pilihan) {
                        case "Grafik Garis":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeKamarJenazah.getRowCount()-1;i++){
                                if(tbKamarJenazah.getValueAt(i,4).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbKamarJenazah.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKamarJenazah.getValueAt(i,4).toString()),"% Kepatuhan",tbKamarJenazah.getValueAt(i,0).toString());
                                }
                                if(tbKamarJenazah.getValueAt(i,6).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbKamarJenazah.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKamarJenazah.getValueAt(i,6).toString()),"% Audit Lengkap",tbKamarJenazah.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Kamar Jenazah","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            rendergaris=(LineAndShapeRenderer)areagrafik.getRenderer();
                            rendergaris.setSeriesPaint(0,new Color(0,0,0));
                            rendergaris.setSeriesPaint(1,new Color(214,39,40));
                            rendergaris.setSeriesStroke(0,new BasicStroke(3.5f));
                            rendergaris.setSeriesStroke(1,new BasicStroke(2.5f));
                            rendergaris.setBaseShapesVisible(true);
                            rendergaris.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            rendergaris.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeKamarJenazah.getRowCount()-1;i++){
                                if(tbKamarJenazah.getValueAt(i,4).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbKamarJenazah.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKamarJenazah.getValueAt(i,4).toString()),"% Kepatuhan",tbKamarJenazah.getValueAt(i,0).toString());
                                }
                                if(tbKamarJenazah.getValueAt(i,6).toString().equals("-")){
                                    dcd.setValue(null,"% Audit Lengkap",tbKamarJenazah.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKamarJenazah.getValueAt(i,6).toString()),"% Audit Lengkap",tbKamarJenazah.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Kamar Jenazah","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Audit Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            renderbatang=(BarRenderer)areagrafik.getRenderer();
                            renderbatang.setSeriesPaint(0,new Color(0,0,0));
                            renderbatang.setSeriesPaint(1,new Color(214,39,40));
                            renderbatang.setShadowVisible(false);
                            renderbatang.setItemMargin(0.05);
                            renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            renderbatang.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Audit PPI",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                    }
                }
            }
        }else{
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }
    }//GEN-LAST:event_BtnGrafikActionPerformed

    private void BtnGrafikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnGrafikKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnGrafikActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnAll,BtnPrint);
        }
    }//GEN-LAST:event_BtnGrafikKeyPressed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnGrafik,BtnKeluar);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnPrint,ThnCari);}
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        if(TabRawat.getSelectedIndex()==0){
            if((new File("./cache/rekapauditppiapd"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapauditppiapd"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilAPD());
            }
        }else if(TabRawat.getSelectedIndex()==1){
            if((new File("./cache/rekapauditppifasilitasapd"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapauditppifasilitasapd"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilFasilitasAPD());
            }
        }else if(TabRawat.getSelectedIndex()==2){
            if((new File("./cache/rekapauditppibendatajam"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapauditppibendatajam"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilBendaTajam());
            }
        }else if(TabRawat.getSelectedIndex()==3){
            if((new File("./cache/rekapauditppilimbah"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapauditppilimbah"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilLimbah());
            }
        }else if(TabRawat.getSelectedIndex()==4){
            if((new File("./cache/rekapauditppilimbahcair"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapauditppilimbahcair"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilLimbahCair());
            }
        }else if(TabRawat.getSelectedIndex()==5){
            if((new File("./cache/rekapauditppidarah"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapauditppidarah"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilDarah());
            }
        }else if(TabRawat.getSelectedIndex()==6){
            if((new File("./cache/rekapauditppipenempatanpasien"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapauditppipenempatanpasien"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilPenempatanPasien());
            }
        }else if(TabRawat.getSelectedIndex()==7){
            if((new File("./cache/rekapauditppilinenkotor"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapauditppilinenkotor"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilLinenKotor());
            }
        }else if(TabRawat.getSelectedIndex()==8){
            if((new File("./cache/rekapauditppisterilisasi"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapauditppisterilisasi"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilSterilisasi());
            }
        }else if(TabRawat.getSelectedIndex()==9){
            if((new File("./cache/rekapauditppikamarjenazah"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapauditppikamarjenazah"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilKamarJenazah());
            }
        }
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt,TCari,BtnAll);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            CmbPeriode.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        if(TabRawat.getSelectedIndex()==0){
            runBackground(() ->{
                unduhPegawai();
                unduhAPD();
                tampilAPD();
            });
        }else if(TabRawat.getSelectedIndex()==1){
            runBackground(() ->{
                unduhRuang();
                unduhFasilitasAPD();
                tampilFasilitasAPD();
            });
        }else if(TabRawat.getSelectedIndex()==2){
            runBackground(() ->{
                unduhRuang();
                unduhBendaTajam();
                tampilBendaTajam();
            });
        }else if(TabRawat.getSelectedIndex()==3){
            runBackground(() ->{
                unduhRuang();
                unduhLimbah();
                tampilLimbah();
            });
        }else if(TabRawat.getSelectedIndex()==4){
            runBackground(() ->{
                unduhRuang();
                unduhLimbahCair();
                tampilLimbahCair();
            });
        }else if(TabRawat.getSelectedIndex()==5){
            runBackground(() ->{
                unduhRuang();
                unduhDarah();
                tampilDarah();
            });
        }else if(TabRawat.getSelectedIndex()==6){
            runBackground(() ->{
                unduhRuang();
                unduhPenempatanPasien();
                tampilPenempatanPasien();
            });
        }else if(TabRawat.getSelectedIndex()==7){
            runBackground(() ->{
                unduhRuang();
                unduhLinenKotor();
                tampilLinenKotor();
            });
        }else if(TabRawat.getSelectedIndex()==8){
            runBackground(() ->{
                unduhRuang();
                unduhSterilisasi();
                tampilSterilisasi();
            });
        }else if(TabRawat.getSelectedIndex()==9){
            runBackground(() ->{
                unduhKamarJenazah();
                tampilKamarJenazah();
            });
        }
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnCari,BtnGrafik);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void CmbPeriodeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CmbPeriodeKeyPressed
        Valid.pindah(evt,ThnCari,TCari);
    }//GEN-LAST:event_CmbPeriodeKeyPressed

    private void ChkAccorAPDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorAPDActionPerformed
        if(tbAPD.getSelectedRow()!= -1){
            isMenuAPD();
            tampilRincianAPD();
        }else{
            ChkAccorAPD.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorAPDActionPerformed

    private void tbAPDMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbAPDMouseClicked
        if(tabModeAPD.getRowCount()!=0){
            try {
                isMenuAPD();
                if(tbAPD.getSelectedRow()!= -1){
                    tampilRincianAPD();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbAPDMouseClicked

    private void tbAPDKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbAPDKeyReleased
        if(tabModeAPD.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbAPD.getSelectedRow()!= -1){
                    tampilRincianAPD();
                }
            }
        }
    }//GEN-LAST:event_tbAPDKeyReleased

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        BtnCariActionPerformed(null);
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        BtnCariActionPerformed(null);
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        BtnCariActionPerformed(null);
                    }
                }
            });
        }
    }//GEN-LAST:event_formWindowOpened

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if(TabRawat.getSelectedIndex()==0){
            if(new File("./cache/rekapauditppiapd"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapauditppiapd"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilAPD());
            }else{
                runBackground(() ->{
                    unduhPegawai();
                    unduhAPD();
                    tampilAPD();
                });
            }
        }else if(TabRawat.getSelectedIndex()==1){
            if(new File("./cache/rekapauditppifasilitasapd"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapauditppifasilitasapd"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilFasilitasAPD());
            }else{
                runBackground(() ->{
                    unduhRuang();
                    unduhFasilitasAPD();
                    tampilFasilitasAPD();
                });
            }
        }else if(TabRawat.getSelectedIndex()==2){
            if(new File("./cache/rekapauditppibendatajam"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapauditppibendatajam"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilBendaTajam());
            }else{
                runBackground(() ->{
                    unduhRuang();
                    unduhBendaTajam();
                    tampilBendaTajam();
                });
            }
        }else if(TabRawat.getSelectedIndex()==3){
            if(new File("./cache/rekapauditppilimbah"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapauditppilimbah"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilLimbah());
            }else{
                runBackground(() ->{
                    unduhRuang();
                    unduhLimbah();
                    tampilLimbah();
                });
            }
        }else if(TabRawat.getSelectedIndex()==4){
            if(new File("./cache/rekapauditppilimbahcair"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapauditppilimbahcair"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilLimbahCair());
            }else{
                runBackground(() ->{
                    unduhRuang();
                    unduhLimbahCair();
                    tampilLimbahCair();
                });
            }
        }else if(TabRawat.getSelectedIndex()==5){
            if(new File("./cache/rekapauditppidarah"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapauditppidarah"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilDarah());
            }else{
                runBackground(() ->{
                    unduhRuang();
                    unduhDarah();
                    tampilDarah();
                });
            }
        }else if(TabRawat.getSelectedIndex()==6){
            if(new File("./cache/rekapauditppipenempatanpasien"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapauditppipenempatanpasien"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilPenempatanPasien());
            }else{
                runBackground(() ->{
                    unduhRuang();
                    unduhPenempatanPasien();
                    tampilPenempatanPasien();
                });
            }
        }else if(TabRawat.getSelectedIndex()==7){
            if(new File("./cache/rekapauditppilinenkotor"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapauditppilinenkotor"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilLinenKotor());
            }else{
                runBackground(() ->{
                    unduhRuang();
                    unduhLinenKotor();
                    tampilLinenKotor();
                });
            }
        }else if(TabRawat.getSelectedIndex()==8){
            if(new File("./cache/rekapauditppisterilisasi"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapauditppisterilisasi"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilSterilisasi());
            }else{
                runBackground(() ->{
                    unduhRuang();
                    unduhSterilisasi();
                    tampilSterilisasi();
                });
            }
        }else if(TabRawat.getSelectedIndex()==9){
            if(new File("./cache/rekapauditppikamarjenazah"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapauditppikamarjenazah"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilKamarJenazah());
            }else{
                runBackground(() ->{
                    unduhKamarJenazah();
                    tampilKamarJenazah();
                });
            }
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void TabRincianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRincianMouseClicked
        if(tbAPD.getSelectedRow()!= -1){
            tampilRincianAPD();
        }
    }//GEN-LAST:event_TabRincianMouseClicked

    private void ChkAccorFasilitasAPDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorFasilitasAPDActionPerformed
        if(tbFasilitasAPD.getSelectedRow()!= -1){
            isMenuFasilitasAPD();
            tampilRincianFasilitasAPD();
        }else{
            ChkAccorFasilitasAPD.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorFasilitasAPDActionPerformed

    private void tbFasilitasAPDMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbFasilitasAPDMouseClicked
        if(tabModeFasilitasAPD.getRowCount()!=0){
            try {
                isMenuFasilitasAPD();
                if(tbFasilitasAPD.getSelectedRow()!= -1){
                    tampilRincianFasilitasAPD();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbFasilitasAPDMouseClicked

    private void tbFasilitasAPDKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbFasilitasAPDKeyReleased
        if(tabModeFasilitasAPD.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbFasilitasAPD.getSelectedRow()!= -1){
                    tampilRincianFasilitasAPD();
                }
            }
        }
    }//GEN-LAST:event_tbFasilitasAPDKeyReleased

    private void ChkAccorBendaTajamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorBendaTajamActionPerformed
        if(tbBendaTajam.getSelectedRow()!= -1){
            isMenuBendaTajam();
            tampilRincianBendaTajam();
        }else{
            ChkAccorBendaTajam.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorBendaTajamActionPerformed

    private void tbBendaTajamMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbBendaTajamMouseClicked
        if(tabModeBendaTajam.getRowCount()!=0){
            try {
                isMenuBendaTajam();
                if(tbBendaTajam.getSelectedRow()!= -1){
                    tampilRincianBendaTajam();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbBendaTajamMouseClicked

    private void tbBendaTajamKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbBendaTajamKeyReleased
        if(tabModeBendaTajam.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbBendaTajam.getSelectedRow()!= -1){
                    tampilRincianBendaTajam();
                }
            }
        }
    }//GEN-LAST:event_tbBendaTajamKeyReleased

    private void ChkAccorLimbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorLimbahActionPerformed
        if(tbLimbah.getSelectedRow()!= -1){
            isMenuLimbah();
            tampilRincianLimbah();
        }else{
            ChkAccorLimbah.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorLimbahActionPerformed

    private void tbLimbahMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbLimbahMouseClicked
        if(tabModeLimbah.getRowCount()!=0){
            try {
                isMenuLimbah();
                if(tbLimbah.getSelectedRow()!= -1){
                    tampilRincianLimbah();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbLimbahMouseClicked

    private void tbLimbahKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbLimbahKeyReleased
        if(tabModeLimbah.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbLimbah.getSelectedRow()!= -1){
                    tampilRincianLimbah();
                }
            }
        }
    }//GEN-LAST:event_tbLimbahKeyReleased

    private void ChkAccorLimbahCairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorLimbahCairActionPerformed
        if(tbLimbahCair.getSelectedRow()!= -1){
            isMenuLimbahCair();
            tampilRincianLimbahCair();
        }else{
            ChkAccorLimbahCair.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorLimbahCairActionPerformed

    private void tbLimbahCairMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbLimbahCairMouseClicked
        if(tabModeLimbahCair.getRowCount()!=0){
            try {
                isMenuLimbahCair();
                if(tbLimbahCair.getSelectedRow()!= -1){
                    tampilRincianLimbahCair();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbLimbahCairMouseClicked

    private void tbLimbahCairKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbLimbahCairKeyReleased
        if(tabModeLimbahCair.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbLimbahCair.getSelectedRow()!= -1){
                    tampilRincianLimbahCair();
                }
            }
        }
    }//GEN-LAST:event_tbLimbahCairKeyReleased

    private void ChkAccorDarahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorDarahActionPerformed
        if(tbDarah.getSelectedRow()!= -1){
            isMenuDarah();
            tampilRincianDarah();
        }else{
            ChkAccorDarah.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorDarahActionPerformed

    private void tbDarahMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbDarahMouseClicked
        if(tabModeDarah.getRowCount()!=0){
            try {
                isMenuDarah();
                if(tbDarah.getSelectedRow()!= -1){
                    tampilRincianDarah();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbDarahMouseClicked

    private void tbDarahKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbDarahKeyReleased
        if(tabModeDarah.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbDarah.getSelectedRow()!= -1){
                    tampilRincianDarah();
                }
            }
        }
    }//GEN-LAST:event_tbDarahKeyReleased

    private void ChkAccorPenempatanPasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorPenempatanPasienActionPerformed
        if(tbPenempatanPasien.getSelectedRow()!= -1){
            isMenuPenempatanPasien();
            tampilRincianPenempatanPasien();
        }else{
            ChkAccorPenempatanPasien.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorPenempatanPasienActionPerformed

    private void tbPenempatanPasienMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPenempatanPasienMouseClicked
        if(tabModePenempatanPasien.getRowCount()!=0){
            try {
                isMenuPenempatanPasien();
                if(tbPenempatanPasien.getSelectedRow()!= -1){
                    tampilRincianPenempatanPasien();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbPenempatanPasienMouseClicked

    private void tbPenempatanPasienKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbPenempatanPasienKeyReleased
        if(tabModePenempatanPasien.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbPenempatanPasien.getSelectedRow()!= -1){
                    tampilRincianPenempatanPasien();
                }
            }
        }
    }//GEN-LAST:event_tbPenempatanPasienKeyReleased

    private void ChkAccorLinenKotorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorLinenKotorActionPerformed
        if(tbLinenKotor.getSelectedRow()!= -1){
            isMenuLinenKotor();
            tampilRincianLinenKotor();
        }else{
            ChkAccorLinenKotor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorLinenKotorActionPerformed

    private void tbLinenKotorMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbLinenKotorMouseClicked
        if(tabModeLinenKotor.getRowCount()!=0){
            try {
                isMenuLinenKotor();
                if(tbLinenKotor.getSelectedRow()!= -1){
                    tampilRincianLinenKotor();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbLinenKotorMouseClicked

    private void tbLinenKotorKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbLinenKotorKeyReleased
        if(tabModeLinenKotor.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbLinenKotor.getSelectedRow()!= -1){
                    tampilRincianLinenKotor();
                }
            }
        }
    }//GEN-LAST:event_tbLinenKotorKeyReleased

    private void ChkAccorSterilisasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorSterilisasiActionPerformed
        if(tbSterilisasi.getSelectedRow()!= -1){
            isMenuSterilisasi();
            tampilRincianSterilisasi();
        }else{
            ChkAccorSterilisasi.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorSterilisasiActionPerformed

    private void tbSterilisasiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbSterilisasiMouseClicked
        if(tabModeSterilisasi.getRowCount()!=0){
            try {
                isMenuSterilisasi();
                if(tbSterilisasi.getSelectedRow()!= -1){
                    tampilRincianSterilisasi();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbSterilisasiMouseClicked

    private void tbSterilisasiKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbSterilisasiKeyReleased
        if(tabModeSterilisasi.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbSterilisasi.getSelectedRow()!= -1){
                    tampilRincianSterilisasi();
                }
            }
        }
    }//GEN-LAST:event_tbSterilisasiKeyReleased

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgRekapKepatuhanAuditPPI dialog = new DlgRekapKepatuhanAuditPPI(new javax.swing.JFrame(), true);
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
    private widget.Button BtnGrafik;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.CekBox ChkAccorAPD;
    private widget.CekBox ChkAccorBendaTajam;
    private widget.CekBox ChkAccorDarah;
    private widget.CekBox ChkAccorFasilitasAPD;
    private widget.CekBox ChkAccorLimbah;
    private widget.CekBox ChkAccorLimbahCair;
    private widget.CekBox ChkAccorLinenKotor;
    private widget.CekBox ChkAccorPenempatanPasien;
    private widget.CekBox ChkAccorSterilisasi;
    private widget.ComboBox CmbPeriode;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.PanelBiasa PanelAccorAPD;
    private widget.PanelBiasa PanelAccorBendaTajam;
    private widget.PanelBiasa PanelAccorDarah;
    private widget.PanelBiasa PanelAccorFasilitasAPD;
    private widget.PanelBiasa PanelAccorLimbah;
    private widget.PanelBiasa PanelAccorLimbahCair;
    private widget.PanelBiasa PanelAccorLinenKotor;
    private widget.PanelBiasa PanelAccorPenempatanPasien;
    private widget.PanelBiasa PanelAccorSterilisasi;
    private widget.ScrollPane ScrollAPD;
    private widget.ScrollPane ScrollBendaTajam;
    private widget.ScrollPane ScrollDarah;
    private widget.ScrollPane ScrollDepartemen;
    private widget.ScrollPane ScrollFasilitasAPD;
    private widget.ScrollPane ScrollJabatan;
    private widget.ScrollPane ScrollKamarJenazah;
    private widget.ScrollPane ScrollLimbah;
    private widget.ScrollPane ScrollLimbahCair;
    private widget.ScrollPane ScrollLinenKotor;
    private widget.ScrollPane ScrollPenempatanPasien;
    private widget.ScrollPane ScrollPetugas;
    private widget.ScrollPane ScrollRuangBendaTajam;
    private widget.ScrollPane ScrollRuangDarah;
    private widget.ScrollPane ScrollRuangFasilitasAPD;
    private widget.ScrollPane ScrollRuangLimbah;
    private widget.ScrollPane ScrollRuangLimbahCair;
    private widget.ScrollPane ScrollRuangLinenKotor;
    private widget.ScrollPane ScrollRuangPenempatanPasien;
    private widget.ScrollPane ScrollRuangSterilisasi;
    private widget.ScrollPane ScrollSterilisasi;
    private widget.ScrollPane ScrollTindakan;
    private widget.TextBox TCari;
    private widget.TabPane TabRawat;
    private widget.TabPane TabRincian;
    private widget.ComboBox ThnCari;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrameAPD;
    private widget.InternalFrame internalFrameBendaTajam;
    private widget.InternalFrame internalFrameDarah;
    private widget.InternalFrame internalFrameFasilitasAPD;
    private widget.InternalFrame internalFrameKamarJenazah;
    private widget.InternalFrame internalFrameLimbah;
    private widget.InternalFrame internalFrameLimbahCair;
    private widget.InternalFrame internalFrameLinenKotor;
    private widget.InternalFrame internalFramePenempatanPasien;
    private widget.InternalFrame internalFrameSterilisasi;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label label11;
    private widget.panelisi panelGlass5;
    private widget.Table tbAPD;
    private widget.Table tbBendaTajam;
    private widget.Table tbDarah;
    private widget.Table tbFasilitasAPD;
    private widget.Table tbKamarJenazah;
    private widget.Table tbLimbah;
    private widget.Table tbLimbahCair;
    private widget.Table tbLinenKotor;
    private widget.Table tbPenempatanPasien;
    private widget.Table tbRincianDepartemen;
    private widget.Table tbRincianJabatan;
    private widget.Table tbRincianPetugas;
    private widget.Table tbRincianRuangBendaTajam;
    private widget.Table tbRincianRuangDarah;
    private widget.Table tbRincianRuangFasilitasAPD;
    private widget.Table tbRincianRuangLimbah;
    private widget.Table tbRincianRuangLimbahCair;
    private widget.Table tbRincianRuangLinenKotor;
    private widget.Table tbRincianRuangPenempatanPasien;
    private widget.Table tbRincianRuangSterilisasi;
    private widget.Table tbRincianTindakan;
    private widget.Table tbSterilisasi;
    // End of variables declaration//GEN-END:variables

    private void unduhPegawai(){
        try{
            file=new File("./cache/rekapauditppipegawai.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select pegawai.nik,pegawai.nama,pegawai.jbtn,pegawai.departemen from pegawai order by binary pegawai.nik");
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"NIK\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Nama\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Jabatan\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Departemen\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekapauditppipegawai\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;

            file=new File("./cache/rekapauditppidepartemen.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select departemen.dep_id,departemen.nama from departemen order by departemen.nama");
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"KodeDepartemen\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"NamaDepartemen\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekapauditppidepartemen\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhRuang(){
        try{
            file=new File("./cache/rekapauditppiruang.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select ruang_audit_kepatuhan.id_ruang,ruang_audit_kepatuhan.nama_ruang from ruang_audit_kepatuhan order by binary ruang_audit_kepatuhan.id_ruang");
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"NamaRuang\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekapauditppiruang\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhAPD(){
        try{
            file=new File("./cache/rekapauditppiapd"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_kepatuhan_apd.nik,audit_kepatuhan_apd.tindakan,audit_kepatuhan_apd.tanggal,audit_kepatuhan_apd.topi,audit_kepatuhan_apd.masker,audit_kepatuhan_apd.kacamata,audit_kepatuhan_apd.sarungtangan,audit_kepatuhan_apd.apron,audit_kepatuhan_apd.sepatu from audit_kepatuhan_apd where audit_kepatuhan_apd.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"NIK\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tindakan\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(3)).substring(0,19)).append("\",\"Topi\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Masker\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Kacamata\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Sarungtangan\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Apron\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Sepatu\":\"").append(String.valueOf(rs.getString(9)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekapauditppiapd\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhFasilitasAPD(){
        try{
            file=new File("./cache/rekapauditppifasilitasapd"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_fasilitas_apd.id_ruang,audit_fasilitas_apd.tanggal,audit_fasilitas_apd.audit1,audit_fasilitas_apd.audit2,audit_fasilitas_apd.audit3,audit_fasilitas_apd.audit4,audit_fasilitas_apd.audit5,audit_fasilitas_apd.audit6 from audit_fasilitas_apd where audit_fasilitas_apd.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"Audit1\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit2\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit3\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit4\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit5\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit6\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekapauditppifasilitasapd\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhBendaTajam(){
        try{
            file=new File("./cache/rekapauditppibendatajam"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_pembuangan_benda_tajam.id_ruang,audit_pembuangan_benda_tajam.tanggal,audit_pembuangan_benda_tajam.setiap_injeksi_needle_langsung_dimasukkan_safety_box,audit_pembuangan_benda_tajam.setiap_pemasangan_iv_canula_langsung_dimasukkan_safety_box,audit_pembuangan_benda_tajam.setiap_benda_tajam_jarum_dimasukkan_safety_box,audit_pembuangan_benda_tajam.safety_box_tigaperempat_diganti,audit_pembuangan_benda_tajam.safety_box_keadaan_bersih,audit_pembuangan_benda_tajam.saftey_box_tertutup_setelah_digunakan from audit_pembuangan_benda_tajam where audit_pembuangan_benda_tajam.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"SetiapInjeksiNeedleLangsungDimasukkanSafetyBox\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SetiapPemasanganIvCanulaLangsungDimasukkanSafetyBox\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SetiapBendaTajamJarumDimasukkanSafetyBox\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SafetyBoxTigaperempatDiganti\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SafetyBoxKeadaanBersih\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SafteyBoxTertutupSetelahDigunakan\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekapauditppibendatajam\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhLimbah(){
        try{
            file=new File("./cache/rekapauditppilimbah"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_pembuangan_limbah.id_ruang,audit_pembuangan_limbah.tanggal,audit_pembuangan_limbah.pemisahan_limbah_oleh_penghasil_limbah,audit_pembuangan_limbah.limbah_infeksius_dimasukkan_kantong_kuning,audit_pembuangan_limbah.limbah_noninfeksius_dimasukkan_kantong_hitam,audit_pembuangan_limbah.limbah_tigaperempat_diikat,audit_pembuangan_limbah.limbah_segera_dibawa_kepembuangan_sementara,audit_pembuangan_limbah.kotak_sampah_dalam_kondisi_bersih,audit_pembuangan_limbah.pembersihan_tempat_sampah_dengan_desinfekten,audit_pembuangan_limbah.pembersihan_penampungan_sementara_dengan_desinfekten from audit_pembuangan_limbah where audit_pembuangan_limbah.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"PemisahanLimbahOlehPenghasilLimbah\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"LimbahInfeksiusDimasukkanKantongKuning\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"LimbahNoninfeksiusDimasukkanKantongHitam\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"LimbahTigaperempatDiikat\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"LimbahSegeraDibawaKepembuanganSementara\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"KotakSampahDalamKondisiBersih\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"PembersihanTempatSampahDenganDesinfekten\":\"").append(String.valueOf(rs.getString(9)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"PembersihanPenampunganSementaraDenganDesinfekten\":\"").append(String.valueOf(rs.getString(10)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekapauditppilimbah\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhLimbahCair(){
        try{
            file=new File("./cache/rekapauditppilimbahcair"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_pembuangan_limbah_cair_infeksius.id_ruang,audit_pembuangan_limbah_cair_infeksius.tanggal,audit_pembuangan_limbah_cair_infeksius.audit1,audit_pembuangan_limbah_cair_infeksius.audit2,audit_pembuangan_limbah_cair_infeksius.audit3,audit_pembuangan_limbah_cair_infeksius.audit4,audit_pembuangan_limbah_cair_infeksius.audit5,audit_pembuangan_limbah_cair_infeksius.audit6 from audit_pembuangan_limbah_cair_infeksius where audit_pembuangan_limbah_cair_infeksius.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"Audit1\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit2\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit3\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit4\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit5\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit6\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekapauditppilimbahcair\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhDarah(){
        try{
            file=new File("./cache/rekapauditppidarah"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_penanganan_darah.id_ruang,audit_penanganan_darah.tanggal,audit_penanganan_darah.menggunakan_apd_waktu_membuang_darah,audit_penanganan_darah.komponen_darah_tidak_ada_dilantai,audit_penanganan_darah.membuang_darah_pada_tempat_ditentukan,audit_penanganan_darah.pembersihan_areal_tumbahan_darah,audit_penanganan_darah.apd_dibuang_di_limbah_infeksius,audit_penanganan_darah.melakukan_kebersihan_tangan_setelah_prosedur from audit_penanganan_darah where audit_penanganan_darah.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"MenggunakanApdWaktuMembuangDarah\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"KomponenDarahTidakAdaDilantai\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"MembuangDarahPadaTempatDitentukan\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"PembersihanArealTumbahanDarah\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"ApdDibuangDiLimbahInfeksius\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"MelakukanKebersihanTanganSetelahProsedur\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekapauditppidarah\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhPenempatanPasien(){
        try{
            file=new File("./cache/rekapauditppipenempatanpasien"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_penempatan_pasien.id_ruang,audit_penempatan_pasien.tanggal,audit_penempatan_pasien.audit1,audit_penempatan_pasien.audit2,audit_penempatan_pasien.audit3,audit_penempatan_pasien.audit4,audit_penempatan_pasien.audit5,audit_penempatan_pasien.audit6,audit_penempatan_pasien.audit7,audit_penempatan_pasien.audit8,audit_penempatan_pasien.audit9 from audit_penempatan_pasien where audit_penempatan_pasien.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"Audit1\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit2\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit3\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit4\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit5\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit6\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit7\":\"").append(String.valueOf(rs.getString(9)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit8\":\"").append(String.valueOf(rs.getString(10)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit9\":\"").append(String.valueOf(rs.getString(11)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekapauditppipenempatanpasien\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhLinenKotor(){
        try{
            file=new File("./cache/rekapauditppilinenkotor"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_pengelolaan_linen_kotor.id_ruang,audit_pengelolaan_linen_kotor.tanggal,audit_pengelolaan_linen_kotor.audit1,audit_pengelolaan_linen_kotor.audit2,audit_pengelolaan_linen_kotor.audit3,audit_pengelolaan_linen_kotor.audit4,audit_pengelolaan_linen_kotor.audit5,audit_pengelolaan_linen_kotor.audit6,audit_pengelolaan_linen_kotor.audit7,audit_pengelolaan_linen_kotor.audit8 from audit_pengelolaan_linen_kotor where audit_pengelolaan_linen_kotor.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"Audit1\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit2\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit3\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit4\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit5\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit6\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit7\":\"").append(String.valueOf(rs.getString(9)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit8\":\"").append(String.valueOf(rs.getString(10)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekapauditppilinenkotor\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhSterilisasi(){
        try{
            file=new File("./cache/rekapauditppisterilisasi"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_sterilisasi_alat.id_ruang,audit_sterilisasi_alat.tanggal,audit_sterilisasi_alat.audit1,audit_sterilisasi_alat.audit2,audit_sterilisasi_alat.audit3,audit_sterilisasi_alat.audit4,audit_sterilisasi_alat.audit5,audit_sterilisasi_alat.audit6,audit_sterilisasi_alat.audit7,audit_sterilisasi_alat.audit8,audit_sterilisasi_alat.audit9,audit_sterilisasi_alat.audit10,audit_sterilisasi_alat.audit11 from audit_sterilisasi_alat where audit_sterilisasi_alat.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"Audit1\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit2\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit3\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit4\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit5\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit6\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit7\":\"").append(String.valueOf(rs.getString(9)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit8\":\"").append(String.valueOf(rs.getString(10)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit9\":\"").append(String.valueOf(rs.getString(11)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit10\":\"").append(String.valueOf(rs.getString(12)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit11\":\"").append(String.valueOf(rs.getString(13)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekapauditppisterilisasi\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhKamarJenazah(){
        try{
            file=new File("./cache/rekapauditppikamarjenazah"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_kamar_jenazah.tanggal,audit_kamar_jenazah.audit1,audit_kamar_jenazah.audit2,audit_kamar_jenazah.audit3,audit_kamar_jenazah.audit4,audit_kamar_jenazah.audit5,audit_kamar_jenazah.audit6,audit_kamar_jenazah.audit7,audit_kamar_jenazah.audit8 from audit_kamar_jenazah where audit_kamar_jenazah.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"Tanggal\":\"").append(String.valueOf(rs.getString(1)).substring(0,19)).append("\",\"Audit1\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit2\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit3\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit4\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit5\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit6\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit7\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit8\":\"").append(String.valueOf(rs.getString(9)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekapauditppikamarjenazah\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void bacaPegawai() throws Exception{
        cari=TCari.getText().trim().toLowerCase();
        myObj = new FileReader("./cache/rekapauditppipegawai.iyem");
        root = mapper.readTree(myObj);
        datapegawai = root.path("rekapauditppipegawai");
        myObj.close();
        
        myObj = new FileReader("./cache/rekapauditppidepartemen.iyem");
        root = mapper.readTree(myObj);
        datadepartemen = root.path("rekapauditppidepartemen");
        myObj.close();
        root = null;

        departemenpegawai=new int[datapegawai.size()];
        cocokpegawai=new boolean[datapegawai.size()];
        for(i=0;i<datapegawai.size();i++){
            departemenpegawai[i]=-1;
            for(j=0;j<datadepartemen.size();j++){
                if(datadepartemen.get(j).path("KodeDepartemen").asText().equals(datapegawai.get(i).path("Departemen").asText())){
                    departemenpegawai[i]=j;
                    break;
                }
            }
            if(departemenpegawai[i]>=0){
                cocokpegawai[i]=cari.equals("")||datapegawai.get(i).path("NIK").asText().toLowerCase().contains(cari)||datapegawai.get(i).path("Nama").asText().toLowerCase().contains(cari)||
                        datapegawai.get(i).path("Jabatan").asText().toLowerCase().contains(cari)||datadepartemen.get(departemenpegawai[i]).path("NamaDepartemen").asText().toLowerCase().contains(cari);
            }
        }
    }

    private void bacaRuang() throws Exception{
        cari=TCari.getText().trim().toLowerCase();
        myObj = new FileReader("./cache/rekapauditppiruang.iyem");
        root = mapper.readTree(myObj);
        dataruang = root.path("rekapauditppiruang");
        myObj.close();
        root = null;

        cocokruang=new boolean[dataruang.size()];
        for(i=0;i<dataruang.size();i++){
            cocokruang[i]=cari.equals("")||dataruang.get(i).path("IdRuang").asText().toLowerCase().contains(cari)||dataruang.get(i).path("NamaRuang").asText().toLowerCase().contains(cari);
        }
    }

    private void kosongkanData(){
        dataaudit=null;
        datapegawai=null;
        datadepartemen=null;
        dataruang=null;
        departemenpegawai=null;
        jabatanpegawai=null;
        pegawaiaudit=null;
        cocokpegawai=null;
        cocokruang=null;
        daftarjabatan=null;
        daftartindakan=null;
        jumlah=null;
        audit=null;
        na=null;
        ya=null;
        dinilai=null;
        lengkap=null;
        auditdinilai=null;
        sudahdihitung=null;
        sudahdihitungperiode=null;
        sudahdihitungtindakan=null;
        urutan=null;
    }

    private void tampilAPD(){
        Valid.tabelKosong(tabModeAPD);
        Valid.tabelKosong(tabModeJabatan);
        Valid.tabelKosong(tabModeDepartemen);
        Valid.tabelKosong(tabModePetugas);
        Valid.tabelKosong(tabModeTindakan);
        tahun=ThnCari.getSelectedItem().toString();
        try{
            bacaPegawai();
            myObj = new FileReader("./cache/rekapauditppiapd"+tahun+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapauditppiapd");
            myObj.close();
            root = null;
            jumlah=new int[13];
            audit=new int[13];
            na=new int[13];
            ya=new int[13][7];
            dinilai=new int[13][7];
            lengkap=new int[13];
            auditdinilai=new int[13];
            sudahdihitungperiode=new boolean[datapegawai.size()][13];
            for(JsonNode list:dataaudit){
                indekspegawai=-1;
                awal=0;
                akhir=datapegawai.size()-1;
                while(awal<=akhir){
                    tengah=(awal+akhir)/2;
                    banding=datapegawai.get(tengah).path("NIK").asText().compareTo(list.path("NIK").asText());
                    if(banding<0){
                        awal=tengah+1;
                    }else if(banding>0){
                        akhir=tengah-1;
                    }else{
                        if(cocokpegawai[tengah]==true){
                            indekspegawai=tengah;
                        }
                        break;
                    }
                }
                if(indekspegawai>=0){
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(list.path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(list.path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    audit[periode]++;
                    audit[0]++;
                    if(sudahdihitungperiode[indekspegawai][periode]==false){
                        jumlah[periode]++;
                        sudahdihitungperiode[indekspegawai][periode]=true;
                    }
                    if(sudahdihitungperiode[indekspegawai][0]==false){
                        jumlah[0]++;
                        sudahdihitungperiode[indekspegawai][0]=true;
                    }
                    adaya=false;
                    adatidak=false;
                    if(list.path("Topi").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Topi").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Topi").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Masker").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Masker").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Masker").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Kacamata").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Kacamata").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Kacamata").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Sarungtangan").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Sarungtangan").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Sarungtangan").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Apron").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Apron").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Apron").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Sepatu").asText().equals("Ya")){
                        ya[periode][6]++;
                        ya[periode][0]++;
                        ya[0][6]++;
                        ya[0][0]++;
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Sepatu").asText().equals("Tidak")){
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Sepatu").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(adaya==true||adatidak==true){
                        auditdinilai[periode]++;
                        auditdinilai[0]++;
                        if(adatidak==false){
                            lengkap[periode]++;
                            lengkap[0]++;
                        }
                    }
                }
            }
            if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                for(i=1;i<=12;i++){
                    if(audit[i]>0){
                        tabModeAPD.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(tahun),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModeAPD.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+tahun,""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModeAPD.addRow(new Object[]{
                    "Total :",""+jumlah[0],""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),
                    ""+lengkap[0],(auditdinilai[0]==0?"-":""+(Math.round(lengkap[0]*1000.0/auditdinilai[0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
                    (dinilai[0][5]==0?"-":""+(Math.round(ya[0][5]*1000.0/dinilai[0][5])/10.0)),(dinilai[0][6]==0?"-":""+(Math.round(ya[0][6]*1000.0/dinilai[0][6])/10.0)),
                    ""+na[0]
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModeAPD.getRowCount()>0?tabModeAPD.getRowCount()-1:0));
    }

    private void tampilRincianAPD(){
        Valid.tabelKosong(tabModeJabatan);
        Valid.tabelKosong(tabModeDepartemen);
        Valid.tabelKosong(tabModePetugas);
        Valid.tabelKosong(tabModeTindakan);
        if((ceksukses==false)&&(TabRincian.isVisible()==true)){
            namaperiode=tbAPD.getValueAt(tbAPD.getSelectedRow(),0).toString();
            tahun=tbAPD.getValueAt(0,0).toString().substring(tbAPD.getValueAt(0,0).toString().lastIndexOf(" ")+1);
            if(namaperiode.equals("Total :")){
                periodeawal=tahun+"-01-01 00:00:00";
                periodeakhir=tahun+"-12-31 23:59:59";
            }else if(namaperiode.startsWith("Triwulan ")){
                triwulan=(namaperiode.startsWith("Triwulan IV")?4:(namaperiode.startsWith("Triwulan III")?3:(namaperiode.startsWith("Triwulan II")?2:1)));
                bulanawal=YearMonth.of(Integer.parseInt(namaperiode.substring(namaperiode.lastIndexOf(" ")+1)),(triwulan*3)-2);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.plusMonths(2).atEndOfMonth()+" 23:59:59";
            }else{
                bulanawal=YearMonth.parse(namaperiode,formatbulan);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.atEndOfMonth()+" 23:59:59";
            }
            if(TabRincian.getSelectedIndex()==0){
                try{
                    bacaPegawai();
                    myObj = new FileReader("./cache/rekapauditppiapd"+tahun+".iyem");
                    root = mapper.readTree(myObj);
                    dataaudit = root.path("rekapauditppiapd");
                    myObj.close();
                    root = null;
                    daftarjabatan=new String[datapegawai.size()];
                    for(i=0;i<datapegawai.size();i++){
                        daftarjabatan[i]=datapegawai.get(i).path("Jabatan").asText();
                    }
                    Arrays.sort(daftarjabatan,String.CASE_INSENSITIVE_ORDER);
                    jumlahjabatan=0;
                    for(i=0;i<daftarjabatan.length;i++){
                        if((jumlahjabatan==0)||(daftarjabatan[i].equalsIgnoreCase(daftarjabatan[jumlahjabatan-1])==false)){
                            daftarjabatan[jumlahjabatan]=daftarjabatan[i];
                            jumlahjabatan++;
                        }
                    }
                    jabatanpegawai=new int[datapegawai.size()];
                    for(i=0;i<datapegawai.size();i++){
                        jabatanpegawai[i]=Arrays.binarySearch(daftarjabatan,0,jumlahjabatan,datapegawai.get(i).path("Jabatan").asText(),String.CASE_INSENSITIVE_ORDER);
                    }
                    jumlah=new int[jumlahjabatan];
                    audit=new int[jumlahjabatan];
                    ya=new int[jumlahjabatan][7];
                    dinilai=new int[jumlahjabatan][7];
                    lengkap=new int[jumlahjabatan];
                    auditdinilai=new int[jumlahjabatan];
                    sudahdihitung=new boolean[datapegawai.size()];
                    for(JsonNode list:dataaudit){
                        if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                            indekspegawai=-1;
                            awal=0;
                            akhir=datapegawai.size()-1;
                            while(awal<=akhir){
                                tengah=(awal+akhir)/2;
                                banding=datapegawai.get(tengah).path("NIK").asText().compareTo(list.path("NIK").asText());
                                if(banding<0){
                                    awal=tengah+1;
                                }else if(banding>0){
                                    akhir=tengah-1;
                                }else{
                                    if(cocokpegawai[tengah]==true){
                                        indekspegawai=tengah;
                                    }
                                    break;
                                }
                            }
                            if(indekspegawai>=0){
                                kelompok=jabatanpegawai[indekspegawai];
                                if(sudahdihitung[indekspegawai]==false){
                                    jumlah[kelompok]++;
                                    sudahdihitung[indekspegawai]=true;
                                }
                                audit[kelompok]++;
                                adaya=false;
                                adatidak=false;
                                if(list.path("Topi").asText().equals("Ya")){
                                    ya[kelompok][1]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Topi").asText().equals("Tidak")){
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Masker").asText().equals("Ya")){
                                    ya[kelompok][2]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Masker").asText().equals("Tidak")){
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Kacamata").asText().equals("Ya")){
                                    ya[kelompok][3]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Kacamata").asText().equals("Tidak")){
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Sarungtangan").asText().equals("Ya")){
                                    ya[kelompok][4]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Sarungtangan").asText().equals("Tidak")){
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Apron").asText().equals("Ya")){
                                    ya[kelompok][5]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Apron").asText().equals("Tidak")){
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Sepatu").asText().equals("Ya")){
                                    ya[kelompok][6]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][6]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Sepatu").asText().equals("Tidak")){
                                    dinilai[kelompok][6]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(adaya==true||adatidak==true){
                                    auditdinilai[kelompok]++;
                                    if(adatidak==false){
                                        lengkap[kelompok]++;
                                    }
                                }
                            }
                        }
                    }
                    for(i=0;i<jumlahjabatan;i++){
                        if(jumlah[i]>0){
                            itemtidak="";
                            if(ya[i][1]<dinilai[i][1]){
                                itemtidak=itemtidak+", Topi ("+(dinilai[i][1]-ya[i][1])+")";
                            }
                            if(ya[i][2]<dinilai[i][2]){
                                itemtidak=itemtidak+", Masker ("+(dinilai[i][2]-ya[i][2])+")";
                            }
                            if(ya[i][3]<dinilai[i][3]){
                                itemtidak=itemtidak+", Kacamata ("+(dinilai[i][3]-ya[i][3])+")";
                            }
                            if(ya[i][4]<dinilai[i][4]){
                                itemtidak=itemtidak+", Sarung Tangan ("+(dinilai[i][4]-ya[i][4])+")";
                            }
                            if(ya[i][5]<dinilai[i][5]){
                                itemtidak=itemtidak+", Apron ("+(dinilai[i][5]-ya[i][5])+")";
                            }
                            if(ya[i][6]<dinilai[i][6]){
                                itemtidak=itemtidak+", Sepatu ("+(dinilai[i][6]-ya[i][6])+")";
                            }
                            if(itemtidak.length()>0){
                                itemtidak=itemtidak.substring(2);
                            }
                            tabModeJabatan.addRow(new Object[]{
                                daftarjabatan[i],""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],(dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),
                                ""+lengkap[i],(auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),itemtidak
                            });
                        }
                    }
                    if(tabModeJabatan.getRowCount()>0){
                        i=tbAPD.getSelectedRow();
                        tabModeJabatan.addRow(new Object[]{
                            "Total :",tbAPD.getValueAt(i,1),tbAPD.getValueAt(i,2),tbAPD.getValueAt(i,3),tbAPD.getValueAt(i,4),tbAPD.getValueAt(i,5),tbAPD.getValueAt(i,6),tbAPD.getValueAt(i,7),""
                        });
                    }
                }catch(Exception e){
                    System.out.println("Notifikasi : "+e);
                }finally {
                    if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                    root = null;
                    kosongkanData();
                }
            }else if(TabRincian.getSelectedIndex()==1){
                try{
                    bacaPegawai();
                    myObj = new FileReader("./cache/rekapauditppiapd"+tahun+".iyem");
                    root = mapper.readTree(myObj);
                    dataaudit = root.path("rekapauditppiapd");
                    myObj.close();
                    root = null;
                    jumlah=new int[datadepartemen.size()];
                    audit=new int[datadepartemen.size()];
                    ya=new int[datadepartemen.size()][7];
                    dinilai=new int[datadepartemen.size()][7];
                    lengkap=new int[datadepartemen.size()];
                    auditdinilai=new int[datadepartemen.size()];
                    sudahdihitung=new boolean[datapegawai.size()];
                    for(JsonNode list:dataaudit){
                        if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                            indekspegawai=-1;
                            awal=0;
                            akhir=datapegawai.size()-1;
                            while(awal<=akhir){
                                tengah=(awal+akhir)/2;
                                banding=datapegawai.get(tengah).path("NIK").asText().compareTo(list.path("NIK").asText());
                                if(banding<0){
                                    awal=tengah+1;
                                }else if(banding>0){
                                    akhir=tengah-1;
                                }else{
                                    if(cocokpegawai[tengah]==true){
                                        indekspegawai=tengah;
                                    }
                                    break;
                                }
                            }
                            if(indekspegawai>=0){
                                kelompok=departemenpegawai[indekspegawai];
                                if(sudahdihitung[indekspegawai]==false){
                                    jumlah[kelompok]++;
                                    sudahdihitung[indekspegawai]=true;
                                }
                                audit[kelompok]++;
                                adaya=false;
                                adatidak=false;
                                if(list.path("Topi").asText().equals("Ya")){
                                    ya[kelompok][1]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Topi").asText().equals("Tidak")){
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Masker").asText().equals("Ya")){
                                    ya[kelompok][2]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Masker").asText().equals("Tidak")){
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Kacamata").asText().equals("Ya")){
                                    ya[kelompok][3]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Kacamata").asText().equals("Tidak")){
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Sarungtangan").asText().equals("Ya")){
                                    ya[kelompok][4]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Sarungtangan").asText().equals("Tidak")){
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Apron").asText().equals("Ya")){
                                    ya[kelompok][5]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Apron").asText().equals("Tidak")){
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Sepatu").asText().equals("Ya")){
                                    ya[kelompok][6]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][6]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Sepatu").asText().equals("Tidak")){
                                    dinilai[kelompok][6]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(adaya==true||adatidak==true){
                                    auditdinilai[kelompok]++;
                                    if(adatidak==false){
                                        lengkap[kelompok]++;
                                    }
                                }
                            }
                        }
                    }
                    for(i=0;i<datadepartemen.size();i++){
                        if(jumlah[i]>0){
                            itemtidak="";
                            if(ya[i][1]<dinilai[i][1]){
                                itemtidak=itemtidak+", Topi ("+(dinilai[i][1]-ya[i][1])+")";
                            }
                            if(ya[i][2]<dinilai[i][2]){
                                itemtidak=itemtidak+", Masker ("+(dinilai[i][2]-ya[i][2])+")";
                            }
                            if(ya[i][3]<dinilai[i][3]){
                                itemtidak=itemtidak+", Kacamata ("+(dinilai[i][3]-ya[i][3])+")";
                            }
                            if(ya[i][4]<dinilai[i][4]){
                                itemtidak=itemtidak+", Sarung Tangan ("+(dinilai[i][4]-ya[i][4])+")";
                            }
                            if(ya[i][5]<dinilai[i][5]){
                                itemtidak=itemtidak+", Apron ("+(dinilai[i][5]-ya[i][5])+")";
                            }
                            if(ya[i][6]<dinilai[i][6]){
                                itemtidak=itemtidak+", Sepatu ("+(dinilai[i][6]-ya[i][6])+")";
                            }
                            if(itemtidak.length()>0){
                                itemtidak=itemtidak.substring(2);
                            }
                            tabModeDepartemen.addRow(new Object[]{
                                datadepartemen.get(i).path("NamaDepartemen").asText(),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                                (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                                (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),itemtidak
                            });
                        }
                    }
                    if(tabModeDepartemen.getRowCount()>0){
                        i=tbAPD.getSelectedRow();
                        tabModeDepartemen.addRow(new Object[]{
                            "Total :",tbAPD.getValueAt(i,1),tbAPD.getValueAt(i,2),tbAPD.getValueAt(i,3),tbAPD.getValueAt(i,4),tbAPD.getValueAt(i,5),tbAPD.getValueAt(i,6),tbAPD.getValueAt(i,7),""
                        });
                    }
                }catch(Exception e){
                    System.out.println("Notifikasi : "+e);
                }finally {
                    if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                    root = null;
                    kosongkanData();
                }
            }else if(TabRincian.getSelectedIndex()==2){
                try{
                    bacaPegawai();
                    myObj = new FileReader("./cache/rekapauditppiapd"+tahun+".iyem");
                    root = mapper.readTree(myObj);
                    dataaudit = root.path("rekapauditppiapd");
                    myObj.close();
                    root = null;
                    jumlah=new int[datapegawai.size()];
                    audit=new int[datapegawai.size()];
                    ya=new int[datapegawai.size()][7];
                    dinilai=new int[datapegawai.size()][7];
                    lengkap=new int[datapegawai.size()];
                    auditdinilai=new int[datapegawai.size()];
                    sudahdihitung=new boolean[datapegawai.size()];
                    for(JsonNode list:dataaudit){
                        if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                            indekspegawai=-1;
                            awal=0;
                            akhir=datapegawai.size()-1;
                            while(awal<=akhir){
                                tengah=(awal+akhir)/2;
                                banding=datapegawai.get(tengah).path("NIK").asText().compareTo(list.path("NIK").asText());
                                if(banding<0){
                                    awal=tengah+1;
                                }else if(banding>0){
                                    akhir=tengah-1;
                                }else{
                                    if(cocokpegawai[tengah]==true){
                                        indekspegawai=tengah;
                                    }
                                    break;
                                }
                            }
                            if(indekspegawai>=0){
                                kelompok=indekspegawai;
                                if(sudahdihitung[indekspegawai]==false){
                                    jumlah[kelompok]++;
                                    sudahdihitung[indekspegawai]=true;
                                }
                                audit[kelompok]++;
                                adaya=false;
                                adatidak=false;
                                if(list.path("Topi").asText().equals("Ya")){
                                    ya[kelompok][1]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Topi").asText().equals("Tidak")){
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Masker").asText().equals("Ya")){
                                    ya[kelompok][2]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Masker").asText().equals("Tidak")){
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Kacamata").asText().equals("Ya")){
                                    ya[kelompok][3]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Kacamata").asText().equals("Tidak")){
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Sarungtangan").asText().equals("Ya")){
                                    ya[kelompok][4]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Sarungtangan").asText().equals("Tidak")){
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Apron").asText().equals("Ya")){
                                    ya[kelompok][5]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Apron").asText().equals("Tidak")){
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Sepatu").asText().equals("Ya")){
                                    ya[kelompok][6]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][6]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Sepatu").asText().equals("Tidak")){
                                    dinilai[kelompok][6]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(adaya==true||adatidak==true){
                                    auditdinilai[kelompok]++;
                                    if(adatidak==false){
                                        lengkap[kelompok]++;
                                    }
                                }
                            }
                        }
                    }
                    urutan=new Integer[datapegawai.size()];
                    jumlahkelompok=0;
                    for(i=0;i<datapegawai.size();i++){
                        if(jumlah[i]>0){
                            urutan[jumlahkelompok]=i;
                            jumlahkelompok++;
                        }
                    }
                    Arrays.sort(urutan,0,jumlahkelompok,(pegawai1,pegawai2)->{
                        banding=(datapegawai.get(pegawai1).path("NIK").asText()+" "+datapegawai.get(pegawai1).path("Nama").asText()).compareToIgnoreCase(datapegawai.get(pegawai2).path("NIK").asText()+" "+datapegawai.get(pegawai2).path("Nama").asText());
                        if(banding==0){
                            banding=pegawai1-pegawai2;
                        }
                        return banding;
                    });
                    for(i=0;i<jumlahkelompok;i++){
                        itemtidak="";
                        if(ya[urutan[i]][1]<dinilai[urutan[i]][1]){
                            itemtidak=itemtidak+", Topi ("+(dinilai[urutan[i]][1]-ya[urutan[i]][1])+")";
                        }
                        if(ya[urutan[i]][2]<dinilai[urutan[i]][2]){
                            itemtidak=itemtidak+", Masker ("+(dinilai[urutan[i]][2]-ya[urutan[i]][2])+")";
                        }
                        if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                            itemtidak=itemtidak+", Kacamata ("+(dinilai[urutan[i]][3]-ya[urutan[i]][3])+")";
                        }
                        if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                            itemtidak=itemtidak+", Sarung Tangan ("+(dinilai[urutan[i]][4]-ya[urutan[i]][4])+")";
                        }
                        if(ya[urutan[i]][5]<dinilai[urutan[i]][5]){
                            itemtidak=itemtidak+", Apron ("+(dinilai[urutan[i]][5]-ya[urutan[i]][5])+")";
                        }
                        if(ya[urutan[i]][6]<dinilai[urutan[i]][6]){
                            itemtidak=itemtidak+", Sepatu ("+(dinilai[urutan[i]][6]-ya[urutan[i]][6])+")";
                        }
                        if(itemtidak.length()>0){
                            itemtidak=itemtidak.substring(2);
                        }
                        tabModePetugas.addRow(new Object[]{
                            datapegawai.get(urutan[i]).path("NIK").asText()+" "+datapegawai.get(urutan[i]).path("Nama").asText(),""+jumlah[urutan[i]],""+audit[urutan[i]],
                            ""+dinilai[urutan[i]][0],""+ya[urutan[i]][0],(dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),
                            ""+lengkap[urutan[i]],(auditdinilai[urutan[i]]==0?"-":""+(Math.round(lengkap[urutan[i]]*1000.0/auditdinilai[urutan[i]])/10.0)),itemtidak
                        });
                    }
                    if(tabModePetugas.getRowCount()>0){
                        i=tbAPD.getSelectedRow();
                        tabModePetugas.addRow(new Object[]{
                            "Total :",tbAPD.getValueAt(i,1),tbAPD.getValueAt(i,2),tbAPD.getValueAt(i,3),tbAPD.getValueAt(i,4),tbAPD.getValueAt(i,5),tbAPD.getValueAt(i,6),tbAPD.getValueAt(i,7),""
                        });
                    }
                }catch(Exception e){
                    System.out.println("Notifikasi : "+e);
                }finally {
                    if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                    root = null;
                    kosongkanData();
                }
            }else if(TabRincian.getSelectedIndex()==3){
                try{
                    bacaPegawai();
                    myObj = new FileReader("./cache/rekapauditppiapd"+tahun+".iyem");
                    root = mapper.readTree(myObj);
                    dataaudit = root.path("rekapauditppiapd");
                    myObj.close();
                    root = null;
                    pegawaiaudit=new int[dataaudit.size()];
                    daftartindakan=new String[dataaudit.size()];
                    jumlahtindakan=0;
                    for(i=0;i<dataaudit.size();i++){
                        indekspegawai=-1;
                        if((dataaudit.get(i).path("Tanggal").asText().compareTo(periodeawal)>=0)&&(dataaudit.get(i).path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                            awal=0;
                            akhir=datapegawai.size()-1;
                            while(awal<=akhir){
                                tengah=(awal+akhir)/2;
                                banding=datapegawai.get(tengah).path("NIK").asText().compareTo(dataaudit.get(i).path("NIK").asText());
                                if(banding<0){
                                    awal=tengah+1;
                                }else if(banding>0){
                                    akhir=tengah-1;
                                }else{
                                    if(cocokpegawai[tengah]==true){
                                        indekspegawai=tengah;
                                    }
                                    break;
                                }
                            }
                            if(indekspegawai>=0){
                                daftartindakan[jumlahtindakan]=dataaudit.get(i).path("Tindakan").asText();
                                jumlahtindakan++;
                            }
                        }
                        pegawaiaudit[i]=indekspegawai;
                    }
                    Arrays.sort(daftartindakan,0,jumlahtindakan,String.CASE_INSENSITIVE_ORDER);
                    jumlahkelompok=0;
                    for(i=0;i<jumlahtindakan;i++){
                        if((jumlahkelompok==0)||(daftartindakan[i].equalsIgnoreCase(daftartindakan[jumlahkelompok-1])==false)){
                            daftartindakan[jumlahkelompok]=daftartindakan[i];
                            jumlahkelompok++;
                        }
                    }
                    jumlah=new int[jumlahkelompok];
                    audit=new int[jumlahkelompok];
                    ya=new int[jumlahkelompok][7];
                    dinilai=new int[jumlahkelompok][7];
                    lengkap=new int[jumlahkelompok];
                    auditdinilai=new int[jumlahkelompok];
                    sudahdihitungtindakan=new boolean[datapegawai.size()][jumlahkelompok];
                    for(i=0;i<dataaudit.size();i++){
                        if(pegawaiaudit[i]>=0){
                            kelompok=Arrays.binarySearch(daftartindakan,0,jumlahkelompok,dataaudit.get(i).path("Tindakan").asText(),String.CASE_INSENSITIVE_ORDER);
                            if(sudahdihitungtindakan[pegawaiaudit[i]][kelompok]==false){
                                jumlah[kelompok]++;
                                sudahdihitungtindakan[pegawaiaudit[i]][kelompok]=true;
                            }
                            audit[kelompok]++;
                            adaya=false;
                            adatidak=false;
                            if(dataaudit.get(i).path("Topi").asText().equals("Ya")){
                                ya[kelompok][1]++;
                                ya[kelompok][0]++;
                                dinilai[kelompok][1]++;
                                dinilai[kelompok][0]++;
                                adaya=true;
                            }else if(dataaudit.get(i).path("Topi").asText().equals("Tidak")){
                                dinilai[kelompok][1]++;
                                dinilai[kelompok][0]++;
                                adatidak=true;
                            }
                            if(dataaudit.get(i).path("Masker").asText().equals("Ya")){
                                ya[kelompok][2]++;
                                ya[kelompok][0]++;
                                dinilai[kelompok][2]++;
                                dinilai[kelompok][0]++;
                                adaya=true;
                            }else if(dataaudit.get(i).path("Masker").asText().equals("Tidak")){
                                dinilai[kelompok][2]++;
                                dinilai[kelompok][0]++;
                                adatidak=true;
                            }
                            if(dataaudit.get(i).path("Kacamata").asText().equals("Ya")){
                                ya[kelompok][3]++;
                                ya[kelompok][0]++;
                                dinilai[kelompok][3]++;
                                dinilai[kelompok][0]++;
                                adaya=true;
                            }else if(dataaudit.get(i).path("Kacamata").asText().equals("Tidak")){
                                dinilai[kelompok][3]++;
                                dinilai[kelompok][0]++;
                                adatidak=true;
                            }
                            if(dataaudit.get(i).path("Sarungtangan").asText().equals("Ya")){
                                ya[kelompok][4]++;
                                ya[kelompok][0]++;
                                dinilai[kelompok][4]++;
                                dinilai[kelompok][0]++;
                                adaya=true;
                            }else if(dataaudit.get(i).path("Sarungtangan").asText().equals("Tidak")){
                                dinilai[kelompok][4]++;
                                dinilai[kelompok][0]++;
                                adatidak=true;
                            }
                            if(dataaudit.get(i).path("Apron").asText().equals("Ya")){
                                ya[kelompok][5]++;
                                ya[kelompok][0]++;
                                dinilai[kelompok][5]++;
                                dinilai[kelompok][0]++;
                                adaya=true;
                            }else if(dataaudit.get(i).path("Apron").asText().equals("Tidak")){
                                dinilai[kelompok][5]++;
                                dinilai[kelompok][0]++;
                                adatidak=true;
                            }
                            if(dataaudit.get(i).path("Sepatu").asText().equals("Ya")){
                                ya[kelompok][6]++;
                                ya[kelompok][0]++;
                                dinilai[kelompok][6]++;
                                dinilai[kelompok][0]++;
                                adaya=true;
                            }else if(dataaudit.get(i).path("Sepatu").asText().equals("Tidak")){
                                dinilai[kelompok][6]++;
                                dinilai[kelompok][0]++;
                                adatidak=true;
                            }
                            if(adaya==true||adatidak==true){
                                auditdinilai[kelompok]++;
                                if(adatidak==false){
                                    lengkap[kelompok]++;
                                }
                            }
                        }
                    }
                    for(i=0;i<jumlahkelompok;i++){
                        itemtidak="";
                        if(ya[i][1]<dinilai[i][1]){
                            itemtidak=itemtidak+", Topi ("+(dinilai[i][1]-ya[i][1])+")";
                        }
                        if(ya[i][2]<dinilai[i][2]){
                            itemtidak=itemtidak+", Masker ("+(dinilai[i][2]-ya[i][2])+")";
                        }
                        if(ya[i][3]<dinilai[i][3]){
                            itemtidak=itemtidak+", Kacamata ("+(dinilai[i][3]-ya[i][3])+")";
                        }
                        if(ya[i][4]<dinilai[i][4]){
                            itemtidak=itemtidak+", Sarung Tangan ("+(dinilai[i][4]-ya[i][4])+")";
                        }
                        if(ya[i][5]<dinilai[i][5]){
                            itemtidak=itemtidak+", Apron ("+(dinilai[i][5]-ya[i][5])+")";
                        }
                        if(ya[i][6]<dinilai[i][6]){
                            itemtidak=itemtidak+", Sepatu ("+(dinilai[i][6]-ya[i][6])+")";
                        }
                        if(itemtidak.length()>0){
                            itemtidak=itemtidak.substring(2);
                        }
                        tabModeTindakan.addRow(new Object[]{
                            daftartindakan[i],""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],(dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),
                            ""+lengkap[i],(auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),itemtidak
                        });
                    }
                    if(tabModeTindakan.getRowCount()>0){
                        i=tbAPD.getSelectedRow();
                        tabModeTindakan.addRow(new Object[]{
                            "Total :",tbAPD.getValueAt(i,1),tbAPD.getValueAt(i,2),tbAPD.getValueAt(i,3),tbAPD.getValueAt(i,4),tbAPD.getValueAt(i,5),tbAPD.getValueAt(i,6),tbAPD.getValueAt(i,7),""
                        });
                    }
                }catch(Exception e){
                    System.out.println("Notifikasi : "+e);
                }finally {
                    if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                    root = null;
                    kosongkanData();
                }
            }
        }
    }

    private void tampilFasilitasAPD(){
        Valid.tabelKosong(tabModeFasilitasAPD);
        Valid.tabelKosong(tabModeRuangFasilitasAPD);
        tahun=ThnCari.getSelectedItem().toString();
        try{
            bacaRuang();
            myObj = new FileReader("./cache/rekapauditppifasilitasapd"+tahun+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapauditppifasilitasapd");
            myObj.close();
            root = null;
            jumlah=new int[13];
            audit=new int[13];
            na=new int[13];
            ya=new int[13][7];
            dinilai=new int[13][7];
            lengkap=new int[13];
            auditdinilai=new int[13];
            sudahdihitungperiode=new boolean[dataruang.size()][13];
            for(JsonNode list:dataaudit){
                indeksruang=-1;
                awal=0;
                akhir=dataruang.size()-1;
                while(awal<=akhir){
                    tengah=(awal+akhir)/2;
                    banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                    if(banding<0){
                        awal=tengah+1;
                    }else if(banding>0){
                        akhir=tengah-1;
                    }else{
                        if(cocokruang[tengah]==true){
                            indeksruang=tengah;
                        }
                        break;
                    }
                }
                if(indeksruang>=0){
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(list.path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(list.path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    audit[periode]++;
                    audit[0]++;
                    if(sudahdihitungperiode[indeksruang][periode]==false){
                        jumlah[periode]++;
                        sudahdihitungperiode[indeksruang][periode]=true;
                    }
                    if(sudahdihitungperiode[indeksruang][0]==false){
                        jumlah[0]++;
                        sudahdihitungperiode[indeksruang][0]=true;
                    }
                    adaya=false;
                    adatidak=false;
                    if(list.path("Audit1").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit1").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit1").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit2").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit2").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit2").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit3").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit3").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit3").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit4").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit4").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit4").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit5").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit5").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit5").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit6").asText().equals("Ya")){
                        ya[periode][6]++;
                        ya[periode][0]++;
                        ya[0][6]++;
                        ya[0][0]++;
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit6").asText().equals("Tidak")){
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit6").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(adaya==true||adatidak==true){
                        auditdinilai[periode]++;
                        auditdinilai[0]++;
                        if(adatidak==false){
                            lengkap[periode]++;
                            lengkap[0]++;
                        }
                    }
                }
            }
            if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                for(i=1;i<=12;i++){
                    if(audit[i]>0){
                        tabModeFasilitasAPD.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(tahun),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModeFasilitasAPD.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+tahun,""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModeFasilitasAPD.addRow(new Object[]{
                    "Total :",""+jumlah[0],""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),
                    ""+lengkap[0],(auditdinilai[0]==0?"-":""+(Math.round(lengkap[0]*1000.0/auditdinilai[0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
                    (dinilai[0][5]==0?"-":""+(Math.round(ya[0][5]*1000.0/dinilai[0][5])/10.0)),(dinilai[0][6]==0?"-":""+(Math.round(ya[0][6]*1000.0/dinilai[0][6])/10.0)),
                    ""+na[0]
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModeFasilitasAPD.getRowCount()>0?tabModeFasilitasAPD.getRowCount()-1:0));
    }

    private void tampilRincianFasilitasAPD(){
        Valid.tabelKosong(tabModeRuangFasilitasAPD);
        if((ceksukses==false)&&(ScrollRuangFasilitasAPD.isVisible()==true)){
            namaperiode=tbFasilitasAPD.getValueAt(tbFasilitasAPD.getSelectedRow(),0).toString();
            tahun=tbFasilitasAPD.getValueAt(0,0).toString().substring(tbFasilitasAPD.getValueAt(0,0).toString().lastIndexOf(" ")+1);
            if(namaperiode.equals("Total :")){
                periodeawal=tahun+"-01-01 00:00:00";
                periodeakhir=tahun+"-12-31 23:59:59";
            }else if(namaperiode.startsWith("Triwulan ")){
                triwulan=(namaperiode.startsWith("Triwulan IV")?4:(namaperiode.startsWith("Triwulan III")?3:(namaperiode.startsWith("Triwulan II")?2:1)));
                bulanawal=YearMonth.of(Integer.parseInt(namaperiode.substring(namaperiode.lastIndexOf(" ")+1)),(triwulan*3)-2);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.plusMonths(2).atEndOfMonth()+" 23:59:59";
            }else{
                bulanawal=YearMonth.parse(namaperiode,formatbulan);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.atEndOfMonth()+" 23:59:59";
            }
            try{
                bacaRuang();
                myObj = new FileReader("./cache/rekapauditppifasilitasapd"+tahun+".iyem");
                root = mapper.readTree(myObj);
                dataaudit = root.path("rekapauditppifasilitasapd");
                myObj.close();
                root = null;
                audit=new int[dataruang.size()];
                ya=new int[dataruang.size()][7];
                dinilai=new int[dataruang.size()][7];
                lengkap=new int[dataruang.size()];
                auditdinilai=new int[dataruang.size()];
                for(JsonNode list:dataaudit){
                    if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                        indeksruang=-1;
                        awal=0;
                        akhir=dataruang.size()-1;
                        while(awal<=akhir){
                            tengah=(awal+akhir)/2;
                            banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                            if(banding<0){
                                awal=tengah+1;
                            }else if(banding>0){
                                akhir=tengah-1;
                            }else{
                                if(cocokruang[tengah]==true){
                                    indeksruang=tengah;
                                }
                                break;
                            }
                        }
                        if(indeksruang>=0){
                            audit[indeksruang]++;
                            adaya=false;
                            adatidak=false;
                            if(list.path("Audit1").asText().equals("Ya")){
                                ya[indeksruang][1]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit1").asText().equals("Tidak")){
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit2").asText().equals("Ya")){
                                ya[indeksruang][2]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit2").asText().equals("Tidak")){
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit3").asText().equals("Ya")){
                                ya[indeksruang][3]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit3").asText().equals("Tidak")){
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit4").asText().equals("Ya")){
                                ya[indeksruang][4]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit4").asText().equals("Tidak")){
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit5").asText().equals("Ya")){
                                ya[indeksruang][5]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit5").asText().equals("Tidak")){
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit6").asText().equals("Ya")){
                                ya[indeksruang][6]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit6").asText().equals("Tidak")){
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(adaya==true||adatidak==true){
                                auditdinilai[indeksruang]++;
                                if(adatidak==false){
                                    lengkap[indeksruang]++;
                                }
                            }
                        }
                    }
                }
                urutan=new Integer[dataruang.size()];
                jumlahkelompok=0;
                for(i=0;i<dataruang.size();i++){
                    if(audit[i]>0){
                        urutan[jumlahkelompok]=i;
                        jumlahkelompok++;
                    }
                }
                Arrays.sort(urutan,0,jumlahkelompok,(ruang1,ruang2)->{
                    banding=dataruang.get(ruang1).path("NamaRuang").asText().compareToIgnoreCase(dataruang.get(ruang2).path("NamaRuang").asText());
                    if(banding==0){
                        banding=ruang1-ruang2;
                    }
                    return banding;
                });
                for(i=0;i<jumlahkelompok;i++){
                    itemtidak="";
                    if(ya[urutan[i]][1]<dinilai[urutan[i]][1]){
                        itemtidak=itemtidak+", Kebijakan Limbah ("+(dinilai[urutan[i]][1]-ya[urutan[i]][1])+")";
                    }
                    if(ya[urutan[i]][2]<dinilai[urutan[i]][2]){
                        itemtidak=itemtidak+", Masker ("+(dinilai[urutan[i]][2]-ya[urutan[i]][2])+")";
                    }
                    if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                        itemtidak=itemtidak+", Sarung Tangan ("+(dinilai[urutan[i]][3]-ya[urutan[i]][3])+")";
                    }
                    if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                        itemtidak=itemtidak+", Topi ("+(dinilai[urutan[i]][4]-ya[urutan[i]][4])+")";
                    }
                    if(ya[urutan[i]][5]<dinilai[urutan[i]][5]){
                        itemtidak=itemtidak+", Gaun ("+(dinilai[urutan[i]][5]-ya[urutan[i]][5])+")";
                    }
                    if(ya[urutan[i]][6]<dinilai[urutan[i]][6]){
                        itemtidak=itemtidak+", Sepatu Boot ("+(dinilai[urutan[i]][6]-ya[urutan[i]][6])+")";
                    }
                    if(itemtidak.length()>0){
                        itemtidak=itemtidak.substring(2);
                    }
                    tabModeRuangFasilitasAPD.addRow(new Object[]{
                        dataruang.get(urutan[i]).path("NamaRuang").asText(),""+audit[urutan[i]],""+dinilai[urutan[i]][0],""+ya[urutan[i]][0],
                        (dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),""+lengkap[urutan[i]],
                        (auditdinilai[urutan[i]]==0?"-":""+(Math.round(lengkap[urutan[i]]*1000.0/auditdinilai[urutan[i]])/10.0)),itemtidak
                    });
                }
                if(tabModeRuangFasilitasAPD.getRowCount()>0){
                    i=tbFasilitasAPD.getSelectedRow();
                    tabModeRuangFasilitasAPD.addRow(new Object[]{
                        "Total :",tbFasilitasAPD.getValueAt(i,2),tbFasilitasAPD.getValueAt(i,3),tbFasilitasAPD.getValueAt(i,4),tbFasilitasAPD.getValueAt(i,5),tbFasilitasAPD.getValueAt(i,6),tbFasilitasAPD.getValueAt(i,7),""
                    });
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally {
                if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                root = null;
                kosongkanData();
            }
        }
    }

    private void tampilBendaTajam(){
        Valid.tabelKosong(tabModeBendaTajam);
        Valid.tabelKosong(tabModeRuangBendaTajam);
        tahun=ThnCari.getSelectedItem().toString();
        try{
            bacaRuang();
            myObj = new FileReader("./cache/rekapauditppibendatajam"+tahun+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapauditppibendatajam");
            myObj.close();
            root = null;
            jumlah=new int[13];
            audit=new int[13];
            na=new int[13];
            ya=new int[13][7];
            dinilai=new int[13][7];
            lengkap=new int[13];
            auditdinilai=new int[13];
            sudahdihitungperiode=new boolean[dataruang.size()][13];
            for(JsonNode list:dataaudit){
                indeksruang=-1;
                awal=0;
                akhir=dataruang.size()-1;
                while(awal<=akhir){
                    tengah=(awal+akhir)/2;
                    banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                    if(banding<0){
                        awal=tengah+1;
                    }else if(banding>0){
                        akhir=tengah-1;
                    }else{
                        if(cocokruang[tengah]==true){
                            indeksruang=tengah;
                        }
                        break;
                    }
                }
                if(indeksruang>=0){
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(list.path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(list.path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    audit[periode]++;
                    audit[0]++;
                    if(sudahdihitungperiode[indeksruang][periode]==false){
                        jumlah[periode]++;
                        sudahdihitungperiode[indeksruang][periode]=true;
                    }
                    if(sudahdihitungperiode[indeksruang][0]==false){
                        jumlah[0]++;
                        sudahdihitungperiode[indeksruang][0]=true;
                    }
                    adaya=false;
                    adatidak=false;
                    if(list.path("SetiapInjeksiNeedleLangsungDimasukkanSafetyBox").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("SetiapInjeksiNeedleLangsungDimasukkanSafetyBox").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("SetiapInjeksiNeedleLangsungDimasukkanSafetyBox").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SetiapPemasanganIvCanulaLangsungDimasukkanSafetyBox").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("SetiapPemasanganIvCanulaLangsungDimasukkanSafetyBox").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("SetiapPemasanganIvCanulaLangsungDimasukkanSafetyBox").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SetiapBendaTajamJarumDimasukkanSafetyBox").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("SetiapBendaTajamJarumDimasukkanSafetyBox").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("SetiapBendaTajamJarumDimasukkanSafetyBox").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SafetyBoxTigaperempatDiganti").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("SafetyBoxTigaperempatDiganti").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("SafetyBoxTigaperempatDiganti").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SafetyBoxKeadaanBersih").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("SafetyBoxKeadaanBersih").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("SafetyBoxKeadaanBersih").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SafteyBoxTertutupSetelahDigunakan").asText().equals("Ya")){
                        ya[periode][6]++;
                        ya[periode][0]++;
                        ya[0][6]++;
                        ya[0][0]++;
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("SafteyBoxTertutupSetelahDigunakan").asText().equals("Tidak")){
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("SafteyBoxTertutupSetelahDigunakan").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(adaya==true||adatidak==true){
                        auditdinilai[periode]++;
                        auditdinilai[0]++;
                        if(adatidak==false){
                            lengkap[periode]++;
                            lengkap[0]++;
                        }
                    }
                }
            }
            if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                for(i=1;i<=12;i++){
                    if(audit[i]>0){
                        tabModeBendaTajam.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(tahun),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModeBendaTajam.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+tahun,""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModeBendaTajam.addRow(new Object[]{
                    "Total :",""+jumlah[0],""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),
                    ""+lengkap[0],(auditdinilai[0]==0?"-":""+(Math.round(lengkap[0]*1000.0/auditdinilai[0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
                    (dinilai[0][5]==0?"-":""+(Math.round(ya[0][5]*1000.0/dinilai[0][5])/10.0)),(dinilai[0][6]==0?"-":""+(Math.round(ya[0][6]*1000.0/dinilai[0][6])/10.0)),
                    ""+na[0]
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModeBendaTajam.getRowCount()>0?tabModeBendaTajam.getRowCount()-1:0));
    }

    private void tampilRincianBendaTajam(){
        Valid.tabelKosong(tabModeRuangBendaTajam);
        if((ceksukses==false)&&(ScrollRuangBendaTajam.isVisible()==true)){
            namaperiode=tbBendaTajam.getValueAt(tbBendaTajam.getSelectedRow(),0).toString();
            tahun=tbBendaTajam.getValueAt(0,0).toString().substring(tbBendaTajam.getValueAt(0,0).toString().lastIndexOf(" ")+1);
            if(namaperiode.equals("Total :")){
                periodeawal=tahun+"-01-01 00:00:00";
                periodeakhir=tahun+"-12-31 23:59:59";
            }else if(namaperiode.startsWith("Triwulan ")){
                triwulan=(namaperiode.startsWith("Triwulan IV")?4:(namaperiode.startsWith("Triwulan III")?3:(namaperiode.startsWith("Triwulan II")?2:1)));
                bulanawal=YearMonth.of(Integer.parseInt(namaperiode.substring(namaperiode.lastIndexOf(" ")+1)),(triwulan*3)-2);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.plusMonths(2).atEndOfMonth()+" 23:59:59";
            }else{
                bulanawal=YearMonth.parse(namaperiode,formatbulan);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.atEndOfMonth()+" 23:59:59";
            }
            try{
                bacaRuang();
                myObj = new FileReader("./cache/rekapauditppibendatajam"+tahun+".iyem");
                root = mapper.readTree(myObj);
                dataaudit = root.path("rekapauditppibendatajam");
                myObj.close();
                root = null;
                audit=new int[dataruang.size()];
                ya=new int[dataruang.size()][7];
                dinilai=new int[dataruang.size()][7];
                lengkap=new int[dataruang.size()];
                auditdinilai=new int[dataruang.size()];
                for(JsonNode list:dataaudit){
                    if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                        indeksruang=-1;
                        awal=0;
                        akhir=dataruang.size()-1;
                        while(awal<=akhir){
                            tengah=(awal+akhir)/2;
                            banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                            if(banding<0){
                                awal=tengah+1;
                            }else if(banding>0){
                                akhir=tengah-1;
                            }else{
                                if(cocokruang[tengah]==true){
                                    indeksruang=tengah;
                                }
                                break;
                            }
                        }
                        if(indeksruang>=0){
                            audit[indeksruang]++;
                            adaya=false;
                            adatidak=false;
                            if(list.path("SetiapInjeksiNeedleLangsungDimasukkanSafetyBox").asText().equals("Ya")){
                                ya[indeksruang][1]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("SetiapInjeksiNeedleLangsungDimasukkanSafetyBox").asText().equals("Tidak")){
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("SetiapPemasanganIvCanulaLangsungDimasukkanSafetyBox").asText().equals("Ya")){
                                ya[indeksruang][2]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("SetiapPemasanganIvCanulaLangsungDimasukkanSafetyBox").asText().equals("Tidak")){
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("SetiapBendaTajamJarumDimasukkanSafetyBox").asText().equals("Ya")){
                                ya[indeksruang][3]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("SetiapBendaTajamJarumDimasukkanSafetyBox").asText().equals("Tidak")){
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("SafetyBoxTigaperempatDiganti").asText().equals("Ya")){
                                ya[indeksruang][4]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("SafetyBoxTigaperempatDiganti").asText().equals("Tidak")){
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("SafetyBoxKeadaanBersih").asText().equals("Ya")){
                                ya[indeksruang][5]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("SafetyBoxKeadaanBersih").asText().equals("Tidak")){
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("SafteyBoxTertutupSetelahDigunakan").asText().equals("Ya")){
                                ya[indeksruang][6]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("SafteyBoxTertutupSetelahDigunakan").asText().equals("Tidak")){
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(adaya==true||adatidak==true){
                                auditdinilai[indeksruang]++;
                                if(adatidak==false){
                                    lengkap[indeksruang]++;
                                }
                            }
                        }
                    }
                }
                urutan=new Integer[dataruang.size()];
                jumlahkelompok=0;
                for(i=0;i<dataruang.size();i++){
                    if(audit[i]>0){
                        urutan[jumlahkelompok]=i;
                        jumlahkelompok++;
                    }
                }
                Arrays.sort(urutan,0,jumlahkelompok,(ruang1,ruang2)->{
                    banding=dataruang.get(ruang1).path("NamaRuang").asText().compareToIgnoreCase(dataruang.get(ruang2).path("NamaRuang").asText());
                    if(banding==0){
                        banding=ruang1-ruang2;
                    }
                    return banding;
                });
                for(i=0;i<jumlahkelompok;i++){
                    itemtidak="";
                    if(ya[urutan[i]][1]<dinilai[urutan[i]][1]){
                        itemtidak=itemtidak+", Needle Injeksi ("+(dinilai[urutan[i]][1]-ya[urutan[i]][1])+")";
                    }
                    if(ya[urutan[i]][2]<dinilai[urutan[i]][2]){
                        itemtidak=itemtidak+", Canula IV ("+(dinilai[urutan[i]][2]-ya[urutan[i]][2])+")";
                    }
                    if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                        itemtidak=itemtidak+", Benda Tajam/Jarum ("+(dinilai[urutan[i]][3]-ya[urutan[i]][3])+")";
                    }
                    if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                        itemtidak=itemtidak+", Ganti 3/4 Penuh ("+(dinilai[urutan[i]][4]-ya[urutan[i]][4])+")";
                    }
                    if(ya[urutan[i]][5]<dinilai[urutan[i]][5]){
                        itemtidak=itemtidak+", Safety Box Bersih ("+(dinilai[urutan[i]][5]-ya[urutan[i]][5])+")";
                    }
                    if(ya[urutan[i]][6]<dinilai[urutan[i]][6]){
                        itemtidak=itemtidak+", Safety Box Tertutup ("+(dinilai[urutan[i]][6]-ya[urutan[i]][6])+")";
                    }
                    if(itemtidak.length()>0){
                        itemtidak=itemtidak.substring(2);
                    }
                    tabModeRuangBendaTajam.addRow(new Object[]{
                        dataruang.get(urutan[i]).path("NamaRuang").asText(),""+audit[urutan[i]],""+dinilai[urutan[i]][0],""+ya[urutan[i]][0],
                        (dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),""+lengkap[urutan[i]],
                        (auditdinilai[urutan[i]]==0?"-":""+(Math.round(lengkap[urutan[i]]*1000.0/auditdinilai[urutan[i]])/10.0)),itemtidak
                    });
                }
                if(tabModeRuangBendaTajam.getRowCount()>0){
                    i=tbBendaTajam.getSelectedRow();
                    tabModeRuangBendaTajam.addRow(new Object[]{
                        "Total :",tbBendaTajam.getValueAt(i,2),tbBendaTajam.getValueAt(i,3),tbBendaTajam.getValueAt(i,4),tbBendaTajam.getValueAt(i,5),tbBendaTajam.getValueAt(i,6),tbBendaTajam.getValueAt(i,7),""
                    });
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally {
                if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                root = null;
                kosongkanData();
            }
        }
    }

    private void tampilLimbah(){
        Valid.tabelKosong(tabModeLimbah);
        Valid.tabelKosong(tabModeRuangLimbah);
        tahun=ThnCari.getSelectedItem().toString();
        try{
            bacaRuang();
            myObj = new FileReader("./cache/rekapauditppilimbah"+tahun+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapauditppilimbah");
            myObj.close();
            root = null;
            jumlah=new int[13];
            audit=new int[13];
            na=new int[13];
            ya=new int[13][9];
            dinilai=new int[13][9];
            lengkap=new int[13];
            auditdinilai=new int[13];
            sudahdihitungperiode=new boolean[dataruang.size()][13];
            for(JsonNode list:dataaudit){
                indeksruang=-1;
                awal=0;
                akhir=dataruang.size()-1;
                while(awal<=akhir){
                    tengah=(awal+akhir)/2;
                    banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                    if(banding<0){
                        awal=tengah+1;
                    }else if(banding>0){
                        akhir=tengah-1;
                    }else{
                        if(cocokruang[tengah]==true){
                            indeksruang=tengah;
                        }
                        break;
                    }
                }
                if(indeksruang>=0){
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(list.path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(list.path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    audit[periode]++;
                    audit[0]++;
                    if(sudahdihitungperiode[indeksruang][periode]==false){
                        jumlah[periode]++;
                        sudahdihitungperiode[indeksruang][periode]=true;
                    }
                    if(sudahdihitungperiode[indeksruang][0]==false){
                        jumlah[0]++;
                        sudahdihitungperiode[indeksruang][0]=true;
                    }
                    adaya=false;
                    adatidak=false;
                    if(list.path("PemisahanLimbahOlehPenghasilLimbah").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("PemisahanLimbahOlehPenghasilLimbah").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("PemisahanLimbahOlehPenghasilLimbah").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("LimbahInfeksiusDimasukkanKantongKuning").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("LimbahInfeksiusDimasukkanKantongKuning").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("LimbahInfeksiusDimasukkanKantongKuning").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("LimbahNoninfeksiusDimasukkanKantongHitam").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("LimbahNoninfeksiusDimasukkanKantongHitam").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("LimbahNoninfeksiusDimasukkanKantongHitam").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("LimbahTigaperempatDiikat").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("LimbahTigaperempatDiikat").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("LimbahTigaperempatDiikat").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("LimbahSegeraDibawaKepembuanganSementara").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("LimbahSegeraDibawaKepembuanganSementara").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("LimbahSegeraDibawaKepembuanganSementara").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("KotakSampahDalamKondisiBersih").asText().equals("Ya")){
                        ya[periode][6]++;
                        ya[periode][0]++;
                        ya[0][6]++;
                        ya[0][0]++;
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("KotakSampahDalamKondisiBersih").asText().equals("Tidak")){
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("KotakSampahDalamKondisiBersih").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("PembersihanTempatSampahDenganDesinfekten").asText().equals("Ya")){
                        ya[periode][7]++;
                        ya[periode][0]++;
                        ya[0][7]++;
                        ya[0][0]++;
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("PembersihanTempatSampahDenganDesinfekten").asText().equals("Tidak")){
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("PembersihanTempatSampahDenganDesinfekten").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("PembersihanPenampunganSementaraDenganDesinfekten").asText().equals("Ya")){
                        ya[periode][8]++;
                        ya[periode][0]++;
                        ya[0][8]++;
                        ya[0][0]++;
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("PembersihanPenampunganSementaraDenganDesinfekten").asText().equals("Tidak")){
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("PembersihanPenampunganSementaraDenganDesinfekten").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(adaya==true||adatidak==true){
                        auditdinilai[periode]++;
                        auditdinilai[0]++;
                        if(adatidak==false){
                            lengkap[periode]++;
                            lengkap[0]++;
                        }
                    }
                }
            }
            if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                for(i=1;i<=12;i++){
                    if(audit[i]>0){
                        tabModeLimbah.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(tahun),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            (dinilai[i][7]==0?"-":""+(Math.round(ya[i][7]*1000.0/dinilai[i][7])/10.0)),(dinilai[i][8]==0?"-":""+(Math.round(ya[i][8]*1000.0/dinilai[i][8])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModeLimbah.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+tahun,""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            (dinilai[i][7]==0?"-":""+(Math.round(ya[i][7]*1000.0/dinilai[i][7])/10.0)),(dinilai[i][8]==0?"-":""+(Math.round(ya[i][8]*1000.0/dinilai[i][8])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModeLimbah.addRow(new Object[]{
                    "Total :",""+jumlah[0],""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),
                    ""+lengkap[0],(auditdinilai[0]==0?"-":""+(Math.round(lengkap[0]*1000.0/auditdinilai[0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
                    (dinilai[0][5]==0?"-":""+(Math.round(ya[0][5]*1000.0/dinilai[0][5])/10.0)),(dinilai[0][6]==0?"-":""+(Math.round(ya[0][6]*1000.0/dinilai[0][6])/10.0)),
                    (dinilai[0][7]==0?"-":""+(Math.round(ya[0][7]*1000.0/dinilai[0][7])/10.0)),(dinilai[0][8]==0?"-":""+(Math.round(ya[0][8]*1000.0/dinilai[0][8])/10.0)),
                    ""+na[0]
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModeLimbah.getRowCount()>0?tabModeLimbah.getRowCount()-1:0));
    }

    private void tampilRincianLimbah(){
        Valid.tabelKosong(tabModeRuangLimbah);
        if((ceksukses==false)&&(ScrollRuangLimbah.isVisible()==true)){
            namaperiode=tbLimbah.getValueAt(tbLimbah.getSelectedRow(),0).toString();
            tahun=tbLimbah.getValueAt(0,0).toString().substring(tbLimbah.getValueAt(0,0).toString().lastIndexOf(" ")+1);
            if(namaperiode.equals("Total :")){
                periodeawal=tahun+"-01-01 00:00:00";
                periodeakhir=tahun+"-12-31 23:59:59";
            }else if(namaperiode.startsWith("Triwulan ")){
                triwulan=(namaperiode.startsWith("Triwulan IV")?4:(namaperiode.startsWith("Triwulan III")?3:(namaperiode.startsWith("Triwulan II")?2:1)));
                bulanawal=YearMonth.of(Integer.parseInt(namaperiode.substring(namaperiode.lastIndexOf(" ")+1)),(triwulan*3)-2);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.plusMonths(2).atEndOfMonth()+" 23:59:59";
            }else{
                bulanawal=YearMonth.parse(namaperiode,formatbulan);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.atEndOfMonth()+" 23:59:59";
            }
            try{
                bacaRuang();
                myObj = new FileReader("./cache/rekapauditppilimbah"+tahun+".iyem");
                root = mapper.readTree(myObj);
                dataaudit = root.path("rekapauditppilimbah");
                myObj.close();
                root = null;
                audit=new int[dataruang.size()];
                ya=new int[dataruang.size()][9];
                dinilai=new int[dataruang.size()][9];
                lengkap=new int[dataruang.size()];
                auditdinilai=new int[dataruang.size()];
                for(JsonNode list:dataaudit){
                    if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                        indeksruang=-1;
                        awal=0;
                        akhir=dataruang.size()-1;
                        while(awal<=akhir){
                            tengah=(awal+akhir)/2;
                            banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                            if(banding<0){
                                awal=tengah+1;
                            }else if(banding>0){
                                akhir=tengah-1;
                            }else{
                                if(cocokruang[tengah]==true){
                                    indeksruang=tengah;
                                }
                                break;
                            }
                        }
                        if(indeksruang>=0){
                            audit[indeksruang]++;
                            adaya=false;
                            adatidak=false;
                            if(list.path("PemisahanLimbahOlehPenghasilLimbah").asText().equals("Ya")){
                                ya[indeksruang][1]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("PemisahanLimbahOlehPenghasilLimbah").asText().equals("Tidak")){
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("LimbahInfeksiusDimasukkanKantongKuning").asText().equals("Ya")){
                                ya[indeksruang][2]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("LimbahInfeksiusDimasukkanKantongKuning").asText().equals("Tidak")){
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("LimbahNoninfeksiusDimasukkanKantongHitam").asText().equals("Ya")){
                                ya[indeksruang][3]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("LimbahNoninfeksiusDimasukkanKantongHitam").asText().equals("Tidak")){
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("LimbahTigaperempatDiikat").asText().equals("Ya")){
                                ya[indeksruang][4]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("LimbahTigaperempatDiikat").asText().equals("Tidak")){
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("LimbahSegeraDibawaKepembuanganSementara").asText().equals("Ya")){
                                ya[indeksruang][5]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("LimbahSegeraDibawaKepembuanganSementara").asText().equals("Tidak")){
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("KotakSampahDalamKondisiBersih").asText().equals("Ya")){
                                ya[indeksruang][6]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("KotakSampahDalamKondisiBersih").asText().equals("Tidak")){
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("PembersihanTempatSampahDenganDesinfekten").asText().equals("Ya")){
                                ya[indeksruang][7]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("PembersihanTempatSampahDenganDesinfekten").asText().equals("Tidak")){
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("PembersihanPenampunganSementaraDenganDesinfekten").asText().equals("Ya")){
                                ya[indeksruang][8]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][8]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("PembersihanPenampunganSementaraDenganDesinfekten").asText().equals("Tidak")){
                                dinilai[indeksruang][8]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(adaya==true||adatidak==true){
                                auditdinilai[indeksruang]++;
                                if(adatidak==false){
                                    lengkap[indeksruang]++;
                                }
                            }
                        }
                    }
                }
                urutan=new Integer[dataruang.size()];
                jumlahkelompok=0;
                for(i=0;i<dataruang.size();i++){
                    if(audit[i]>0){
                        urutan[jumlahkelompok]=i;
                        jumlahkelompok++;
                    }
                }
                Arrays.sort(urutan,0,jumlahkelompok,(ruang1,ruang2)->{
                    banding=dataruang.get(ruang1).path("NamaRuang").asText().compareToIgnoreCase(dataruang.get(ruang2).path("NamaRuang").asText());
                    if(banding==0){
                        banding=ruang1-ruang2;
                    }
                    return banding;
                });
                for(i=0;i<jumlahkelompok;i++){
                    itemtidak="";
                    if(ya[urutan[i]][1]<dinilai[urutan[i]][1]){
                        itemtidak=itemtidak+", Pemisahan Limbah ("+(dinilai[urutan[i]][1]-ya[urutan[i]][1])+")";
                    }
                    if(ya[urutan[i]][2]<dinilai[urutan[i]][2]){
                        itemtidak=itemtidak+", Kantong Kuning ("+(dinilai[urutan[i]][2]-ya[urutan[i]][2])+")";
                    }
                    if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                        itemtidak=itemtidak+", Kantong Hitam ("+(dinilai[urutan[i]][3]-ya[urutan[i]][3])+")";
                    }
                    if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                        itemtidak=itemtidak+", Diikat 3/4 Penuh ("+(dinilai[urutan[i]][4]-ya[urutan[i]][4])+")";
                    }
                    if(ya[urutan[i]][5]<dinilai[urutan[i]][5]){
                        itemtidak=itemtidak+", Dibawa Ke TPS ("+(dinilai[urutan[i]][5]-ya[urutan[i]][5])+")";
                    }
                    if(ya[urutan[i]][6]<dinilai[urutan[i]][6]){
                        itemtidak=itemtidak+", Kotak Sampah Bersih ("+(dinilai[urutan[i]][6]-ya[urutan[i]][6])+")";
                    }
                    if(ya[urutan[i]][7]<dinilai[urutan[i]][7]){
                        itemtidak=itemtidak+", Desinfeksi Tempat Sampah ("+(dinilai[urutan[i]][7]-ya[urutan[i]][7])+")";
                    }
                    if(ya[urutan[i]][8]<dinilai[urutan[i]][8]){
                        itemtidak=itemtidak+", Desinfeksi TPS ("+(dinilai[urutan[i]][8]-ya[urutan[i]][8])+")";
                    }
                    if(itemtidak.length()>0){
                        itemtidak=itemtidak.substring(2);
                    }
                    tabModeRuangLimbah.addRow(new Object[]{
                        dataruang.get(urutan[i]).path("NamaRuang").asText(),""+audit[urutan[i]],""+dinilai[urutan[i]][0],""+ya[urutan[i]][0],
                        (dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),""+lengkap[urutan[i]],
                        (auditdinilai[urutan[i]]==0?"-":""+(Math.round(lengkap[urutan[i]]*1000.0/auditdinilai[urutan[i]])/10.0)),itemtidak
                    });
                }
                if(tabModeRuangLimbah.getRowCount()>0){
                    i=tbLimbah.getSelectedRow();
                    tabModeRuangLimbah.addRow(new Object[]{
                        "Total :",tbLimbah.getValueAt(i,2),tbLimbah.getValueAt(i,3),tbLimbah.getValueAt(i,4),tbLimbah.getValueAt(i,5),tbLimbah.getValueAt(i,6),tbLimbah.getValueAt(i,7),""
                    });
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally {
                if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                root = null;
                kosongkanData();
            }
        }
    }

    private void tampilLimbahCair(){
        Valid.tabelKosong(tabModeLimbahCair);
        Valid.tabelKosong(tabModeRuangLimbahCair);
        tahun=ThnCari.getSelectedItem().toString();
        try{
            bacaRuang();
            myObj = new FileReader("./cache/rekapauditppilimbahcair"+tahun+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapauditppilimbahcair");
            myObj.close();
            root = null;
            jumlah=new int[13];
            audit=new int[13];
            na=new int[13];
            ya=new int[13][7];
            dinilai=new int[13][7];
            lengkap=new int[13];
            auditdinilai=new int[13];
            sudahdihitungperiode=new boolean[dataruang.size()][13];
            for(JsonNode list:dataaudit){
                indeksruang=-1;
                awal=0;
                akhir=dataruang.size()-1;
                while(awal<=akhir){
                    tengah=(awal+akhir)/2;
                    banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                    if(banding<0){
                        awal=tengah+1;
                    }else if(banding>0){
                        akhir=tengah-1;
                    }else{
                        if(cocokruang[tengah]==true){
                            indeksruang=tengah;
                        }
                        break;
                    }
                }
                if(indeksruang>=0){
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(list.path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(list.path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    audit[periode]++;
                    audit[0]++;
                    if(sudahdihitungperiode[indeksruang][periode]==false){
                        jumlah[periode]++;
                        sudahdihitungperiode[indeksruang][periode]=true;
                    }
                    if(sudahdihitungperiode[indeksruang][0]==false){
                        jumlah[0]++;
                        sudahdihitungperiode[indeksruang][0]=true;
                    }
                    adaya=false;
                    adatidak=false;
                    if(list.path("Audit1").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit1").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit1").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit2").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit2").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit2").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit3").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit3").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit3").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit4").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit4").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit4").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit5").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit5").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit5").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit6").asText().equals("Ya")){
                        ya[periode][6]++;
                        ya[periode][0]++;
                        ya[0][6]++;
                        ya[0][0]++;
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit6").asText().equals("Tidak")){
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit6").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(adaya==true||adatidak==true){
                        auditdinilai[periode]++;
                        auditdinilai[0]++;
                        if(adatidak==false){
                            lengkap[periode]++;
                            lengkap[0]++;
                        }
                    }
                }
            }
            if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                for(i=1;i<=12;i++){
                    if(audit[i]>0){
                        tabModeLimbahCair.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(tahun),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModeLimbahCair.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+tahun,""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModeLimbahCair.addRow(new Object[]{
                    "Total :",""+jumlah[0],""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),
                    ""+lengkap[0],(auditdinilai[0]==0?"-":""+(Math.round(lengkap[0]*1000.0/auditdinilai[0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
                    (dinilai[0][5]==0?"-":""+(Math.round(ya[0][5]*1000.0/dinilai[0][5])/10.0)),(dinilai[0][6]==0?"-":""+(Math.round(ya[0][6]*1000.0/dinilai[0][6])/10.0)),
                    ""+na[0]
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModeLimbahCair.getRowCount()>0?tabModeLimbahCair.getRowCount()-1:0));
    }

    private void tampilRincianLimbahCair(){
        Valid.tabelKosong(tabModeRuangLimbahCair);
        if((ceksukses==false)&&(ScrollRuangLimbahCair.isVisible()==true)){
            namaperiode=tbLimbahCair.getValueAt(tbLimbahCair.getSelectedRow(),0).toString();
            tahun=tbLimbahCair.getValueAt(0,0).toString().substring(tbLimbahCair.getValueAt(0,0).toString().lastIndexOf(" ")+1);
            if(namaperiode.equals("Total :")){
                periodeawal=tahun+"-01-01 00:00:00";
                periodeakhir=tahun+"-12-31 23:59:59";
            }else if(namaperiode.startsWith("Triwulan ")){
                triwulan=(namaperiode.startsWith("Triwulan IV")?4:(namaperiode.startsWith("Triwulan III")?3:(namaperiode.startsWith("Triwulan II")?2:1)));
                bulanawal=YearMonth.of(Integer.parseInt(namaperiode.substring(namaperiode.lastIndexOf(" ")+1)),(triwulan*3)-2);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.plusMonths(2).atEndOfMonth()+" 23:59:59";
            }else{
                bulanawal=YearMonth.parse(namaperiode,formatbulan);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.atEndOfMonth()+" 23:59:59";
            }
            try{
                bacaRuang();
                myObj = new FileReader("./cache/rekapauditppilimbahcair"+tahun+".iyem");
                root = mapper.readTree(myObj);
                dataaudit = root.path("rekapauditppilimbahcair");
                myObj.close();
                root = null;
                audit=new int[dataruang.size()];
                ya=new int[dataruang.size()][7];
                dinilai=new int[dataruang.size()][7];
                lengkap=new int[dataruang.size()];
                auditdinilai=new int[dataruang.size()];
                for(JsonNode list:dataaudit){
                    if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                        indeksruang=-1;
                        awal=0;
                        akhir=dataruang.size()-1;
                        while(awal<=akhir){
                            tengah=(awal+akhir)/2;
                            banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                            if(banding<0){
                                awal=tengah+1;
                            }else if(banding>0){
                                akhir=tengah-1;
                            }else{
                                if(cocokruang[tengah]==true){
                                    indeksruang=tengah;
                                }
                                break;
                            }
                        }
                        if(indeksruang>=0){
                            audit[indeksruang]++;
                            adaya=false;
                            adatidak=false;
                            if(list.path("Audit1").asText().equals("Ya")){
                                ya[indeksruang][1]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit1").asText().equals("Tidak")){
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit2").asText().equals("Ya")){
                                ya[indeksruang][2]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit2").asText().equals("Tidak")){
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit3").asText().equals("Ya")){
                                ya[indeksruang][3]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit3").asText().equals("Tidak")){
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit4").asText().equals("Ya")){
                                ya[indeksruang][4]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit4").asText().equals("Tidak")){
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit5").asText().equals("Ya")){
                                ya[indeksruang][5]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit5").asText().equals("Tidak")){
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit6").asText().equals("Ya")){
                                ya[indeksruang][6]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit6").asText().equals("Tidak")){
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(adaya==true||adatidak==true){
                                auditdinilai[indeksruang]++;
                                if(adatidak==false){
                                    lengkap[indeksruang]++;
                                }
                            }
                        }
                    }
                }
                urutan=new Integer[dataruang.size()];
                jumlahkelompok=0;
                for(i=0;i<dataruang.size();i++){
                    if(audit[i]>0){
                        urutan[jumlahkelompok]=i;
                        jumlahkelompok++;
                    }
                }
                Arrays.sort(urutan,0,jumlahkelompok,(ruang1,ruang2)->{
                    banding=dataruang.get(ruang1).path("NamaRuang").asText().compareToIgnoreCase(dataruang.get(ruang2).path("NamaRuang").asText());
                    if(banding==0){
                        banding=ruang1-ruang2;
                    }
                    return banding;
                });
                for(i=0;i<jumlahkelompok;i++){
                    itemtidak="";
                    if(ya[urutan[i]][1]<dinilai[urutan[i]][1]){
                        itemtidak=itemtidak+", HH Sebelum ("+(dinilai[urutan[i]][1]-ya[urutan[i]][1])+")";
                    }
                    if(ya[urutan[i]][2]<dinilai[urutan[i]][2]){
                        itemtidak=itemtidak+", APD ("+(dinilai[urutan[i]][2]-ya[urutan[i]][2])+")";
                    }
                    if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                        itemtidak=itemtidak+", Spoelhock/WC ("+(dinilai[urutan[i]][3]-ya[urutan[i]][3])+")";
                    }
                    if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                        itemtidak=itemtidak+", Disiram Air Mengalir ("+(dinilai[urutan[i]][4]-ya[urutan[i]][4])+")";
                    }
                    if(ya[urutan[i]][5]<dinilai[urutan[i]][5]){
                        itemtidak=itemtidak+", Lepas APD ("+(dinilai[urutan[i]][5]-ya[urutan[i]][5])+")";
                    }
                    if(ya[urutan[i]][6]<dinilai[urutan[i]][6]){
                        itemtidak=itemtidak+", HH Sesudah ("+(dinilai[urutan[i]][6]-ya[urutan[i]][6])+")";
                    }
                    if(itemtidak.length()>0){
                        itemtidak=itemtidak.substring(2);
                    }
                    tabModeRuangLimbahCair.addRow(new Object[]{
                        dataruang.get(urutan[i]).path("NamaRuang").asText(),""+audit[urutan[i]],""+dinilai[urutan[i]][0],""+ya[urutan[i]][0],
                        (dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),""+lengkap[urutan[i]],
                        (auditdinilai[urutan[i]]==0?"-":""+(Math.round(lengkap[urutan[i]]*1000.0/auditdinilai[urutan[i]])/10.0)),itemtidak
                    });
                }
                if(tabModeRuangLimbahCair.getRowCount()>0){
                    i=tbLimbahCair.getSelectedRow();
                    tabModeRuangLimbahCair.addRow(new Object[]{
                        "Total :",tbLimbahCair.getValueAt(i,2),tbLimbahCair.getValueAt(i,3),tbLimbahCair.getValueAt(i,4),tbLimbahCair.getValueAt(i,5),tbLimbahCair.getValueAt(i,6),tbLimbahCair.getValueAt(i,7),""
                    });
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally {
                if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                root = null;
                kosongkanData();
            }
        }
    }

    private void tampilDarah(){
        Valid.tabelKosong(tabModeDarah);
        Valid.tabelKosong(tabModeRuangDarah);
        tahun=ThnCari.getSelectedItem().toString();
        try{
            bacaRuang();
            myObj = new FileReader("./cache/rekapauditppidarah"+tahun+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapauditppidarah");
            myObj.close();
            root = null;
            jumlah=new int[13];
            audit=new int[13];
            na=new int[13];
            ya=new int[13][7];
            dinilai=new int[13][7];
            lengkap=new int[13];
            auditdinilai=new int[13];
            sudahdihitungperiode=new boolean[dataruang.size()][13];
            for(JsonNode list:dataaudit){
                indeksruang=-1;
                awal=0;
                akhir=dataruang.size()-1;
                while(awal<=akhir){
                    tengah=(awal+akhir)/2;
                    banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                    if(banding<0){
                        awal=tengah+1;
                    }else if(banding>0){
                        akhir=tengah-1;
                    }else{
                        if(cocokruang[tengah]==true){
                            indeksruang=tengah;
                        }
                        break;
                    }
                }
                if(indeksruang>=0){
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(list.path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(list.path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    audit[periode]++;
                    audit[0]++;
                    if(sudahdihitungperiode[indeksruang][periode]==false){
                        jumlah[periode]++;
                        sudahdihitungperiode[indeksruang][periode]=true;
                    }
                    if(sudahdihitungperiode[indeksruang][0]==false){
                        jumlah[0]++;
                        sudahdihitungperiode[indeksruang][0]=true;
                    }
                    adaya=false;
                    adatidak=false;
                    if(list.path("MenggunakanApdWaktuMembuangDarah").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("MenggunakanApdWaktuMembuangDarah").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("MenggunakanApdWaktuMembuangDarah").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("KomponenDarahTidakAdaDilantai").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("KomponenDarahTidakAdaDilantai").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("KomponenDarahTidakAdaDilantai").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("MembuangDarahPadaTempatDitentukan").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("MembuangDarahPadaTempatDitentukan").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("MembuangDarahPadaTempatDitentukan").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("PembersihanArealTumbahanDarah").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("PembersihanArealTumbahanDarah").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("PembersihanArealTumbahanDarah").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("ApdDibuangDiLimbahInfeksius").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("ApdDibuangDiLimbahInfeksius").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("ApdDibuangDiLimbahInfeksius").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("MelakukanKebersihanTanganSetelahProsedur").asText().equals("Ya")){
                        ya[periode][6]++;
                        ya[periode][0]++;
                        ya[0][6]++;
                        ya[0][0]++;
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("MelakukanKebersihanTanganSetelahProsedur").asText().equals("Tidak")){
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("MelakukanKebersihanTanganSetelahProsedur").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(adaya==true||adatidak==true){
                        auditdinilai[periode]++;
                        auditdinilai[0]++;
                        if(adatidak==false){
                            lengkap[periode]++;
                            lengkap[0]++;
                        }
                    }
                }
            }
            if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                for(i=1;i<=12;i++){
                    if(audit[i]>0){
                        tabModeDarah.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(tahun),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModeDarah.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+tahun,""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModeDarah.addRow(new Object[]{
                    "Total :",""+jumlah[0],""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),
                    ""+lengkap[0],(auditdinilai[0]==0?"-":""+(Math.round(lengkap[0]*1000.0/auditdinilai[0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
                    (dinilai[0][5]==0?"-":""+(Math.round(ya[0][5]*1000.0/dinilai[0][5])/10.0)),(dinilai[0][6]==0?"-":""+(Math.round(ya[0][6]*1000.0/dinilai[0][6])/10.0)),
                    ""+na[0]
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModeDarah.getRowCount()>0?tabModeDarah.getRowCount()-1:0));
    }

    private void tampilRincianDarah(){
        Valid.tabelKosong(tabModeRuangDarah);
        if((ceksukses==false)&&(ScrollRuangDarah.isVisible()==true)){
            namaperiode=tbDarah.getValueAt(tbDarah.getSelectedRow(),0).toString();
            tahun=tbDarah.getValueAt(0,0).toString().substring(tbDarah.getValueAt(0,0).toString().lastIndexOf(" ")+1);
            if(namaperiode.equals("Total :")){
                periodeawal=tahun+"-01-01 00:00:00";
                periodeakhir=tahun+"-12-31 23:59:59";
            }else if(namaperiode.startsWith("Triwulan ")){
                triwulan=(namaperiode.startsWith("Triwulan IV")?4:(namaperiode.startsWith("Triwulan III")?3:(namaperiode.startsWith("Triwulan II")?2:1)));
                bulanawal=YearMonth.of(Integer.parseInt(namaperiode.substring(namaperiode.lastIndexOf(" ")+1)),(triwulan*3)-2);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.plusMonths(2).atEndOfMonth()+" 23:59:59";
            }else{
                bulanawal=YearMonth.parse(namaperiode,formatbulan);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.atEndOfMonth()+" 23:59:59";
            }
            try{
                bacaRuang();
                myObj = new FileReader("./cache/rekapauditppidarah"+tahun+".iyem");
                root = mapper.readTree(myObj);
                dataaudit = root.path("rekapauditppidarah");
                myObj.close();
                root = null;
                audit=new int[dataruang.size()];
                ya=new int[dataruang.size()][7];
                dinilai=new int[dataruang.size()][7];
                lengkap=new int[dataruang.size()];
                auditdinilai=new int[dataruang.size()];
                for(JsonNode list:dataaudit){
                    if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                        indeksruang=-1;
                        awal=0;
                        akhir=dataruang.size()-1;
                        while(awal<=akhir){
                            tengah=(awal+akhir)/2;
                            banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                            if(banding<0){
                                awal=tengah+1;
                            }else if(banding>0){
                                akhir=tengah-1;
                            }else{
                                if(cocokruang[tengah]==true){
                                    indeksruang=tengah;
                                }
                                break;
                            }
                        }
                        if(indeksruang>=0){
                            audit[indeksruang]++;
                            adaya=false;
                            adatidak=false;
                            if(list.path("MenggunakanApdWaktuMembuangDarah").asText().equals("Ya")){
                                ya[indeksruang][1]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("MenggunakanApdWaktuMembuangDarah").asText().equals("Tidak")){
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("KomponenDarahTidakAdaDilantai").asText().equals("Ya")){
                                ya[indeksruang][2]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("KomponenDarahTidakAdaDilantai").asText().equals("Tidak")){
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("MembuangDarahPadaTempatDitentukan").asText().equals("Ya")){
                                ya[indeksruang][3]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("MembuangDarahPadaTempatDitentukan").asText().equals("Tidak")){
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("PembersihanArealTumbahanDarah").asText().equals("Ya")){
                                ya[indeksruang][4]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("PembersihanArealTumbahanDarah").asText().equals("Tidak")){
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("ApdDibuangDiLimbahInfeksius").asText().equals("Ya")){
                                ya[indeksruang][5]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("ApdDibuangDiLimbahInfeksius").asText().equals("Tidak")){
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("MelakukanKebersihanTanganSetelahProsedur").asText().equals("Ya")){
                                ya[indeksruang][6]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("MelakukanKebersihanTanganSetelahProsedur").asText().equals("Tidak")){
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(adaya==true||adatidak==true){
                                auditdinilai[indeksruang]++;
                                if(adatidak==false){
                                    lengkap[indeksruang]++;
                                }
                            }
                        }
                    }
                }
                urutan=new Integer[dataruang.size()];
                jumlahkelompok=0;
                for(i=0;i<dataruang.size();i++){
                    if(audit[i]>0){
                        urutan[jumlahkelompok]=i;
                        jumlahkelompok++;
                    }
                }
                Arrays.sort(urutan,0,jumlahkelompok,(ruang1,ruang2)->{
                    banding=dataruang.get(ruang1).path("NamaRuang").asText().compareToIgnoreCase(dataruang.get(ruang2).path("NamaRuang").asText());
                    if(banding==0){
                        banding=ruang1-ruang2;
                    }
                    return banding;
                });
                for(i=0;i<jumlahkelompok;i++){
                    itemtidak="";
                    if(ya[urutan[i]][1]<dinilai[urutan[i]][1]){
                        itemtidak=itemtidak+", APD ("+(dinilai[urutan[i]][1]-ya[urutan[i]][1])+")";
                    }
                    if(ya[urutan[i]][2]<dinilai[urutan[i]][2]){
                        itemtidak=itemtidak+", Tidak Ada Di Lantai ("+(dinilai[urutan[i]][2]-ya[urutan[i]][2])+")";
                    }
                    if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                        itemtidak=itemtidak+", Tempat Pembuangan ("+(dinilai[urutan[i]][3]-ya[urutan[i]][3])+")";
                    }
                    if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                        itemtidak=itemtidak+", Clorin/Spill Kit ("+(dinilai[urutan[i]][4]-ya[urutan[i]][4])+")";
                    }
                    if(ya[urutan[i]][5]<dinilai[urutan[i]][5]){
                        itemtidak=itemtidak+", APD Ke Limbah Infeksius ("+(dinilai[urutan[i]][5]-ya[urutan[i]][5])+")";
                    }
                    if(ya[urutan[i]][6]<dinilai[urutan[i]][6]){
                        itemtidak=itemtidak+", HH Sesudah ("+(dinilai[urutan[i]][6]-ya[urutan[i]][6])+")";
                    }
                    if(itemtidak.length()>0){
                        itemtidak=itemtidak.substring(2);
                    }
                    tabModeRuangDarah.addRow(new Object[]{
                        dataruang.get(urutan[i]).path("NamaRuang").asText(),""+audit[urutan[i]],""+dinilai[urutan[i]][0],""+ya[urutan[i]][0],
                        (dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),""+lengkap[urutan[i]],
                        (auditdinilai[urutan[i]]==0?"-":""+(Math.round(lengkap[urutan[i]]*1000.0/auditdinilai[urutan[i]])/10.0)),itemtidak
                    });
                }
                if(tabModeRuangDarah.getRowCount()>0){
                    i=tbDarah.getSelectedRow();
                    tabModeRuangDarah.addRow(new Object[]{
                        "Total :",tbDarah.getValueAt(i,2),tbDarah.getValueAt(i,3),tbDarah.getValueAt(i,4),tbDarah.getValueAt(i,5),tbDarah.getValueAt(i,6),tbDarah.getValueAt(i,7),""
                    });
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally {
                if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                root = null;
                kosongkanData();
            }
        }
    }

    private void tampilPenempatanPasien(){
        Valid.tabelKosong(tabModePenempatanPasien);
        Valid.tabelKosong(tabModeRuangPenempatanPasien);
        tahun=ThnCari.getSelectedItem().toString();
        try{
            bacaRuang();
            myObj = new FileReader("./cache/rekapauditppipenempatanpasien"+tahun+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapauditppipenempatanpasien");
            myObj.close();
            root = null;
            jumlah=new int[13];
            audit=new int[13];
            na=new int[13];
            ya=new int[13][10];
            dinilai=new int[13][10];
            lengkap=new int[13];
            auditdinilai=new int[13];
            sudahdihitungperiode=new boolean[dataruang.size()][13];
            for(JsonNode list:dataaudit){
                indeksruang=-1;
                awal=0;
                akhir=dataruang.size()-1;
                while(awal<=akhir){
                    tengah=(awal+akhir)/2;
                    banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                    if(banding<0){
                        awal=tengah+1;
                    }else if(banding>0){
                        akhir=tengah-1;
                    }else{
                        if(cocokruang[tengah]==true){
                            indeksruang=tengah;
                        }
                        break;
                    }
                }
                if(indeksruang>=0){
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(list.path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(list.path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    audit[periode]++;
                    audit[0]++;
                    if(sudahdihitungperiode[indeksruang][periode]==false){
                        jumlah[periode]++;
                        sudahdihitungperiode[indeksruang][periode]=true;
                    }
                    if(sudahdihitungperiode[indeksruang][0]==false){
                        jumlah[0]++;
                        sudahdihitungperiode[indeksruang][0]=true;
                    }
                    adaya=false;
                    adatidak=false;
                    if(list.path("Audit1").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit1").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit1").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit2").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit2").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit2").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit3").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit3").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit3").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit4").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit4").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit4").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit5").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit5").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit5").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit6").asText().equals("Ya")){
                        ya[periode][6]++;
                        ya[periode][0]++;
                        ya[0][6]++;
                        ya[0][0]++;
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit6").asText().equals("Tidak")){
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit6").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit7").asText().equals("Ya")){
                        ya[periode][7]++;
                        ya[periode][0]++;
                        ya[0][7]++;
                        ya[0][0]++;
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit7").asText().equals("Tidak")){
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit7").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit8").asText().equals("Ya")){
                        ya[periode][8]++;
                        ya[periode][0]++;
                        ya[0][8]++;
                        ya[0][0]++;
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit8").asText().equals("Tidak")){
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit8").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit9").asText().equals("Ya")){
                        ya[periode][9]++;
                        ya[periode][0]++;
                        ya[0][9]++;
                        ya[0][0]++;
                        dinilai[periode][9]++;
                        dinilai[periode][0]++;
                        dinilai[0][9]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit9").asText().equals("Tidak")){
                        dinilai[periode][9]++;
                        dinilai[periode][0]++;
                        dinilai[0][9]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit9").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(adaya==true||adatidak==true){
                        auditdinilai[periode]++;
                        auditdinilai[0]++;
                        if(adatidak==false){
                            lengkap[periode]++;
                            lengkap[0]++;
                        }
                    }
                }
            }
            if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                for(i=1;i<=12;i++){
                    if(audit[i]>0){
                        tabModePenempatanPasien.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(tahun),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            (dinilai[i][7]==0?"-":""+(Math.round(ya[i][7]*1000.0/dinilai[i][7])/10.0)),(dinilai[i][8]==0?"-":""+(Math.round(ya[i][8]*1000.0/dinilai[i][8])/10.0)),
                            (dinilai[i][9]==0?"-":""+(Math.round(ya[i][9]*1000.0/dinilai[i][9])/10.0)),""+na[i]
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModePenempatanPasien.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+tahun,""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            (dinilai[i][7]==0?"-":""+(Math.round(ya[i][7]*1000.0/dinilai[i][7])/10.0)),(dinilai[i][8]==0?"-":""+(Math.round(ya[i][8]*1000.0/dinilai[i][8])/10.0)),
                            (dinilai[i][9]==0?"-":""+(Math.round(ya[i][9]*1000.0/dinilai[i][9])/10.0)),""+na[i]
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModePenempatanPasien.addRow(new Object[]{
                    "Total :",""+jumlah[0],""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),
                    ""+lengkap[0],(auditdinilai[0]==0?"-":""+(Math.round(lengkap[0]*1000.0/auditdinilai[0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
                    (dinilai[0][5]==0?"-":""+(Math.round(ya[0][5]*1000.0/dinilai[0][5])/10.0)),(dinilai[0][6]==0?"-":""+(Math.round(ya[0][6]*1000.0/dinilai[0][6])/10.0)),
                    (dinilai[0][7]==0?"-":""+(Math.round(ya[0][7]*1000.0/dinilai[0][7])/10.0)),(dinilai[0][8]==0?"-":""+(Math.round(ya[0][8]*1000.0/dinilai[0][8])/10.0)),
                    (dinilai[0][9]==0?"-":""+(Math.round(ya[0][9]*1000.0/dinilai[0][9])/10.0)),""+na[0]
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModePenempatanPasien.getRowCount()>0?tabModePenempatanPasien.getRowCount()-1:0));
    }

    private void tampilRincianPenempatanPasien(){
        Valid.tabelKosong(tabModeRuangPenempatanPasien);
        if((ceksukses==false)&&(ScrollRuangPenempatanPasien.isVisible()==true)){
            namaperiode=tbPenempatanPasien.getValueAt(tbPenempatanPasien.getSelectedRow(),0).toString();
            tahun=tbPenempatanPasien.getValueAt(0,0).toString().substring(tbPenempatanPasien.getValueAt(0,0).toString().lastIndexOf(" ")+1);
            if(namaperiode.equals("Total :")){
                periodeawal=tahun+"-01-01 00:00:00";
                periodeakhir=tahun+"-12-31 23:59:59";
            }else if(namaperiode.startsWith("Triwulan ")){
                triwulan=(namaperiode.startsWith("Triwulan IV")?4:(namaperiode.startsWith("Triwulan III")?3:(namaperiode.startsWith("Triwulan II")?2:1)));
                bulanawal=YearMonth.of(Integer.parseInt(namaperiode.substring(namaperiode.lastIndexOf(" ")+1)),(triwulan*3)-2);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.plusMonths(2).atEndOfMonth()+" 23:59:59";
            }else{
                bulanawal=YearMonth.parse(namaperiode,formatbulan);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.atEndOfMonth()+" 23:59:59";
            }
            try{
                bacaRuang();
                myObj = new FileReader("./cache/rekapauditppipenempatanpasien"+tahun+".iyem");
                root = mapper.readTree(myObj);
                dataaudit = root.path("rekapauditppipenempatanpasien");
                myObj.close();
                root = null;
                audit=new int[dataruang.size()];
                ya=new int[dataruang.size()][10];
                dinilai=new int[dataruang.size()][10];
                lengkap=new int[dataruang.size()];
                auditdinilai=new int[dataruang.size()];
                for(JsonNode list:dataaudit){
                    if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                        indeksruang=-1;
                        awal=0;
                        akhir=dataruang.size()-1;
                        while(awal<=akhir){
                            tengah=(awal+akhir)/2;
                            banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                            if(banding<0){
                                awal=tengah+1;
                            }else if(banding>0){
                                akhir=tengah-1;
                            }else{
                                if(cocokruang[tengah]==true){
                                    indeksruang=tengah;
                                }
                                break;
                            }
                        }
                        if(indeksruang>=0){
                            audit[indeksruang]++;
                            adaya=false;
                            adatidak=false;
                            if(list.path("Audit1").asText().equals("Ya")){
                                ya[indeksruang][1]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit1").asText().equals("Tidak")){
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit2").asText().equals("Ya")){
                                ya[indeksruang][2]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit2").asText().equals("Tidak")){
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit3").asText().equals("Ya")){
                                ya[indeksruang][3]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit3").asText().equals("Tidak")){
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit4").asText().equals("Ya")){
                                ya[indeksruang][4]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit4").asText().equals("Tidak")){
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit5").asText().equals("Ya")){
                                ya[indeksruang][5]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit5").asText().equals("Tidak")){
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit6").asText().equals("Ya")){
                                ya[indeksruang][6]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit6").asText().equals("Tidak")){
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit7").asText().equals("Ya")){
                                ya[indeksruang][7]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit7").asText().equals("Tidak")){
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit8").asText().equals("Ya")){
                                ya[indeksruang][8]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][8]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit8").asText().equals("Tidak")){
                                dinilai[indeksruang][8]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit9").asText().equals("Ya")){
                                ya[indeksruang][9]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][9]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit9").asText().equals("Tidak")){
                                dinilai[indeksruang][9]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(adaya==true||adatidak==true){
                                auditdinilai[indeksruang]++;
                                if(adatidak==false){
                                    lengkap[indeksruang]++;
                                }
                            }
                        }
                    }
                }
                urutan=new Integer[dataruang.size()];
                jumlahkelompok=0;
                for(i=0;i<dataruang.size();i++){
                    if(audit[i]>0){
                        urutan[jumlahkelompok]=i;
                        jumlahkelompok++;
                    }
                }
                Arrays.sort(urutan,0,jumlahkelompok,(ruang1,ruang2)->{
                    banding=dataruang.get(ruang1).path("NamaRuang").asText().compareToIgnoreCase(dataruang.get(ruang2).path("NamaRuang").asText());
                    if(banding==0){
                        banding=ruang1-ruang2;
                    }
                    return banding;
                });
                for(i=0;i<jumlahkelompok;i++){
                    itemtidak="";
                    if(ya[urutan[i]][1]<dinilai[urutan[i]][1]){
                        itemtidak=itemtidak+", Kebersihan Tangan ("+(dinilai[urutan[i]][1]-ya[urutan[i]][1])+")";
                    }
                    if(ya[urutan[i]][2]<dinilai[urutan[i]][2]){
                        itemtidak=itemtidak+", APD Sesuai Transmisi ("+(dinilai[urutan[i]][2]-ya[urutan[i]][2])+")";
                    }
                    if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                        itemtidak=itemtidak+", Penempatan Sesuai Transmisi ("+(dinilai[urutan[i]][3]-ya[urutan[i]][3])+")";
                    }
                    if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                        itemtidak=itemtidak+", Isolasi Tekanan Negatif ("+(dinilai[urutan[i]][4]-ya[urutan[i]][4])+")";
                    }
                    if(ya[urutan[i]][5]<dinilai[urutan[i]][5]){
                        itemtidak=itemtidak+", Info Pintu Isolasi ("+(dinilai[urutan[i]][5]-ya[urutan[i]][5])+")";
                    }
                    if(ya[urutan[i]][6]<dinilai[urutan[i]][6]){
                        itemtidak=itemtidak+", Konsultasi Komite PPI ("+(dinilai[urutan[i]][6]-ya[urutan[i]][6])+")";
                    }
                    if(ya[urutan[i]][7]<dinilai[urutan[i]][7]){
                        itemtidak=itemtidak+", Edukasi Transmisi ("+(dinilai[urutan[i]][7]-ya[urutan[i]][7])+")";
                    }
                    if(ya[urutan[i]][8]<dinilai[urutan[i]][8]){
                        itemtidak=itemtidak+", Lepas APD ("+(dinilai[urutan[i]][8]-ya[urutan[i]][8])+")";
                    }
                    if(ya[urutan[i]][9]<dinilai[urutan[i]][9]){
                        itemtidak=itemtidak+", HH Setelah Kontak ("+(dinilai[urutan[i]][9]-ya[urutan[i]][9])+")";
                    }
                    if(itemtidak.length()>0){
                        itemtidak=itemtidak.substring(2);
                    }
                    tabModeRuangPenempatanPasien.addRow(new Object[]{
                        dataruang.get(urutan[i]).path("NamaRuang").asText(),""+audit[urutan[i]],""+dinilai[urutan[i]][0],""+ya[urutan[i]][0],
                        (dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),""+lengkap[urutan[i]],
                        (auditdinilai[urutan[i]]==0?"-":""+(Math.round(lengkap[urutan[i]]*1000.0/auditdinilai[urutan[i]])/10.0)),itemtidak
                    });
                }
                if(tabModeRuangPenempatanPasien.getRowCount()>0){
                    i=tbPenempatanPasien.getSelectedRow();
                    tabModeRuangPenempatanPasien.addRow(new Object[]{
                        "Total :",tbPenempatanPasien.getValueAt(i,2),tbPenempatanPasien.getValueAt(i,3),tbPenempatanPasien.getValueAt(i,4),tbPenempatanPasien.getValueAt(i,5),tbPenempatanPasien.getValueAt(i,6),tbPenempatanPasien.getValueAt(i,7),""
                    });
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally {
                if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                root = null;
                kosongkanData();
            }
        }
    }

    private void tampilLinenKotor(){
        Valid.tabelKosong(tabModeLinenKotor);
        Valid.tabelKosong(tabModeRuangLinenKotor);
        tahun=ThnCari.getSelectedItem().toString();
        try{
            bacaRuang();
            myObj = new FileReader("./cache/rekapauditppilinenkotor"+tahun+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapauditppilinenkotor");
            myObj.close();
            root = null;
            jumlah=new int[13];
            audit=new int[13];
            na=new int[13];
            ya=new int[13][9];
            dinilai=new int[13][9];
            lengkap=new int[13];
            auditdinilai=new int[13];
            sudahdihitungperiode=new boolean[dataruang.size()][13];
            for(JsonNode list:dataaudit){
                indeksruang=-1;
                awal=0;
                akhir=dataruang.size()-1;
                while(awal<=akhir){
                    tengah=(awal+akhir)/2;
                    banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                    if(banding<0){
                        awal=tengah+1;
                    }else if(banding>0){
                        akhir=tengah-1;
                    }else{
                        if(cocokruang[tengah]==true){
                            indeksruang=tengah;
                        }
                        break;
                    }
                }
                if(indeksruang>=0){
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(list.path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(list.path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    audit[periode]++;
                    audit[0]++;
                    if(sudahdihitungperiode[indeksruang][periode]==false){
                        jumlah[periode]++;
                        sudahdihitungperiode[indeksruang][periode]=true;
                    }
                    if(sudahdihitungperiode[indeksruang][0]==false){
                        jumlah[0]++;
                        sudahdihitungperiode[indeksruang][0]=true;
                    }
                    adaya=false;
                    adatidak=false;
                    if(list.path("Audit1").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit1").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit1").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit2").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit2").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit2").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit3").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit3").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit3").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit4").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit4").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit4").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit5").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit5").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit5").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit6").asText().equals("Ya")){
                        ya[periode][6]++;
                        ya[periode][0]++;
                        ya[0][6]++;
                        ya[0][0]++;
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit6").asText().equals("Tidak")){
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit6").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit7").asText().equals("Ya")){
                        ya[periode][7]++;
                        ya[periode][0]++;
                        ya[0][7]++;
                        ya[0][0]++;
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit7").asText().equals("Tidak")){
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit7").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit8").asText().equals("Ya")){
                        ya[periode][8]++;
                        ya[periode][0]++;
                        ya[0][8]++;
                        ya[0][0]++;
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit8").asText().equals("Tidak")){
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit8").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(adaya==true||adatidak==true){
                        auditdinilai[periode]++;
                        auditdinilai[0]++;
                        if(adatidak==false){
                            lengkap[periode]++;
                            lengkap[0]++;
                        }
                    }
                }
            }
            if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                for(i=1;i<=12;i++){
                    if(audit[i]>0){
                        tabModeLinenKotor.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(tahun),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            (dinilai[i][7]==0?"-":""+(Math.round(ya[i][7]*1000.0/dinilai[i][7])/10.0)),(dinilai[i][8]==0?"-":""+(Math.round(ya[i][8]*1000.0/dinilai[i][8])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModeLinenKotor.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+tahun,""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            (dinilai[i][7]==0?"-":""+(Math.round(ya[i][7]*1000.0/dinilai[i][7])/10.0)),(dinilai[i][8]==0?"-":""+(Math.round(ya[i][8]*1000.0/dinilai[i][8])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModeLinenKotor.addRow(new Object[]{
                    "Total :",""+jumlah[0],""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),
                    ""+lengkap[0],(auditdinilai[0]==0?"-":""+(Math.round(lengkap[0]*1000.0/auditdinilai[0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
                    (dinilai[0][5]==0?"-":""+(Math.round(ya[0][5]*1000.0/dinilai[0][5])/10.0)),(dinilai[0][6]==0?"-":""+(Math.round(ya[0][6]*1000.0/dinilai[0][6])/10.0)),
                    (dinilai[0][7]==0?"-":""+(Math.round(ya[0][7]*1000.0/dinilai[0][7])/10.0)),(dinilai[0][8]==0?"-":""+(Math.round(ya[0][8]*1000.0/dinilai[0][8])/10.0)),
                    ""+na[0]
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModeLinenKotor.getRowCount()>0?tabModeLinenKotor.getRowCount()-1:0));
    }

    private void tampilRincianLinenKotor(){
        Valid.tabelKosong(tabModeRuangLinenKotor);
        if((ceksukses==false)&&(ScrollRuangLinenKotor.isVisible()==true)){
            namaperiode=tbLinenKotor.getValueAt(tbLinenKotor.getSelectedRow(),0).toString();
            tahun=tbLinenKotor.getValueAt(0,0).toString().substring(tbLinenKotor.getValueAt(0,0).toString().lastIndexOf(" ")+1);
            if(namaperiode.equals("Total :")){
                periodeawal=tahun+"-01-01 00:00:00";
                periodeakhir=tahun+"-12-31 23:59:59";
            }else if(namaperiode.startsWith("Triwulan ")){
                triwulan=(namaperiode.startsWith("Triwulan IV")?4:(namaperiode.startsWith("Triwulan III")?3:(namaperiode.startsWith("Triwulan II")?2:1)));
                bulanawal=YearMonth.of(Integer.parseInt(namaperiode.substring(namaperiode.lastIndexOf(" ")+1)),(triwulan*3)-2);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.plusMonths(2).atEndOfMonth()+" 23:59:59";
            }else{
                bulanawal=YearMonth.parse(namaperiode,formatbulan);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.atEndOfMonth()+" 23:59:59";
            }
            try{
                bacaRuang();
                myObj = new FileReader("./cache/rekapauditppilinenkotor"+tahun+".iyem");
                root = mapper.readTree(myObj);
                dataaudit = root.path("rekapauditppilinenkotor");
                myObj.close();
                root = null;
                audit=new int[dataruang.size()];
                ya=new int[dataruang.size()][9];
                dinilai=new int[dataruang.size()][9];
                lengkap=new int[dataruang.size()];
                auditdinilai=new int[dataruang.size()];
                for(JsonNode list:dataaudit){
                    if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                        indeksruang=-1;
                        awal=0;
                        akhir=dataruang.size()-1;
                        while(awal<=akhir){
                            tengah=(awal+akhir)/2;
                            banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                            if(banding<0){
                                awal=tengah+1;
                            }else if(banding>0){
                                akhir=tengah-1;
                            }else{
                                if(cocokruang[tengah]==true){
                                    indeksruang=tengah;
                                }
                                break;
                            }
                        }
                        if(indeksruang>=0){
                            audit[indeksruang]++;
                            adaya=false;
                            adatidak=false;
                            if(list.path("Audit1").asText().equals("Ya")){
                                ya[indeksruang][1]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit1").asText().equals("Tidak")){
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit2").asText().equals("Ya")){
                                ya[indeksruang][2]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit2").asText().equals("Tidak")){
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit3").asText().equals("Ya")){
                                ya[indeksruang][3]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit3").asText().equals("Tidak")){
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit4").asText().equals("Ya")){
                                ya[indeksruang][4]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit4").asText().equals("Tidak")){
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit5").asText().equals("Ya")){
                                ya[indeksruang][5]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit5").asText().equals("Tidak")){
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit6").asText().equals("Ya")){
                                ya[indeksruang][6]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit6").asText().equals("Tidak")){
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit7").asText().equals("Ya")){
                                ya[indeksruang][7]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit7").asText().equals("Tidak")){
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit8").asText().equals("Ya")){
                                ya[indeksruang][8]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][8]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit8").asText().equals("Tidak")){
                                dinilai[indeksruang][8]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(adaya==true||adatidak==true){
                                auditdinilai[indeksruang]++;
                                if(adatidak==false){
                                    lengkap[indeksruang]++;
                                }
                            }
                        }
                    }
                }
                urutan=new Integer[dataruang.size()];
                jumlahkelompok=0;
                for(i=0;i<dataruang.size();i++){
                    if(audit[i]>0){
                        urutan[jumlahkelompok]=i;
                        jumlahkelompok++;
                    }
                }
                Arrays.sort(urutan,0,jumlahkelompok,(ruang1,ruang2)->{
                    banding=dataruang.get(ruang1).path("NamaRuang").asText().compareToIgnoreCase(dataruang.get(ruang2).path("NamaRuang").asText());
                    if(banding==0){
                        banding=ruang1-ruang2;
                    }
                    return banding;
                });
                for(i=0;i<jumlahkelompok;i++){
                    itemtidak="";
                    if(ya[urutan[i]][1]<dinilai[urutan[i]][1]){
                        itemtidak=itemtidak+", Ambil Setelah Pasien Pulang ("+(dinilai[urutan[i]][1]-ya[urutan[i]][1])+")";
                    }
                    if(ya[urutan[i]][2]<dinilai[urutan[i]][2]){
                        itemtidak=itemtidak+", Diambil Laundry Dengan Benar ("+(dinilai[urutan[i]][2]-ya[urutan[i]][2])+")";
                    }
                    if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                        itemtidak=itemtidak+", Wadah Sesuai ("+(dinilai[urutan[i]][3]-ya[urutan[i]][3])+")";
                    }
                    if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                        itemtidak=itemtidak+", Masuk Bak Dengan Benar ("+(dinilai[urutan[i]][4]-ya[urutan[i]][4])+")";
                    }
                    if(ya[urutan[i]][5]<dinilai[urutan[i]][5]){
                        itemtidak=itemtidak+", Bak Penampung Tersedia ("+(dinilai[urutan[i]][5]-ya[urutan[i]][5])+")";
                    }
                    if(ya[urutan[i]][6]<dinilai[urutan[i]][6]){
                        itemtidak=itemtidak+", Plastik Tersedia ("+(dinilai[urutan[i]][6]-ya[urutan[i]][6])+")";
                    }
                    if(ya[urutan[i]][7]<dinilai[urutan[i]][7]){
                        itemtidak=itemtidak+", Diambil Sesuai Jadwal ("+(dinilai[urutan[i]][7]-ya[urutan[i]][7])+")";
                    }
                    if(ya[urutan[i]][8]<dinilai[urutan[i]][8]){
                        itemtidak=itemtidak+", Troli Khusus ("+(dinilai[urutan[i]][8]-ya[urutan[i]][8])+")";
                    }
                    if(itemtidak.length()>0){
                        itemtidak=itemtidak.substring(2);
                    }
                    tabModeRuangLinenKotor.addRow(new Object[]{
                        dataruang.get(urutan[i]).path("NamaRuang").asText(),""+audit[urutan[i]],""+dinilai[urutan[i]][0],""+ya[urutan[i]][0],
                        (dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),""+lengkap[urutan[i]],
                        (auditdinilai[urutan[i]]==0?"-":""+(Math.round(lengkap[urutan[i]]*1000.0/auditdinilai[urutan[i]])/10.0)),itemtidak
                    });
                }
                if(tabModeRuangLinenKotor.getRowCount()>0){
                    i=tbLinenKotor.getSelectedRow();
                    tabModeRuangLinenKotor.addRow(new Object[]{
                        "Total :",tbLinenKotor.getValueAt(i,2),tbLinenKotor.getValueAt(i,3),tbLinenKotor.getValueAt(i,4),tbLinenKotor.getValueAt(i,5),tbLinenKotor.getValueAt(i,6),tbLinenKotor.getValueAt(i,7),""
                    });
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally {
                if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                root = null;
                kosongkanData();
            }
        }
    }

    private void tampilSterilisasi(){
        Valid.tabelKosong(tabModeSterilisasi);
        Valid.tabelKosong(tabModeRuangSterilisasi);
        tahun=ThnCari.getSelectedItem().toString();
        try{
            bacaRuang();
            myObj = new FileReader("./cache/rekapauditppisterilisasi"+tahun+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapauditppisterilisasi");
            myObj.close();
            root = null;
            jumlah=new int[13];
            audit=new int[13];
            na=new int[13];
            ya=new int[13][12];
            dinilai=new int[13][12];
            lengkap=new int[13];
            auditdinilai=new int[13];
            sudahdihitungperiode=new boolean[dataruang.size()][13];
            for(JsonNode list:dataaudit){
                indeksruang=-1;
                awal=0;
                akhir=dataruang.size()-1;
                while(awal<=akhir){
                    tengah=(awal+akhir)/2;
                    banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                    if(banding<0){
                        awal=tengah+1;
                    }else if(banding>0){
                        akhir=tengah-1;
                    }else{
                        if(cocokruang[tengah]==true){
                            indeksruang=tengah;
                        }
                        break;
                    }
                }
                if(indeksruang>=0){
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(list.path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(list.path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    audit[periode]++;
                    audit[0]++;
                    if(sudahdihitungperiode[indeksruang][periode]==false){
                        jumlah[periode]++;
                        sudahdihitungperiode[indeksruang][periode]=true;
                    }
                    if(sudahdihitungperiode[indeksruang][0]==false){
                        jumlah[0]++;
                        sudahdihitungperiode[indeksruang][0]=true;
                    }
                    adaya=false;
                    adatidak=false;
                    if(list.path("Audit1").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit1").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit1").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit2").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit2").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit2").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit3").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit3").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit3").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit4").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit4").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit4").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit5").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit5").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit5").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit6").asText().equals("Ya")){
                        ya[periode][6]++;
                        ya[periode][0]++;
                        ya[0][6]++;
                        ya[0][0]++;
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit6").asText().equals("Tidak")){
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit6").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit7").asText().equals("Ya")){
                        ya[periode][7]++;
                        ya[periode][0]++;
                        ya[0][7]++;
                        ya[0][0]++;
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit7").asText().equals("Tidak")){
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit7").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit8").asText().equals("Ya")){
                        ya[periode][8]++;
                        ya[periode][0]++;
                        ya[0][8]++;
                        ya[0][0]++;
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit8").asText().equals("Tidak")){
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit8").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit9").asText().equals("Ya")){
                        ya[periode][9]++;
                        ya[periode][0]++;
                        ya[0][9]++;
                        ya[0][0]++;
                        dinilai[periode][9]++;
                        dinilai[periode][0]++;
                        dinilai[0][9]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit9").asText().equals("Tidak")){
                        dinilai[periode][9]++;
                        dinilai[periode][0]++;
                        dinilai[0][9]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit9").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit10").asText().equals("Ya")){
                        ya[periode][10]++;
                        ya[periode][0]++;
                        ya[0][10]++;
                        ya[0][0]++;
                        dinilai[periode][10]++;
                        dinilai[periode][0]++;
                        dinilai[0][10]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit10").asText().equals("Tidak")){
                        dinilai[periode][10]++;
                        dinilai[periode][0]++;
                        dinilai[0][10]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit10").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Audit11").asText().equals("Ya")){
                        ya[periode][11]++;
                        ya[periode][0]++;
                        ya[0][11]++;
                        ya[0][0]++;
                        dinilai[periode][11]++;
                        dinilai[periode][0]++;
                        dinilai[0][11]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Audit11").asText().equals("Tidak")){
                        dinilai[periode][11]++;
                        dinilai[periode][0]++;
                        dinilai[0][11]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Audit11").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(adaya==true||adatidak==true){
                        auditdinilai[periode]++;
                        auditdinilai[0]++;
                        if(adatidak==false){
                            lengkap[periode]++;
                            lengkap[0]++;
                        }
                    }
                }
            }
            if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                for(i=1;i<=12;i++){
                    if(audit[i]>0){
                        tabModeSterilisasi.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(tahun),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            (dinilai[i][7]==0?"-":""+(Math.round(ya[i][7]*1000.0/dinilai[i][7])/10.0)),(dinilai[i][8]==0?"-":""+(Math.round(ya[i][8]*1000.0/dinilai[i][8])/10.0)),
                            (dinilai[i][9]==0?"-":""+(Math.round(ya[i][9]*1000.0/dinilai[i][9])/10.0)),
                            (dinilai[i][10]==0?"-":""+(Math.round(ya[i][10]*1000.0/dinilai[i][10])/10.0)),
                            (dinilai[i][11]==0?"-":""+(Math.round(ya[i][11]*1000.0/dinilai[i][11])/10.0)),""+na[i]
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModeSterilisasi.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+tahun,""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            (dinilai[i][7]==0?"-":""+(Math.round(ya[i][7]*1000.0/dinilai[i][7])/10.0)),(dinilai[i][8]==0?"-":""+(Math.round(ya[i][8]*1000.0/dinilai[i][8])/10.0)),
                            (dinilai[i][9]==0?"-":""+(Math.round(ya[i][9]*1000.0/dinilai[i][9])/10.0)),
                            (dinilai[i][10]==0?"-":""+(Math.round(ya[i][10]*1000.0/dinilai[i][10])/10.0)),
                            (dinilai[i][11]==0?"-":""+(Math.round(ya[i][11]*1000.0/dinilai[i][11])/10.0)),""+na[i]
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModeSterilisasi.addRow(new Object[]{
                    "Total :",""+jumlah[0],""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),
                    ""+lengkap[0],(auditdinilai[0]==0?"-":""+(Math.round(lengkap[0]*1000.0/auditdinilai[0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
                    (dinilai[0][5]==0?"-":""+(Math.round(ya[0][5]*1000.0/dinilai[0][5])/10.0)),(dinilai[0][6]==0?"-":""+(Math.round(ya[0][6]*1000.0/dinilai[0][6])/10.0)),
                    (dinilai[0][7]==0?"-":""+(Math.round(ya[0][7]*1000.0/dinilai[0][7])/10.0)),(dinilai[0][8]==0?"-":""+(Math.round(ya[0][8]*1000.0/dinilai[0][8])/10.0)),
                    (dinilai[0][9]==0?"-":""+(Math.round(ya[0][9]*1000.0/dinilai[0][9])/10.0)),
                    (dinilai[0][10]==0?"-":""+(Math.round(ya[0][10]*1000.0/dinilai[0][10])/10.0)),
                    (dinilai[0][11]==0?"-":""+(Math.round(ya[0][11]*1000.0/dinilai[0][11])/10.0)),""+na[0]
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModeSterilisasi.getRowCount()>0?tabModeSterilisasi.getRowCount()-1:0));
    }

    private void tampilRincianSterilisasi(){
        Valid.tabelKosong(tabModeRuangSterilisasi);
        if((ceksukses==false)&&(ScrollRuangSterilisasi.isVisible()==true)){
            namaperiode=tbSterilisasi.getValueAt(tbSterilisasi.getSelectedRow(),0).toString();
            tahun=tbSterilisasi.getValueAt(0,0).toString().substring(tbSterilisasi.getValueAt(0,0).toString().lastIndexOf(" ")+1);
            if(namaperiode.equals("Total :")){
                periodeawal=tahun+"-01-01 00:00:00";
                periodeakhir=tahun+"-12-31 23:59:59";
            }else if(namaperiode.startsWith("Triwulan ")){
                triwulan=(namaperiode.startsWith("Triwulan IV")?4:(namaperiode.startsWith("Triwulan III")?3:(namaperiode.startsWith("Triwulan II")?2:1)));
                bulanawal=YearMonth.of(Integer.parseInt(namaperiode.substring(namaperiode.lastIndexOf(" ")+1)),(triwulan*3)-2);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.plusMonths(2).atEndOfMonth()+" 23:59:59";
            }else{
                bulanawal=YearMonth.parse(namaperiode,formatbulan);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.atEndOfMonth()+" 23:59:59";
            }
            try{
                bacaRuang();
                myObj = new FileReader("./cache/rekapauditppisterilisasi"+tahun+".iyem");
                root = mapper.readTree(myObj);
                dataaudit = root.path("rekapauditppisterilisasi");
                myObj.close();
                root = null;
                audit=new int[dataruang.size()];
                ya=new int[dataruang.size()][12];
                dinilai=new int[dataruang.size()][12];
                lengkap=new int[dataruang.size()];
                auditdinilai=new int[dataruang.size()];
                for(JsonNode list:dataaudit){
                    if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                        indeksruang=-1;
                        awal=0;
                        akhir=dataruang.size()-1;
                        while(awal<=akhir){
                            tengah=(awal+akhir)/2;
                            banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                            if(banding<0){
                                awal=tengah+1;
                            }else if(banding>0){
                                akhir=tengah-1;
                            }else{
                                if(cocokruang[tengah]==true){
                                    indeksruang=tengah;
                                }
                                break;
                            }
                        }
                        if(indeksruang>=0){
                            audit[indeksruang]++;
                            adaya=false;
                            adatidak=false;
                            if(list.path("Audit1").asText().equals("Ya")){
                                ya[indeksruang][1]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit1").asText().equals("Tidak")){
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit2").asText().equals("Ya")){
                                ya[indeksruang][2]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit2").asText().equals("Tidak")){
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit3").asText().equals("Ya")){
                                ya[indeksruang][3]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit3").asText().equals("Tidak")){
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit4").asText().equals("Ya")){
                                ya[indeksruang][4]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit4").asText().equals("Tidak")){
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit5").asText().equals("Ya")){
                                ya[indeksruang][5]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit5").asText().equals("Tidak")){
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit6").asText().equals("Ya")){
                                ya[indeksruang][6]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit6").asText().equals("Tidak")){
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit7").asText().equals("Ya")){
                                ya[indeksruang][7]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit7").asText().equals("Tidak")){
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit8").asText().equals("Ya")){
                                ya[indeksruang][8]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][8]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit8").asText().equals("Tidak")){
                                dinilai[indeksruang][8]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit9").asText().equals("Ya")){
                                ya[indeksruang][9]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][9]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit9").asText().equals("Tidak")){
                                dinilai[indeksruang][9]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit10").asText().equals("Ya")){
                                ya[indeksruang][10]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][10]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit10").asText().equals("Tidak")){
                                dinilai[indeksruang][10]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Audit11").asText().equals("Ya")){
                                ya[indeksruang][11]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][11]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Audit11").asText().equals("Tidak")){
                                dinilai[indeksruang][11]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(adaya==true||adatidak==true){
                                auditdinilai[indeksruang]++;
                                if(adatidak==false){
                                    lengkap[indeksruang]++;
                                }
                            }
                        }
                    }
                }
                urutan=new Integer[dataruang.size()];
                jumlahkelompok=0;
                for(i=0;i<dataruang.size();i++){
                    if(audit[i]>0){
                        urutan[jumlahkelompok]=i;
                        jumlahkelompok++;
                    }
                }
                Arrays.sort(urutan,0,jumlahkelompok,(ruang1,ruang2)->{
                    banding=dataruang.get(ruang1).path("NamaRuang").asText().compareToIgnoreCase(dataruang.get(ruang2).path("NamaRuang").asText());
                    if(banding==0){
                        banding=ruang1-ruang2;
                    }
                    return banding;
                });
                for(i=0;i<jumlahkelompok;i++){
                    itemtidak="";
                    if(ya[urutan[i]][1]<dinilai[urutan[i]][1]){
                        itemtidak=itemtidak+", APD Lengkap ("+(dinilai[urutan[i]][1]-ya[urutan[i]][1])+")";
                    }
                    if(ya[urutan[i]][2]<dinilai[urutan[i]][2]){
                        itemtidak=itemtidak+", Rendam Seluruh Permukaan ("+(dinilai[urutan[i]][2]-ya[urutan[i]][2])+")";
                    }
                    if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                        itemtidak=itemtidak+", Enzymatic 10-15 Menit ("+(dinilai[urutan[i]][3]-ya[urutan[i]][3])+")";
                    }
                    if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                        itemtidak=itemtidak+", Sikat Lembut ("+(dinilai[urutan[i]][4]-ya[urutan[i]][4])+")";
                    }
                    if(ya[urutan[i]][5]<dinilai[urutan[i]][5]){
                        itemtidak=itemtidak+", Bilas Air Mengalir ("+(dinilai[urutan[i]][5]-ya[urutan[i]][5])+")";
                    }
                    if(ya[urutan[i]][6]<dinilai[urutan[i]][6]){
                        itemtidak=itemtidak+", Dikeringkan ("+(dinilai[urutan[i]][6]-ya[urutan[i]][6])+")";
                    }
                    if(ya[urutan[i]][7]<dinilai[urutan[i]][7]){
                        itemtidak=itemtidak+", Lepas APD ("+(dinilai[urutan[i]][7]-ya[urutan[i]][7])+")";
                    }
                    if(ya[urutan[i]][8]<dinilai[urutan[i]][8]){
                        itemtidak=itemtidak+", Kebersihan Tangan ("+(dinilai[urutan[i]][8]-ya[urutan[i]][8])+")";
                    }
                    if(ya[urutan[i]][9]<dinilai[urutan[i]][9]){
                        itemtidak=itemtidak+", Pengepakan & Label ("+(dinilai[urutan[i]][9]-ya[urutan[i]][9])+")";
                    }
                    if(ya[urutan[i]][10]<dinilai[urutan[i]][10]){
                        itemtidak=itemtidak+", Dibawa Ke Ruang Steril ("+(dinilai[urutan[i]][10]-ya[urutan[i]][10])+")";
                    }
                    if(ya[urutan[i]][11]<dinilai[urutan[i]][11]){
                        itemtidak=itemtidak+", Simpan Lemari Tertutup ("+(dinilai[urutan[i]][11]-ya[urutan[i]][11])+")";
                    }
                    if(itemtidak.length()>0){
                        itemtidak=itemtidak.substring(2);
                    }
                    tabModeRuangSterilisasi.addRow(new Object[]{
                        dataruang.get(urutan[i]).path("NamaRuang").asText(),""+audit[urutan[i]],""+dinilai[urutan[i]][0],""+ya[urutan[i]][0],
                        (dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),""+lengkap[urutan[i]],
                        (auditdinilai[urutan[i]]==0?"-":""+(Math.round(lengkap[urutan[i]]*1000.0/auditdinilai[urutan[i]])/10.0)),itemtidak
                    });
                }
                if(tabModeRuangSterilisasi.getRowCount()>0){
                    i=tbSterilisasi.getSelectedRow();
                    tabModeRuangSterilisasi.addRow(new Object[]{
                        "Total :",tbSterilisasi.getValueAt(i,2),tbSterilisasi.getValueAt(i,3),tbSterilisasi.getValueAt(i,4),tbSterilisasi.getValueAt(i,5),tbSterilisasi.getValueAt(i,6),tbSterilisasi.getValueAt(i,7),""
                    });
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally {
                if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                root = null;
                kosongkanData();
            }
        }
    }

    private void tampilKamarJenazah(){
        Valid.tabelKosong(tabModeKamarJenazah);
        tahun=ThnCari.getSelectedItem().toString();
        try{
            myObj = new FileReader("./cache/rekapauditppikamarjenazah"+tahun+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapauditppikamarjenazah");
            myObj.close();
            root = null;
            audit=new int[13];
            na=new int[13];
            ya=new int[13][9];
            dinilai=new int[13][9];
            lengkap=new int[13];
            auditdinilai=new int[13];
            for(JsonNode list:dataaudit){
                if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                    periode=Integer.parseInt(list.path("Tanggal").asText().substring(5,7));
                }else{
                    periode=(Integer.parseInt(list.path("Tanggal").asText().substring(5,7))+2)/3;
                }
                audit[periode]++;
                audit[0]++;
                adaya=false;
                adatidak=false;
                if(list.path("Audit1").asText().equals("Ya")){
                    ya[periode][1]++;
                    ya[periode][0]++;
                    ya[0][1]++;
                    ya[0][0]++;
                    dinilai[periode][1]++;
                    dinilai[periode][0]++;
                    dinilai[0][1]++;
                    dinilai[0][0]++;
                    adaya=true;
                }else if(list.path("Audit1").asText().equals("Tidak")){
                    dinilai[periode][1]++;
                    dinilai[periode][0]++;
                    dinilai[0][1]++;
                    dinilai[0][0]++;
                    adatidak=true;
                }else if(list.path("Audit1").asText().equals("NA")){
                    na[periode]++;
                    na[0]++;
                }
                if(list.path("Audit2").asText().equals("Ya")){
                    ya[periode][2]++;
                    ya[periode][0]++;
                    ya[0][2]++;
                    ya[0][0]++;
                    dinilai[periode][2]++;
                    dinilai[periode][0]++;
                    dinilai[0][2]++;
                    dinilai[0][0]++;
                    adaya=true;
                }else if(list.path("Audit2").asText().equals("Tidak")){
                    dinilai[periode][2]++;
                    dinilai[periode][0]++;
                    dinilai[0][2]++;
                    dinilai[0][0]++;
                    adatidak=true;
                }else if(list.path("Audit2").asText().equals("NA")){
                    na[periode]++;
                    na[0]++;
                }
                if(list.path("Audit3").asText().equals("Ya")){
                    ya[periode][3]++;
                    ya[periode][0]++;
                    ya[0][3]++;
                    ya[0][0]++;
                    dinilai[periode][3]++;
                    dinilai[periode][0]++;
                    dinilai[0][3]++;
                    dinilai[0][0]++;
                    adaya=true;
                }else if(list.path("Audit3").asText().equals("Tidak")){
                    dinilai[periode][3]++;
                    dinilai[periode][0]++;
                    dinilai[0][3]++;
                    dinilai[0][0]++;
                    adatidak=true;
                }else if(list.path("Audit3").asText().equals("NA")){
                    na[periode]++;
                    na[0]++;
                }
                if(list.path("Audit4").asText().equals("Ya")){
                    ya[periode][4]++;
                    ya[periode][0]++;
                    ya[0][4]++;
                    ya[0][0]++;
                    dinilai[periode][4]++;
                    dinilai[periode][0]++;
                    dinilai[0][4]++;
                    dinilai[0][0]++;
                    adaya=true;
                }else if(list.path("Audit4").asText().equals("Tidak")){
                    dinilai[periode][4]++;
                    dinilai[periode][0]++;
                    dinilai[0][4]++;
                    dinilai[0][0]++;
                    adatidak=true;
                }else if(list.path("Audit4").asText().equals("NA")){
                    na[periode]++;
                    na[0]++;
                }
                if(list.path("Audit5").asText().equals("Ya")){
                    ya[periode][5]++;
                    ya[periode][0]++;
                    ya[0][5]++;
                    ya[0][0]++;
                    dinilai[periode][5]++;
                    dinilai[periode][0]++;
                    dinilai[0][5]++;
                    dinilai[0][0]++;
                    adaya=true;
                }else if(list.path("Audit5").asText().equals("Tidak")){
                    dinilai[periode][5]++;
                    dinilai[periode][0]++;
                    dinilai[0][5]++;
                    dinilai[0][0]++;
                    adatidak=true;
                }else if(list.path("Audit5").asText().equals("NA")){
                    na[periode]++;
                    na[0]++;
                }
                if(list.path("Audit6").asText().equals("Ya")){
                    ya[periode][6]++;
                    ya[periode][0]++;
                    ya[0][6]++;
                    ya[0][0]++;
                    dinilai[periode][6]++;
                    dinilai[periode][0]++;
                    dinilai[0][6]++;
                    dinilai[0][0]++;
                    adaya=true;
                }else if(list.path("Audit6").asText().equals("Tidak")){
                    dinilai[periode][6]++;
                    dinilai[periode][0]++;
                    dinilai[0][6]++;
                    dinilai[0][0]++;
                    adatidak=true;
                }else if(list.path("Audit6").asText().equals("NA")){
                    na[periode]++;
                    na[0]++;
                }
                if(list.path("Audit7").asText().equals("Ya")){
                    ya[periode][7]++;
                    ya[periode][0]++;
                    ya[0][7]++;
                    ya[0][0]++;
                    dinilai[periode][7]++;
                    dinilai[periode][0]++;
                    dinilai[0][7]++;
                    dinilai[0][0]++;
                    adaya=true;
                }else if(list.path("Audit7").asText().equals("Tidak")){
                    dinilai[periode][7]++;
                    dinilai[periode][0]++;
                    dinilai[0][7]++;
                    dinilai[0][0]++;
                    adatidak=true;
                }else if(list.path("Audit7").asText().equals("NA")){
                    na[periode]++;
                    na[0]++;
                }
                if(list.path("Audit8").asText().equals("Ya")){
                    ya[periode][8]++;
                    ya[periode][0]++;
                    ya[0][8]++;
                    ya[0][0]++;
                    dinilai[periode][8]++;
                    dinilai[periode][0]++;
                    dinilai[0][8]++;
                    dinilai[0][0]++;
                    adaya=true;
                }else if(list.path("Audit8").asText().equals("Tidak")){
                    dinilai[periode][8]++;
                    dinilai[periode][0]++;
                    dinilai[0][8]++;
                    dinilai[0][0]++;
                    adatidak=true;
                }else if(list.path("Audit8").asText().equals("NA")){
                    na[periode]++;
                    na[0]++;
                }
                if(adaya==true||adatidak==true){
                    auditdinilai[periode]++;
                    auditdinilai[0]++;
                    if(adatidak==false){
                        lengkap[periode]++;
                        lengkap[0]++;
                    }
                }
            }
            if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                for(i=1;i<=12;i++){
                    if(audit[i]>0){
                        tabModeKamarJenazah.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(tahun),i).format(formatbulan),""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            (dinilai[i][7]==0?"-":""+(Math.round(ya[i][7]*1000.0/dinilai[i][7])/10.0)),(dinilai[i][8]==0?"-":""+(Math.round(ya[i][8]*1000.0/dinilai[i][8])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModeKamarJenazah.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+tahun,""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            (dinilai[i][7]==0?"-":""+(Math.round(ya[i][7]*1000.0/dinilai[i][7])/10.0)),(dinilai[i][8]==0?"-":""+(Math.round(ya[i][8]*1000.0/dinilai[i][8])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModeKamarJenazah.addRow(new Object[]{
                    "Total :",""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),""+lengkap[0],
                    (auditdinilai[0]==0?"-":""+(Math.round(lengkap[0]*1000.0/auditdinilai[0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
                    (dinilai[0][5]==0?"-":""+(Math.round(ya[0][5]*1000.0/dinilai[0][5])/10.0)),(dinilai[0][6]==0?"-":""+(Math.round(ya[0][6]*1000.0/dinilai[0][6])/10.0)),
                    (dinilai[0][7]==0?"-":""+(Math.round(ya[0][7]*1000.0/dinilai[0][7])/10.0)),(dinilai[0][8]==0?"-":""+(Math.round(ya[0][8]*1000.0/dinilai[0][8])/10.0)),
                    ""+na[0]
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModeKamarJenazah.getRowCount()>0?tabModeKamarJenazah.getRowCount()-1:0));
    }

    private void isMenuAPD(){
        if(ChkAccorAPD.isSelected()==true){
            ChkAccorAPD.setVisible(false);
            PanelAccorAPD.setPreferredSize(new Dimension(590,HEIGHT));
            TabRincian.setVisible(true);
            ChkAccorAPD.setVisible(true);
        }else if(ChkAccorAPD.isSelected()==false){
            ChkAccorAPD.setVisible(false);
            PanelAccorAPD.setPreferredSize(new Dimension(15,HEIGHT));
            TabRincian.setVisible(false);
            Valid.tabelKosong(tabModeJabatan);
            Valid.tabelKosong(tabModeDepartemen);
            Valid.tabelKosong(tabModePetugas);
            Valid.tabelKosong(tabModeTindakan);
            ChkAccorAPD.setVisible(true);
        }
    }

    private void isMenuFasilitasAPD(){
        if(ChkAccorFasilitasAPD.isSelected()==true){
            ChkAccorFasilitasAPD.setVisible(false);
            PanelAccorFasilitasAPD.setPreferredSize(new Dimension(590,HEIGHT));
            ScrollRuangFasilitasAPD.setVisible(true);
            ChkAccorFasilitasAPD.setVisible(true);
        }else if(ChkAccorFasilitasAPD.isSelected()==false){
            ChkAccorFasilitasAPD.setVisible(false);
            PanelAccorFasilitasAPD.setPreferredSize(new Dimension(15,HEIGHT));
            ScrollRuangFasilitasAPD.setVisible(false);
            Valid.tabelKosong(tabModeRuangFasilitasAPD);
            ChkAccorFasilitasAPD.setVisible(true);
        }
    }

    private void isMenuBendaTajam(){
        if(ChkAccorBendaTajam.isSelected()==true){
            ChkAccorBendaTajam.setVisible(false);
            PanelAccorBendaTajam.setPreferredSize(new Dimension(590,HEIGHT));
            ScrollRuangBendaTajam.setVisible(true);
            ChkAccorBendaTajam.setVisible(true);
        }else if(ChkAccorBendaTajam.isSelected()==false){
            ChkAccorBendaTajam.setVisible(false);
            PanelAccorBendaTajam.setPreferredSize(new Dimension(15,HEIGHT));
            ScrollRuangBendaTajam.setVisible(false);
            Valid.tabelKosong(tabModeRuangBendaTajam);
            ChkAccorBendaTajam.setVisible(true);
        }
    }

    private void isMenuLimbah(){
        if(ChkAccorLimbah.isSelected()==true){
            ChkAccorLimbah.setVisible(false);
            PanelAccorLimbah.setPreferredSize(new Dimension(590,HEIGHT));
            ScrollRuangLimbah.setVisible(true);
            ChkAccorLimbah.setVisible(true);
        }else if(ChkAccorLimbah.isSelected()==false){
            ChkAccorLimbah.setVisible(false);
            PanelAccorLimbah.setPreferredSize(new Dimension(15,HEIGHT));
            ScrollRuangLimbah.setVisible(false);
            Valid.tabelKosong(tabModeRuangLimbah);
            ChkAccorLimbah.setVisible(true);
        }
    }

    private void isMenuLimbahCair(){
        if(ChkAccorLimbahCair.isSelected()==true){
            ChkAccorLimbahCair.setVisible(false);
            PanelAccorLimbahCair.setPreferredSize(new Dimension(590,HEIGHT));
            ScrollRuangLimbahCair.setVisible(true);
            ChkAccorLimbahCair.setVisible(true);
        }else if(ChkAccorLimbahCair.isSelected()==false){
            ChkAccorLimbahCair.setVisible(false);
            PanelAccorLimbahCair.setPreferredSize(new Dimension(15,HEIGHT));
            ScrollRuangLimbahCair.setVisible(false);
            Valid.tabelKosong(tabModeRuangLimbahCair);
            ChkAccorLimbahCair.setVisible(true);
        }
    }

    private void isMenuDarah(){
        if(ChkAccorDarah.isSelected()==true){
            ChkAccorDarah.setVisible(false);
            PanelAccorDarah.setPreferredSize(new Dimension(590,HEIGHT));
            ScrollRuangDarah.setVisible(true);
            ChkAccorDarah.setVisible(true);
        }else if(ChkAccorDarah.isSelected()==false){
            ChkAccorDarah.setVisible(false);
            PanelAccorDarah.setPreferredSize(new Dimension(15,HEIGHT));
            ScrollRuangDarah.setVisible(false);
            Valid.tabelKosong(tabModeRuangDarah);
            ChkAccorDarah.setVisible(true);
        }
    }

    private void isMenuPenempatanPasien(){
        if(ChkAccorPenempatanPasien.isSelected()==true){
            ChkAccorPenempatanPasien.setVisible(false);
            PanelAccorPenempatanPasien.setPreferredSize(new Dimension(590,HEIGHT));
            ScrollRuangPenempatanPasien.setVisible(true);
            ChkAccorPenempatanPasien.setVisible(true);
        }else if(ChkAccorPenempatanPasien.isSelected()==false){
            ChkAccorPenempatanPasien.setVisible(false);
            PanelAccorPenempatanPasien.setPreferredSize(new Dimension(15,HEIGHT));
            ScrollRuangPenempatanPasien.setVisible(false);
            Valid.tabelKosong(tabModeRuangPenempatanPasien);
            ChkAccorPenempatanPasien.setVisible(true);
        }
    }

    private void isMenuLinenKotor(){
        if(ChkAccorLinenKotor.isSelected()==true){
            ChkAccorLinenKotor.setVisible(false);
            PanelAccorLinenKotor.setPreferredSize(new Dimension(590,HEIGHT));
            ScrollRuangLinenKotor.setVisible(true);
            ChkAccorLinenKotor.setVisible(true);
        }else if(ChkAccorLinenKotor.isSelected()==false){
            ChkAccorLinenKotor.setVisible(false);
            PanelAccorLinenKotor.setPreferredSize(new Dimension(15,HEIGHT));
            ScrollRuangLinenKotor.setVisible(false);
            Valid.tabelKosong(tabModeRuangLinenKotor);
            ChkAccorLinenKotor.setVisible(true);
        }
    }

    private void isMenuSterilisasi(){
        if(ChkAccorSterilisasi.isSelected()==true){
            ChkAccorSterilisasi.setVisible(false);
            PanelAccorSterilisasi.setPreferredSize(new Dimension(590,HEIGHT));
            ScrollRuangSterilisasi.setVisible(true);
            ChkAccorSterilisasi.setVisible(true);
        }else if(ChkAccorSterilisasi.isSelected()==false){
            ChkAccorSterilisasi.setVisible(false);
            PanelAccorSterilisasi.setPreferredSize(new Dimension(15,HEIGHT));
            ScrollRuangSterilisasi.setVisible(false);
            Valid.tabelKosong(tabModeRuangSterilisasi);
            ChkAccorSterilisasi.setVisible(true);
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
