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
public final class DlgRekapKepatuhanBundleHAIs extends javax.swing.JDialog {
    private final DefaultTableModel tabModeIADP,tabModeJabatan,tabModeDepartemen,tabModePetugas,tabModeIDO,tabModeRuangIDO,tabModeISK,tabModeRuangISK,tabModePLABSI,tabModeRuangPLABSI,tabModeVAP,tabModeRuangVAP;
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
    private int j=0,jumlahjabatan=0,jumlahkelompok=0,indekspegawai=-1,indeksruang=-1,periode=0,kelompok=0,awal=0,akhir=0,tengah=0,banding=0;
    private int[] jumlah,audit,na,lengkap,auditdinilai,departemenpegawai,jabatanpegawai;
    private int[][] ya,dinilai;
    private boolean[] cocokpegawai,cocokruang,sudahdihitung;
    private boolean[][] sudahdihitungperiode;
    private boolean adaya=false,adatidak=false;
    private String cari="",itemtidak="";
    private String[] daftarjabatan;
    private Integer[] urutan;

    /** Creates new form DlgRekapKepatuhanBundleHAIs
     * @param parent
     * @param modal */
    public DlgRekapKepatuhanBundleHAIs(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);

        tabModeIADP=new DefaultTableModel(null,new Object[]{
                "Periode","Petugas Diaudit","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Bundle Lengkap","% Bundle Lengkap","Hand Hygiene","APD","Skin Antiseptik","Lokasi IV","Perawatan Rutin","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbIADP.setModel(tabModeIADP);
        tbIADP.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbIADP.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 14; i++) {
            TableColumn column = tbIADP.getColumnModel().getColumn(i);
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
                column.setPreferredWidth(85);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(84);
            }else if(i==9){
                column.setPreferredWidth(55);
            }else if(i==10){
                column.setPreferredWidth(102);
            }else if(i==11){
                column.setPreferredWidth(66);
            }else if(i==12){
                column.setPreferredWidth(102);
            }else if(i==13){
                column.setPreferredWidth(40);
            }
        }
        tbIADP.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeJabatan=new DefaultTableModel(null,new Object[]{
                "Jabatan","Jml.Petugas","Audit","Dinilai","Ya","%","Bundle Lengkap","% Bundle","Item Tidak Dilakukan"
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
                column.setPreferredWidth(85);
            }else if(i==7){
                column.setPreferredWidth(60);
            }else if(i==8){
                column.setPreferredWidth(300);
            }
        }
        tbRincianJabatan.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeDepartemen=new DefaultTableModel(null,new Object[]{
                "Departemen","Jml.Petugas","Audit","Dinilai","Ya","%","Bundle Lengkap","% Bundle","Item Tidak Dilakukan"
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
                column.setPreferredWidth(85);
            }else if(i==7){
                column.setPreferredWidth(60);
            }else if(i==8){
                column.setPreferredWidth(300);
            }
        }
        tbRincianDepartemen.setDefaultRenderer(Object.class, new WarnaTable());

        tabModePetugas=new DefaultTableModel(null,new Object[]{
                "Petugas","Jml.Petugas","Audit","Dinilai","Ya","%","Bundle Lengkap","% Bundle","Item Tidak Dilakukan"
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
                column.setPreferredWidth(85);
            }else if(i==7){
                column.setPreferredWidth(60);
            }else if(i==8){
                column.setPreferredWidth(300);
            }
        }
        tbRincianPetugas.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeIDO=new DefaultTableModel(null,new Object[]{
                "Periode","Ruang Diaudit","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Bundle Lengkap","% Bundle Lengkap","Pencukuran Rambut","Antibiotik","Temperatur","Gula Darah","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbIDO.setModel(tabModeIDO);
        tbIDO.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbIDO.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 13; i++) {
            TableColumn column = tbIDO.getColumnModel().getColumn(i);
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
                column.setPreferredWidth(85);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(114);
            }else if(i==9){
                column.setPreferredWidth(72);
            }else if(i==10){
                column.setPreferredWidth(72);
            }else if(i==11){
                column.setPreferredWidth(72);
            }else if(i==12){
                column.setPreferredWidth(40);
            }
        }
        tbIDO.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRuangIDO=new DefaultTableModel(null,new Object[]{
                "Ruang","Audit","Dinilai","Ya","%","Bundle Lengkap","% Bundle","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianRuangIDO.setModel(tabModeRuangIDO);
        tbRincianRuangIDO.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianRuangIDO.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbRincianRuangIDO.getColumnModel().getColumn(i);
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
                column.setPreferredWidth(85);
            }else if(i==6){
                column.setPreferredWidth(60);
            }else if(i==7){
                column.setPreferredWidth(300);
            }
        }
        tbRincianRuangIDO.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeISK=new DefaultTableModel(null,new Object[]{
                "Periode","Ruang Diaudit","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Bundle Lengkap","% Bundle Lengkap","Sesuai Indikasi","Hand Hygiene","APD Tepat","Alat Steril","Segera Dilepas","Pengisian Balon","Fiksasi Kateter","Urine Bag","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbISK.setModel(tabModeISK);
        tbISK.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbISK.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 17; i++) {
            TableColumn column = tbISK.getColumnModel().getColumn(i);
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
                column.setPreferredWidth(85);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(102);
            }else if(i==9){
                column.setPreferredWidth(84);
            }else if(i==10){
                column.setPreferredWidth(66);
            }else if(i==11){
                column.setPreferredWidth(78);
            }else if(i==12){
                column.setPreferredWidth(96);
            }else if(i==13){
                column.setPreferredWidth(102);
            }else if(i==14){
                column.setPreferredWidth(102);
            }else if(i==15){
                column.setPreferredWidth(66);
            }else if(i==16){
                column.setPreferredWidth(40);
            }
        }
        tbISK.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRuangISK=new DefaultTableModel(null,new Object[]{
                "Ruang","Audit","Dinilai","Ya","%","Bundle Lengkap","% Bundle","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianRuangISK.setModel(tabModeRuangISK);
        tbRincianRuangISK.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianRuangISK.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbRincianRuangISK.getColumnModel().getColumn(i);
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
                column.setPreferredWidth(85);
            }else if(i==6){
                column.setPreferredWidth(60);
            }else if(i==7){
                column.setPreferredWidth(300);
            }
        }
        tbRincianRuangISK.setDefaultRenderer(Object.class, new WarnaTable());

        tabModePLABSI=new DefaultTableModel(null,new Object[]{
                "Periode","Ruang Diaudit","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Bundle Lengkap","% Bundle Lengkap","HH Sebelum","APD Lengkap","Lokasi Sesuai","Alat Steril","Pembersihan Kulit","HH Sesudah","Dressing Infus","Spoit Disposable","Tgl Jam Infus","Set Infus 72 Jam","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbPLABSI.setModel(tabModePLABSI);
        tbPLABSI.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPLABSI.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 19; i++) {
            TableColumn column = tbPLABSI.getColumnModel().getColumn(i);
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
                column.setPreferredWidth(85);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(72);
            }else if(i==9){
                column.setPreferredWidth(78);
            }else if(i==10){
                column.setPreferredWidth(90);
            }else if(i==11){
                column.setPreferredWidth(78);
            }else if(i==12){
                column.setPreferredWidth(114);
            }else if(i==13){
                column.setPreferredWidth(72);
            }else if(i==14){
                column.setPreferredWidth(96);
            }else if(i==15){
                column.setPreferredWidth(108);
            }else if(i==16){
                column.setPreferredWidth(90);
            }else if(i==17){
                column.setPreferredWidth(108);
            }else if(i==18){
                column.setPreferredWidth(40);
            }
        }
        tbPLABSI.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRuangPLABSI=new DefaultTableModel(null,new Object[]{
                "Ruang","Audit","Dinilai","Ya","%","Bundle Lengkap","% Bundle","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianRuangPLABSI.setModel(tabModeRuangPLABSI);
        tbRincianRuangPLABSI.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianRuangPLABSI.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbRincianRuangPLABSI.getColumnModel().getColumn(i);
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
                column.setPreferredWidth(85);
            }else if(i==6){
                column.setPreferredWidth(60);
            }else if(i==7){
                column.setPreferredWidth(300);
            }
        }
        tbRincianRuangPLABSI.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeVAP=new DefaultTableModel(null,new Object[]{
                "Periode","Ruang Diaudit","Jml.Audit","Item Dinilai","Ya","% Kepatuhan","Bundle Lengkap","% Bundle Lengkap","Posisi Kepala","Pengkajian Harian","Hand Hygiene","Oral Hygiene","Suction","Peptic Ulcer","DVT","APD Sesuai","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbVAP.setModel(tabModeVAP);
        tbVAP.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbVAP.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 17; i++) {
            TableColumn column = tbVAP.getColumnModel().getColumn(i);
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
                column.setPreferredWidth(85);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(90);
            }else if(i==9){
                column.setPreferredWidth(114);
            }else if(i==10){
                column.setPreferredWidth(84);
            }else if(i==11){
                column.setPreferredWidth(84);
            }else if(i==12){
                column.setPreferredWidth(55);
            }else if(i==13){
                column.setPreferredWidth(84);
            }else if(i==14){
                column.setPreferredWidth(55);
            }else if(i==15){
                column.setPreferredWidth(72);
            }else if(i==16){
                column.setPreferredWidth(40);
            }
        }
        tbVAP.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRuangVAP=new DefaultTableModel(null,new Object[]{
                "Ruang","Audit","Dinilai","Ya","%","Bundle Lengkap","% Bundle","Item Tidak Dilakukan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianRuangVAP.setModel(tabModeRuangVAP);
        tbRincianRuangVAP.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianRuangVAP.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbRincianRuangVAP.getColumnModel().getColumn(i);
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
                column.setPreferredWidth(85);
            }else if(i==6){
                column.setPreferredWidth(60);
            }else if(i==7){
                column.setPreferredWidth(300);
            }
        }
        tbRincianRuangVAP.setDefaultRenderer(Object.class, new WarnaTable());

        Valid.LoadTahun(ThnCari);

        ChkAccorIADP.setSelected(false);
        ChkAccorIDO.setSelected(false);
        ChkAccorISK.setSelected(false);
        ChkAccorPLABSI.setSelected(false);
        ChkAccorVAP.setSelected(false);
        isMenuIADP();
        isMenuIDO();
        isMenuISK();
        isMenuPLABSI();
        isMenuVAP();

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
        internalFrameIADP = new widget.InternalFrame();
        ScrollIADP = new widget.ScrollPane();
        tbIADP = new widget.Table();
        PanelAccorIADP = new widget.PanelBiasa();
        ChkAccorIADP = new widget.CekBox();
        TabRincian = new widget.TabPane();
        ScrollJabatan = new widget.ScrollPane();
        tbRincianJabatan = new widget.Table();
        ScrollDepartemen = new widget.ScrollPane();
        tbRincianDepartemen = new widget.Table();
        ScrollPetugas = new widget.ScrollPane();
        tbRincianPetugas = new widget.Table();
        internalFrameIDO = new widget.InternalFrame();
        ScrollIDO = new widget.ScrollPane();
        tbIDO = new widget.Table();
        PanelAccorIDO = new widget.PanelBiasa();
        ChkAccorIDO = new widget.CekBox();
        ScrollRuangIDO = new widget.ScrollPane();
        tbRincianRuangIDO = new widget.Table();
        internalFrameISK = new widget.InternalFrame();
        ScrollISK = new widget.ScrollPane();
        tbISK = new widget.Table();
        PanelAccorISK = new widget.PanelBiasa();
        ChkAccorISK = new widget.CekBox();
        ScrollRuangISK = new widget.ScrollPane();
        tbRincianRuangISK = new widget.Table();
        internalFramePLABSI = new widget.InternalFrame();
        ScrollPLABSI = new widget.ScrollPane();
        tbPLABSI = new widget.Table();
        PanelAccorPLABSI = new widget.PanelBiasa();
        ChkAccorPLABSI = new widget.CekBox();
        ScrollRuangPLABSI = new widget.ScrollPane();
        tbRincianRuangPLABSI = new widget.Table();
        internalFrameVAP = new widget.InternalFrame();
        ScrollVAP = new widget.ScrollPane();
        tbVAP = new widget.Table();
        PanelAccorVAP = new widget.PanelBiasa();
        ChkAccorVAP = new widget.CekBox();
        ScrollRuangVAP = new widget.ScrollPane();
        tbRincianRuangVAP = new widget.Table();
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Kepatuhan Bundle HAIs ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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

        internalFrameIADP.setBorder(null);
        internalFrameIADP.setName("internalFrameIADP"); // NOI18N
        internalFrameIADP.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollIADP.setName("ScrollIADP"); // NOI18N
        ScrollIADP.setOpaque(true);
        ScrollIADP.setPreferredSize(new java.awt.Dimension(44, 44));

        tbIADP.setName("tbIADP"); // NOI18N
        tbIADP.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbIADPMouseClicked(evt);
            }
        });
        tbIADP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbIADPKeyReleased(evt);
            }
        });
        ScrollIADP.setViewportView(tbIADP);

        internalFrameIADP.add(ScrollIADP, java.awt.BorderLayout.CENTER);

        PanelAccorIADP.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorIADP.setName("PanelAccorIADP"); // NOI18N
        PanelAccorIADP.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorIADP.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorIADP.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorIADP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorIADP.setSelected(true);
        ChkAccorIADP.setFocusable(false);
        ChkAccorIADP.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorIADP.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorIADP.setName("ChkAccorIADP"); // NOI18N
        ChkAccorIADP.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorIADP.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorIADP.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorIADP.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorIADP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorIADPActionPerformed(evt);
            }
        });
        PanelAccorIADP.add(ChkAccorIADP, java.awt.BorderLayout.WEST);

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

        PanelAccorIADP.add(TabRincian, java.awt.BorderLayout.CENTER);

        internalFrameIADP.add(PanelAccorIADP, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Bundle IADP (Plebitis)", internalFrameIADP);

        internalFrameIDO.setBorder(null);
        internalFrameIDO.setName("internalFrameIDO"); // NOI18N
        internalFrameIDO.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollIDO.setName("ScrollIDO"); // NOI18N
        ScrollIDO.setOpaque(true);
        ScrollIDO.setPreferredSize(new java.awt.Dimension(44, 44));

        tbIDO.setName("tbIDO"); // NOI18N
        tbIDO.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbIDOMouseClicked(evt);
            }
        });
        tbIDO.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbIDOKeyReleased(evt);
            }
        });
        ScrollIDO.setViewportView(tbIDO);

        internalFrameIDO.add(ScrollIDO, java.awt.BorderLayout.CENTER);

        PanelAccorIDO.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorIDO.setName("PanelAccorIDO"); // NOI18N
        PanelAccorIDO.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorIDO.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorIDO.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorIDO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorIDO.setSelected(true);
        ChkAccorIDO.setFocusable(false);
        ChkAccorIDO.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorIDO.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorIDO.setName("ChkAccorIDO"); // NOI18N
        ChkAccorIDO.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorIDO.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorIDO.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorIDO.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorIDO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorIDOActionPerformed(evt);
            }
        });
        PanelAccorIDO.add(ChkAccorIDO, java.awt.BorderLayout.WEST);

        ScrollRuangIDO.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Per Ruang :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollRuangIDO.setName("ScrollRuangIDO"); // NOI18N

        tbRincianRuangIDO.setName("tbRincianRuangIDO"); // NOI18N
        ScrollRuangIDO.setViewportView(tbRincianRuangIDO);

        PanelAccorIDO.add(ScrollRuangIDO, java.awt.BorderLayout.CENTER);

        internalFrameIDO.add(PanelAccorIDO, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Bundle IDO", internalFrameIDO);

        internalFrameISK.setBorder(null);
        internalFrameISK.setName("internalFrameISK"); // NOI18N
        internalFrameISK.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollISK.setName("ScrollISK"); // NOI18N
        ScrollISK.setOpaque(true);
        ScrollISK.setPreferredSize(new java.awt.Dimension(44, 44));

        tbISK.setName("tbISK"); // NOI18N
        tbISK.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbISKMouseClicked(evt);
            }
        });
        tbISK.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbISKKeyReleased(evt);
            }
        });
        ScrollISK.setViewportView(tbISK);

        internalFrameISK.add(ScrollISK, java.awt.BorderLayout.CENTER);

        PanelAccorISK.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorISK.setName("PanelAccorISK"); // NOI18N
        PanelAccorISK.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorISK.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorISK.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorISK.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorISK.setSelected(true);
        ChkAccorISK.setFocusable(false);
        ChkAccorISK.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorISK.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorISK.setName("ChkAccorISK"); // NOI18N
        ChkAccorISK.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorISK.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorISK.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorISK.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorISK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorISKActionPerformed(evt);
            }
        });
        PanelAccorISK.add(ChkAccorISK, java.awt.BorderLayout.WEST);

        ScrollRuangISK.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Per Ruang :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollRuangISK.setName("ScrollRuangISK"); // NOI18N

        tbRincianRuangISK.setName("tbRincianRuangISK"); // NOI18N
        ScrollRuangISK.setViewportView(tbRincianRuangISK);

        PanelAccorISK.add(ScrollRuangISK, java.awt.BorderLayout.CENTER);

        internalFrameISK.add(PanelAccorISK, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Bundle ISK", internalFrameISK);

        internalFramePLABSI.setBorder(null);
        internalFramePLABSI.setName("internalFramePLABSI"); // NOI18N
        internalFramePLABSI.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollPLABSI.setName("ScrollPLABSI"); // NOI18N
        ScrollPLABSI.setOpaque(true);
        ScrollPLABSI.setPreferredSize(new java.awt.Dimension(44, 44));

        tbPLABSI.setName("tbPLABSI"); // NOI18N
        tbPLABSI.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPLABSIMouseClicked(evt);
            }
        });
        tbPLABSI.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbPLABSIKeyReleased(evt);
            }
        });
        ScrollPLABSI.setViewportView(tbPLABSI);

        internalFramePLABSI.add(ScrollPLABSI, java.awt.BorderLayout.CENTER);

        PanelAccorPLABSI.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorPLABSI.setName("PanelAccorPLABSI"); // NOI18N
        PanelAccorPLABSI.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorPLABSI.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorPLABSI.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorPLABSI.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorPLABSI.setSelected(true);
        ChkAccorPLABSI.setFocusable(false);
        ChkAccorPLABSI.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorPLABSI.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorPLABSI.setName("ChkAccorPLABSI"); // NOI18N
        ChkAccorPLABSI.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorPLABSI.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorPLABSI.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorPLABSI.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorPLABSI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorPLABSIActionPerformed(evt);
            }
        });
        PanelAccorPLABSI.add(ChkAccorPLABSI, java.awt.BorderLayout.WEST);

        ScrollRuangPLABSI.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Per Ruang :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollRuangPLABSI.setName("ScrollRuangPLABSI"); // NOI18N

        tbRincianRuangPLABSI.setName("tbRincianRuangPLABSI"); // NOI18N
        ScrollRuangPLABSI.setViewportView(tbRincianRuangPLABSI);

        PanelAccorPLABSI.add(ScrollRuangPLABSI, java.awt.BorderLayout.CENTER);

        internalFramePLABSI.add(PanelAccorPLABSI, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Bundle PLABSI", internalFramePLABSI);

        internalFrameVAP.setBorder(null);
        internalFrameVAP.setName("internalFrameVAP"); // NOI18N
        internalFrameVAP.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollVAP.setName("ScrollVAP"); // NOI18N
        ScrollVAP.setOpaque(true);
        ScrollVAP.setPreferredSize(new java.awt.Dimension(44, 44));

        tbVAP.setName("tbVAP"); // NOI18N
        tbVAP.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbVAPMouseClicked(evt);
            }
        });
        tbVAP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbVAPKeyReleased(evt);
            }
        });
        ScrollVAP.setViewportView(tbVAP);

        internalFrameVAP.add(ScrollVAP, java.awt.BorderLayout.CENTER);

        PanelAccorVAP.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorVAP.setName("PanelAccorVAP"); // NOI18N
        PanelAccorVAP.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorVAP.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorVAP.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorVAP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorVAP.setSelected(true);
        ChkAccorVAP.setFocusable(false);
        ChkAccorVAP.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorVAP.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorVAP.setName("ChkAccorVAP"); // NOI18N
        ChkAccorVAP.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorVAP.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorVAP.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorVAP.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorVAP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorVAPActionPerformed(evt);
            }
        });
        PanelAccorVAP.add(ChkAccorVAP, java.awt.BorderLayout.WEST);

        ScrollRuangVAP.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Per Ruang :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollRuangVAP.setName("ScrollRuangVAP"); // NOI18N

        tbRincianRuangVAP.setName("tbRincianRuangVAP"); // NOI18N
        ScrollRuangVAP.setViewportView(tbRincianRuangVAP);

        PanelAccorVAP.add(ScrollRuangVAP, java.awt.BorderLayout.CENTER);

        internalFrameVAP.add(PanelAccorVAP, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Bundle VAP", internalFrameVAP);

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
        ThnCari.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                ThnCariItemStateChanged(evt);
            }
        });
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
            if(((TabRawat.getSelectedIndex()==0)&&(tabModeIADP.getRowCount()==0))||((TabRawat.getSelectedIndex()==1)&&(tabModeIDO.getRowCount()==0))||((TabRawat.getSelectedIndex()==2)&&(tabModeISK.getRowCount()==0))||((TabRawat.getSelectedIndex()==3)&&(tabModePLABSI.getRowCount()==0))||((TabRawat.getSelectedIndex()==4)&&(tabModeVAP.getRowCount()==0))){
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
                                                append("<td valign='top' colspan='14' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE IADP (PLEBITIS)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Petugas Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Hand Hygiene</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Skin Antiseptik</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Lokasi IV</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Perawatan Rutin</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeIADP.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbIADP.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,13),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='14'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='857px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundleIADP.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='14' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE IADP (PLEBITIS)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Petugas Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Hand Hygiene</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Skin Antiseptik</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Lokasi IV</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Perawatan Rutin</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeIADP.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbIADP.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,13),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='14'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='857px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundleIADP.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='14' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE IADP (PLEBITIS)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Petugas Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Hand Hygiene</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Skin Antiseptik</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Lokasi IV</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Perawatan Rutin</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeIADP.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbIADP.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIADP.getValueAt(i,13),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='14'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='857px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundleIADP.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Petugas Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Bundle Lengkap\";\"% Bundle Lengkap\";\"Hand Hygiene\";\"APD\";\"Skin Antiseptik\";\"Lokasi IV\";\"Perawatan Rutin\";\"NA\"\n");
                                for (i = 0; i < tabModeIADP.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbIADP.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbIADP.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbIADP.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbIADP.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbIADP.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbIADP.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbIADP.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbIADP.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbIADP.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbIADP.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbIADP.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbIADP.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbIADP.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbIADP.getValueAt(i,13),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanBundleIADP.csv");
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
                                                append("<td valign='top' colspan='13' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE IDO (INFEKSI DAERAH OPERASI)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Pencukuran Rambut</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Antibiotik</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Temperatur</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Gula Darah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeIDO.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbIDO.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,12),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='13'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='794px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundleIDO.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='13' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE IDO (INFEKSI DAERAH OPERASI)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Pencukuran Rambut</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Antibiotik</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Temperatur</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Gula Darah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeIDO.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbIDO.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,12),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='13'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='794px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundleIDO.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='13' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE IDO (INFEKSI DAERAH OPERASI)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Pencukuran Rambut</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Antibiotik</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Temperatur</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Gula Darah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeIDO.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbIDO.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIDO.getValueAt(i,12),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='13'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='794px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundleIDO.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Ruang Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Bundle Lengkap\";\"% Bundle Lengkap\";\"Pencukuran Rambut\";\"Antibiotik\";\"Temperatur\";\"Gula Darah\";\"NA\"\n");
                                for (i = 0; i < tabModeIDO.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbIDO.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbIDO.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbIDO.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbIDO.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbIDO.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbIDO.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbIDO.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbIDO.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbIDO.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbIDO.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbIDO.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbIDO.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbIDO.getValueAt(i,12),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanBundleIDO.csv");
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
                                                append("<td valign='top' colspan='17' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE ISK (INFEKSI SALURAN KEMIH)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Sesuai Indikasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Hand Hygiene</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>APD Tepat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Alat Steril</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Segera Dilepas</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Pengisian Balon</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Fiksasi Kateter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Urine Bag</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeISK.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbISK.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1084px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundleISK.html");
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
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE ISK (INFEKSI SALURAN KEMIH)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Sesuai Indikasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Hand Hygiene</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>APD Tepat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Alat Steril</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Segera Dilepas</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Pengisian Balon</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Fiksasi Kateter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Urine Bag</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeISK.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbISK.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1084px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundleISK.wps");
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
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE ISK (INFEKSI SALURAN KEMIH)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Sesuai Indikasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Hand Hygiene</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>APD Tepat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Alat Steril</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Segera Dilepas</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Pengisian Balon</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Fiksasi Kateter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Urine Bag</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeISK.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbISK.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbISK.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1084px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundleISK.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Ruang Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Bundle Lengkap\";\"% Bundle Lengkap\";\"Sesuai Indikasi\";\"Hand Hygiene\";\"APD Tepat\";\"Alat Steril\";\"Segera Dilepas\";\"Pengisian Balon\";\"Fiksasi Kateter\";\"Urine Bag\";\"NA\"\n");
                                for (i = 0; i < tabModeISK.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbISK.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,14),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,15),"")).append("\";\"").append(Objects.toString(tbISK.getValueAt(i,16),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanBundleISK.csv");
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
                                                append("<td valign='top' colspan='19' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE PLABSI<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sebelum</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>APD Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Lokasi Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Alat Steril</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Pembersihan Kulit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sesudah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Dressing Infus</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Spoit Disposable</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Tgl Jam Infus</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Set Infus 72 Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModePLABSI.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPLABSI.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,16),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,17),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,18),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='19'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1253px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundlePLABSI.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='19' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE PLABSI<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sebelum</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>APD Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Lokasi Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Alat Steril</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Pembersihan Kulit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sesudah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Dressing Infus</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Spoit Disposable</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Tgl Jam Infus</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Set Infus 72 Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModePLABSI.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPLABSI.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,16),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,17),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,18),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='19'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1253px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundlePLABSI.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='19' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE PLABSI<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sebelum</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>APD Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Lokasi Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Alat Steril</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Pembersihan Kulit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>HH Sesudah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Dressing Infus</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Spoit Disposable</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Tgl Jam Infus</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='86px'><b>Set Infus 72 Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModePLABSI.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPLABSI.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,16),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,17),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbPLABSI.getValueAt(i,18),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='19'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1253px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundlePLABSI.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Ruang Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Bundle Lengkap\";\"% Bundle Lengkap\";\"HH Sebelum\";\"APD Lengkap\";\"Lokasi Sesuai\";\"Alat Steril\";\"Pembersihan Kulit\";\"HH Sesudah\";\"Dressing Infus\";\"Spoit Disposable\";\"Tgl Jam Infus\";\"Set Infus 72 Jam\";\"NA\"\n");
                                for (i = 0; i < tabModePLABSI.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbPLABSI.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,14),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,15),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,16),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,17),"")).append("\";\"").append(Objects.toString(tbPLABSI.getValueAt(i,18),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanBundlePLABSI.csv");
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
                                                append("<td valign='top' colspan='17' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE VAP (VENTILATOR ASSOCIATED PNEUMONIA)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Posisi Kepala</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Pengkajian Harian</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Hand Hygiene</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Oral Hygiene</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Suction</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Peptic Ulcer</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>DVT</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>APD Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeVAP.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbVAP.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1041px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundleVAP.html");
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
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE VAP (VENTILATOR ASSOCIATED PNEUMONIA)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Posisi Kepala</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Pengkajian Harian</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Hand Hygiene</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Oral Hygiene</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Suction</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Peptic Ulcer</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>DVT</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>APD Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeVAP.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbVAP.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1041px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundleVAP.wps");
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
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN BUNDLE VAP (VENTILATOR ASSOCIATED PNEUMONIA)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='36px'><b>Ya</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Bundle Lengkap</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Posisi Kepala</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='91px'><b>Pengkajian Harian</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Hand Hygiene</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Oral Hygiene</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Suction</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='67px'><b>Peptic Ulcer</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>DVT</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>APD Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='32px'><b>NA</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeVAP.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbVAP.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbVAP.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17'><br>Keterangan :<br>% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100<br>% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100</td>").
                                            append("</tr>");
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1041px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanBundleVAP.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Ruang Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Ya\";\"% Kepatuhan\";\"Bundle Lengkap\";\"% Bundle Lengkap\";\"Posisi Kepala\";\"Pengkajian Harian\";\"Hand Hygiene\";\"Oral Hygiene\";\"Suction\";\"Peptic Ulcer\";\"DVT\";\"APD Sesuai\";\"NA\"\n");
                                for (i = 0; i < tabModeVAP.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbVAP.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,14),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,15),"")).append("\";\"").append(Objects.toString(tbVAP.getValueAt(i,16),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanBundleVAP.csv");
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
            if(((TabRawat.getSelectedIndex()==0)&&(tabModeIADP.getRowCount()==0))||((TabRawat.getSelectedIndex()==1)&&(tabModeIDO.getRowCount()==0))||((TabRawat.getSelectedIndex()==2)&&(tabModeISK.getRowCount()==0))||((TabRawat.getSelectedIndex()==3)&&(tabModePLABSI.getRowCount()==0))||((TabRawat.getSelectedIndex()==4)&&(tabModeVAP.getRowCount()==0))){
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
                            for(i=0;i<tabModeIADP.getRowCount()-1;i++){
                                if(tbIADP.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbIADP.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbIADP.getValueAt(i,5).toString()),"% Kepatuhan",tbIADP.getValueAt(i,0).toString());
                                }
                                if(tbIADP.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Bundle Lengkap",tbIADP.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbIADP.getValueAt(i,7).toString()),"% Bundle Lengkap",tbIADP.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Bundle IADP (Plebitis)","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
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
                            cf=new ChartFrame("Grafik Kepatuhan Bundle HAIs",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeIADP.getRowCount()-1;i++){
                                if(tbIADP.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbIADP.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbIADP.getValueAt(i,5).toString()),"% Kepatuhan",tbIADP.getValueAt(i,0).toString());
                                }
                                if(tbIADP.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Bundle Lengkap",tbIADP.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbIADP.getValueAt(i,7).toString()),"% Bundle Lengkap",tbIADP.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Bundle IADP (Plebitis)","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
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
                            cf=new ChartFrame("Grafik Kepatuhan Bundle HAIs",freeChart);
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
                            for(i=0;i<tabModeIDO.getRowCount()-1;i++){
                                if(tbIDO.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbIDO.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbIDO.getValueAt(i,5).toString()),"% Kepatuhan",tbIDO.getValueAt(i,0).toString());
                                }
                                if(tbIDO.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Bundle Lengkap",tbIDO.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbIDO.getValueAt(i,7).toString()),"% Bundle Lengkap",tbIDO.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Bundle IDO","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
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
                            cf=new ChartFrame("Grafik Kepatuhan Bundle HAIs",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeIDO.getRowCount()-1;i++){
                                if(tbIDO.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbIDO.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbIDO.getValueAt(i,5).toString()),"% Kepatuhan",tbIDO.getValueAt(i,0).toString());
                                }
                                if(tbIDO.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Bundle Lengkap",tbIDO.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbIDO.getValueAt(i,7).toString()),"% Bundle Lengkap",tbIDO.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Bundle IDO","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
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
                            cf=new ChartFrame("Grafik Kepatuhan Bundle HAIs",freeChart);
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
                            for(i=0;i<tabModeISK.getRowCount()-1;i++){
                                if(tbISK.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbISK.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbISK.getValueAt(i,5).toString()),"% Kepatuhan",tbISK.getValueAt(i,0).toString());
                                }
                                if(tbISK.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Bundle Lengkap",tbISK.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbISK.getValueAt(i,7).toString()),"% Bundle Lengkap",tbISK.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Bundle ISK","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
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
                            cf=new ChartFrame("Grafik Kepatuhan Bundle HAIs",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeISK.getRowCount()-1;i++){
                                if(tbISK.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbISK.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbISK.getValueAt(i,5).toString()),"% Kepatuhan",tbISK.getValueAt(i,0).toString());
                                }
                                if(tbISK.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Bundle Lengkap",tbISK.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbISK.getValueAt(i,7).toString()),"% Bundle Lengkap",tbISK.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Bundle ISK","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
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
                            cf=new ChartFrame("Grafik Kepatuhan Bundle HAIs",freeChart);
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
                            for(i=0;i<tabModePLABSI.getRowCount()-1;i++){
                                if(tbPLABSI.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbPLABSI.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbPLABSI.getValueAt(i,5).toString()),"% Kepatuhan",tbPLABSI.getValueAt(i,0).toString());
                                }
                                if(tbPLABSI.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Bundle Lengkap",tbPLABSI.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbPLABSI.getValueAt(i,7).toString()),"% Bundle Lengkap",tbPLABSI.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Bundle PLABSI","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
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
                            cf=new ChartFrame("Grafik Kepatuhan Bundle HAIs",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModePLABSI.getRowCount()-1;i++){
                                if(tbPLABSI.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbPLABSI.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbPLABSI.getValueAt(i,5).toString()),"% Kepatuhan",tbPLABSI.getValueAt(i,0).toString());
                                }
                                if(tbPLABSI.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Bundle Lengkap",tbPLABSI.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbPLABSI.getValueAt(i,7).toString()),"% Bundle Lengkap",tbPLABSI.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Bundle PLABSI","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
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
                            cf=new ChartFrame("Grafik Kepatuhan Bundle HAIs",freeChart);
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
                            for(i=0;i<tabModeVAP.getRowCount()-1;i++){
                                if(tbVAP.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbVAP.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbVAP.getValueAt(i,5).toString()),"% Kepatuhan",tbVAP.getValueAt(i,0).toString());
                                }
                                if(tbVAP.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Bundle Lengkap",tbVAP.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbVAP.getValueAt(i,7).toString()),"% Bundle Lengkap",tbVAP.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Bundle VAP","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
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
                            cf=new ChartFrame("Grafik Kepatuhan Bundle HAIs",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeVAP.getRowCount()-1;i++){
                                if(tbVAP.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"% Kepatuhan",tbVAP.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbVAP.getValueAt(i,5).toString()),"% Kepatuhan",tbVAP.getValueAt(i,0).toString());
                                }
                                if(tbVAP.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"% Bundle Lengkap",tbVAP.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbVAP.getValueAt(i,7).toString()),"% Bundle Lengkap",tbVAP.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Bundle VAP","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah item Ya / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            freeChart.addSubtitle(new TextTitle("% Bundle Lengkap = jumlah audit yang semua item dinilainya Ya / jumlah audit yang dinilai x 100",new Font("Tahoma",Font.PLAIN,11)));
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
                            cf=new ChartFrame("Grafik Kepatuhan Bundle HAIs",freeChart);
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
            if((new File("./cache/rekapbundlehaisiadp"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapbundlehaisiadp"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilIADP());
            }
        }else if(TabRawat.getSelectedIndex()==1){
            if((new File("./cache/rekapbundlehaisido"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapbundlehaisido"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilIDO());
            }
        }else if(TabRawat.getSelectedIndex()==2){
            if((new File("./cache/rekapbundlehaisisk"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapbundlehaisisk"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilISK());
            }
        }else if(TabRawat.getSelectedIndex()==3){
            if((new File("./cache/rekapbundlehaisplabsi"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapbundlehaisplabsi"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilPLABSI());
            }
        }else if(TabRawat.getSelectedIndex()==4){
            if((new File("./cache/rekapbundlehaisvap"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapbundlehaisvap"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilVAP());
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
                unduhIADP();
                tampilIADP();
            });
        }else if(TabRawat.getSelectedIndex()==1){
            runBackground(() ->{
                unduhRuang();
                unduhIDO();
                tampilIDO();
            });
        }else if(TabRawat.getSelectedIndex()==2){
            runBackground(() ->{
                unduhRuang();
                unduhISK();
                tampilISK();
            });
        }else if(TabRawat.getSelectedIndex()==3){
            runBackground(() ->{
                unduhRuang();
                unduhPLABSI();
                tampilPLABSI();
            });
        }else if(TabRawat.getSelectedIndex()==4){
            runBackground(() ->{
                unduhRuang();
                unduhVAP();
                tampilVAP();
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

    private void ChkAccorIADPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorIADPActionPerformed
        if(tbIADP.getSelectedRow()!= -1){
            isMenuIADP();
            tampilRincianIADP();
        }else{
            ChkAccorIADP.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorIADPActionPerformed

    private void tbIADPMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbIADPMouseClicked
        if(tabModeIADP.getRowCount()!=0){
            try {
                isMenuIADP();
                if(tbIADP.getSelectedRow()!= -1){
                    tampilRincianIADP();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbIADPMouseClicked

    private void tbIADPKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbIADPKeyReleased
        if(tabModeIADP.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbIADP.getSelectedRow()!= -1){
                    tampilRincianIADP();
                }
            }
        }
    }//GEN-LAST:event_tbIADPKeyReleased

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

    private void ThnCariItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_ThnCariItemStateChanged
        if((evt.getStateChange()==java.awt.event.ItemEvent.SELECTED)&&(this.isActive()==true)){
            if(TabRawat.getSelectedIndex()==0){
                if(new File("./cache/rekapbundlehaisiadp"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapbundlehaisiadp"+ThnCari.getSelectedItem()+".iyem")<=60)){
                    runBackground(() ->tampilIADP());
                }else{
                    runBackground(() ->{
                        unduhPegawai();
                        unduhIADP();
                        tampilIADP();
                    });
                }
            }else if(TabRawat.getSelectedIndex()==1){
                if(new File("./cache/rekapbundlehaisido"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapbundlehaisido"+ThnCari.getSelectedItem()+".iyem")<=60)){
                    runBackground(() ->tampilIDO());
                }else{
                    runBackground(() ->{
                        unduhRuang();
                        unduhIDO();
                        tampilIDO();
                    });
                }
            }else if(TabRawat.getSelectedIndex()==2){
                if(new File("./cache/rekapbundlehaisisk"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapbundlehaisisk"+ThnCari.getSelectedItem()+".iyem")<=60)){
                    runBackground(() ->tampilISK());
                }else{
                    runBackground(() ->{
                        unduhRuang();
                        unduhISK();
                        tampilISK();
                    });
                }
            }else if(TabRawat.getSelectedIndex()==3){
                if(new File("./cache/rekapbundlehaisplabsi"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapbundlehaisplabsi"+ThnCari.getSelectedItem()+".iyem")<=60)){
                    runBackground(() ->tampilPLABSI());
                }else{
                    runBackground(() ->{
                        unduhRuang();
                        unduhPLABSI();
                        tampilPLABSI();
                    });
                }
            }else if(TabRawat.getSelectedIndex()==4){
                if(new File("./cache/rekapbundlehaisvap"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapbundlehaisvap"+ThnCari.getSelectedItem()+".iyem")<=60)){
                    runBackground(() ->tampilVAP());
                }else{
                    runBackground(() ->{
                        unduhRuang();
                        unduhVAP();
                        tampilVAP();
                    });
                }
            }
        }
    }//GEN-LAST:event_ThnCariItemStateChanged

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if(TabRawat.getSelectedIndex()==0){
            if(new File("./cache/rekapbundlehaisiadp"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapbundlehaisiadp"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilIADP());
            }else{
                runBackground(() ->{
                    unduhPegawai();
                    unduhIADP();
                    tampilIADP();
                });
            }
        }else if(TabRawat.getSelectedIndex()==1){
            if(new File("./cache/rekapbundlehaisido"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapbundlehaisido"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilIDO());
            }else{
                runBackground(() ->{
                    unduhRuang();
                    unduhIDO();
                    tampilIDO();
                });
            }
        }else if(TabRawat.getSelectedIndex()==2){
            if(new File("./cache/rekapbundlehaisisk"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapbundlehaisisk"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilISK());
            }else{
                runBackground(() ->{
                    unduhRuang();
                    unduhISK();
                    tampilISK();
                });
            }
        }else if(TabRawat.getSelectedIndex()==3){
            if(new File("./cache/rekapbundlehaisplabsi"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapbundlehaisplabsi"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilPLABSI());
            }else{
                runBackground(() ->{
                    unduhRuang();
                    unduhPLABSI();
                    tampilPLABSI();
                });
            }
        }else if(TabRawat.getSelectedIndex()==4){
            if(new File("./cache/rekapbundlehaisvap"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapbundlehaisvap"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilVAP());
            }else{
                runBackground(() ->{
                    unduhRuang();
                    unduhVAP();
                    tampilVAP();
                });
            }
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void TabRincianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRincianMouseClicked
        if(tbIADP.getSelectedRow()!= -1){
            tampilRincianIADP();
        }
    }//GEN-LAST:event_TabRincianMouseClicked

    private void ChkAccorIDOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorIDOActionPerformed
        if(tbIDO.getSelectedRow()!= -1){
            isMenuIDO();
            tampilRincianIDO();
        }else{
            ChkAccorIDO.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorIDOActionPerformed

    private void tbIDOMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbIDOMouseClicked
        if(tabModeIDO.getRowCount()!=0){
            try {
                isMenuIDO();
                if(tbIDO.getSelectedRow()!= -1){
                    tampilRincianIDO();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbIDOMouseClicked

    private void tbIDOKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbIDOKeyReleased
        if(tabModeIDO.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbIDO.getSelectedRow()!= -1){
                    tampilRincianIDO();
                }
            }
        }
    }//GEN-LAST:event_tbIDOKeyReleased

    private void ChkAccorISKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorISKActionPerformed
        if(tbISK.getSelectedRow()!= -1){
            isMenuISK();
            tampilRincianISK();
        }else{
            ChkAccorISK.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorISKActionPerformed

    private void tbISKMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbISKMouseClicked
        if(tabModeISK.getRowCount()!=0){
            try {
                isMenuISK();
                if(tbISK.getSelectedRow()!= -1){
                    tampilRincianISK();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbISKMouseClicked

    private void tbISKKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbISKKeyReleased
        if(tabModeISK.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbISK.getSelectedRow()!= -1){
                    tampilRincianISK();
                }
            }
        }
    }//GEN-LAST:event_tbISKKeyReleased

    private void ChkAccorPLABSIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorPLABSIActionPerformed
        if(tbPLABSI.getSelectedRow()!= -1){
            isMenuPLABSI();
            tampilRincianPLABSI();
        }else{
            ChkAccorPLABSI.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorPLABSIActionPerformed

    private void tbPLABSIMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPLABSIMouseClicked
        if(tabModePLABSI.getRowCount()!=0){
            try {
                isMenuPLABSI();
                if(tbPLABSI.getSelectedRow()!= -1){
                    tampilRincianPLABSI();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbPLABSIMouseClicked

    private void tbPLABSIKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbPLABSIKeyReleased
        if(tabModePLABSI.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbPLABSI.getSelectedRow()!= -1){
                    tampilRincianPLABSI();
                }
            }
        }
    }//GEN-LAST:event_tbPLABSIKeyReleased

    private void ChkAccorVAPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorVAPActionPerformed
        if(tbVAP.getSelectedRow()!= -1){
            isMenuVAP();
            tampilRincianVAP();
        }else{
            ChkAccorVAP.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorVAPActionPerformed

    private void tbVAPMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbVAPMouseClicked
        if(tabModeVAP.getRowCount()!=0){
            try {
                isMenuVAP();
                if(tbVAP.getSelectedRow()!= -1){
                    tampilRincianVAP();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbVAPMouseClicked

    private void tbVAPKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbVAPKeyReleased
        if(tabModeVAP.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbVAP.getSelectedRow()!= -1){
                    tampilRincianVAP();
                }
            }
        }
    }//GEN-LAST:event_tbVAPKeyReleased

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgRekapKepatuhanBundleHAIs dialog = new DlgRekapKepatuhanBundleHAIs(new javax.swing.JFrame(), true);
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
    private widget.CekBox ChkAccorIADP;
    private widget.CekBox ChkAccorIDO;
    private widget.CekBox ChkAccorISK;
    private widget.CekBox ChkAccorPLABSI;
    private widget.CekBox ChkAccorVAP;
    private widget.ComboBox CmbPeriode;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.PanelBiasa PanelAccorIADP;
    private widget.PanelBiasa PanelAccorIDO;
    private widget.PanelBiasa PanelAccorISK;
    private widget.PanelBiasa PanelAccorPLABSI;
    private widget.PanelBiasa PanelAccorVAP;
    private widget.ScrollPane ScrollDepartemen;
    private widget.ScrollPane ScrollIADP;
    private widget.ScrollPane ScrollIDO;
    private widget.ScrollPane ScrollISK;
    private widget.ScrollPane ScrollJabatan;
    private widget.ScrollPane ScrollPLABSI;
    private widget.ScrollPane ScrollPetugas;
    private widget.ScrollPane ScrollRuangIDO;
    private widget.ScrollPane ScrollRuangISK;
    private widget.ScrollPane ScrollRuangPLABSI;
    private widget.ScrollPane ScrollRuangVAP;
    private widget.ScrollPane ScrollVAP;
    private widget.TextBox TCari;
    private widget.TabPane TabRawat;
    private widget.TabPane TabRincian;
    private widget.ComboBox ThnCari;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrameIADP;
    private widget.InternalFrame internalFrameIDO;
    private widget.InternalFrame internalFrameISK;
    private widget.InternalFrame internalFramePLABSI;
    private widget.InternalFrame internalFrameVAP;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label label11;
    private widget.panelisi panelGlass5;
    private widget.Table tbIADP;
    private widget.Table tbIDO;
    private widget.Table tbISK;
    private widget.Table tbPLABSI;
    private widget.Table tbRincianDepartemen;
    private widget.Table tbRincianJabatan;
    private widget.Table tbRincianPetugas;
    private widget.Table tbRincianRuangIDO;
    private widget.Table tbRincianRuangISK;
    private widget.Table tbRincianRuangPLABSI;
    private widget.Table tbRincianRuangVAP;
    private widget.Table tbVAP;
    // End of variables declaration//GEN-END:variables

    private void unduhPegawai(){
        try{
            file=new File("./cache/rekapbundlehaispegawai.iyem");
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
            fileWriter.write("{\"rekapbundlehaispegawai\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;

            file=new File("./cache/rekapbundlehaisdepartemen.iyem");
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
            fileWriter.write("{\"rekapbundlehaisdepartemen\":["+iyembuilder+"]}");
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
            file=new File("./cache/rekapbundlehaisruang.iyem");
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
            fileWriter.write("{\"rekapbundlehaisruang\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhIADP(){
        try{
            file=new File("./cache/rekapbundlehaisiadp"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_bundle_iadp.nik,audit_bundle_iadp.tanggal,audit_bundle_iadp.handhygiene,audit_bundle_iadp.apd,audit_bundle_iadp.skin_antiseptik,audit_bundle_iadp.lokasi_iv,audit_bundle_iadp.perawatan_rutin from audit_bundle_iadp where audit_bundle_iadp.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"NIK\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"Handhygiene\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Apd\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SkinAntiseptik\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"LokasiIv\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"PerawatanRutin\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"rekapbundlehaisiadp\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhIDO(){
        try{
            file=new File("./cache/rekapbundlehaisido"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_bundle_ido.id_ruang,audit_bundle_ido.tanggal,audit_bundle_ido.pencukuran_rambut,audit_bundle_ido.antibiotik,audit_bundle_ido.temperature,audit_bundle_ido.sugar from audit_bundle_ido where audit_bundle_ido.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"PencukuranRambut\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Antibiotik\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Temperature\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Sugar\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"rekapbundlehaisido\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhISK(){
        try{
            file=new File("./cache/rekapbundlehaisisk"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_bundle_isk.id_ruang,audit_bundle_isk.tanggal,audit_bundle_isk.pemasangan_sesuai_indikasi,audit_bundle_isk.hand_hygiene,audit_bundle_isk.menggunakan_apd_yang_tepat,audit_bundle_isk.pemasangan_menggunakan_alat_steril,audit_bundle_isk.segera_dilepas_setelah_tidak_diperlukan,audit_bundle_isk.pengisian_balon_sesuai_petunjuk,audit_bundle_isk.fiksasi_kateter_dengan_plester,audit_bundle_isk.urinebag_menggantung_tidak_menyentuh_lantai from audit_bundle_isk where audit_bundle_isk.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"PemasanganSesuaiIndikasi\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"HandHygiene\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"MenggunakanApdYangTepat\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"PemasanganMenggunakanAlatSteril\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SegeraDilepasSetelahTidakDiperlukan\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"PengisianBalonSesuaiPetunjuk\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"FiksasiKateterDenganPlester\":\"").append(String.valueOf(rs.getString(9)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"UrinebagMenggantungTidakMenyentuhLantai\":\"").append(String.valueOf(rs.getString(10)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"rekapbundlehaisisk\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhPLABSI(){
        try{
            file=new File("./cache/rekapbundlehaisplabsi"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_bundle_plabsi.id_ruang,audit_bundle_plabsi.tanggal,audit_bundle_plabsi.sebelum_melakukan_hand_hygiene,audit_bundle_plabsi.menggunakan_apd_lengkap,audit_bundle_plabsi.lokasi_pemasangan_sesuai,audit_bundle_plabsi.alat_yang_digunakan_steril,audit_bundle_plabsi.pembersihan_kulit,audit_bundle_plabsi.setelah_melakukan_hand_hygiene,audit_bundle_plabsi.perawatan_dressing_infus,audit_bundle_plabsi.spoit_yang_digunakan_disposible,audit_bundle_plabsi.memberi_tanggal_dan_jam_pemasangan_infus,audit_bundle_plabsi.set_infus_setiap_72jam from audit_bundle_plabsi where audit_bundle_plabsi.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"SebelumMelakukanHandHygiene\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"MenggunakanApdLengkap\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"LokasiPemasanganSesuai\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"AlatYangDigunakanSteril\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"PembersihanKulit\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SetelahMelakukanHandHygiene\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"PerawatanDressingInfus\":\"").append(String.valueOf(rs.getString(9)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SpoitYangDigunakanDisposible\":\"").append(String.valueOf(rs.getString(10)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"MemberiTanggalDanJamPemasanganInfus\":\"").append(String.valueOf(rs.getString(11)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SetInfusSetiap72jam\":\"").append(String.valueOf(rs.getString(12)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"rekapbundlehaisplabsi\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhVAP(){
        try{
            file=new File("./cache/rekapbundlehaisvap"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_bundle_vap.id_ruang,audit_bundle_vap.tanggal,audit_bundle_vap.posisi_kepala,audit_bundle_vap.pengkajian_setiap_hari,audit_bundle_vap.hand_hygiene,audit_bundle_vap.oral_hygiene,audit_bundle_vap.suction_manajemen_sekresi,audit_bundle_vap.profilaksis_peptic_ulcer,audit_bundle_vap.dvt_profiklasisi,audit_bundle_vap.penggunaan_apd_sesuai from audit_bundle_vap where audit_bundle_vap.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"PosisiKepala\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"PengkajianSetiapHari\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"HandHygiene\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"OralHygiene\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SuctionManajemenSekresi\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"ProfilaksisPepticUlcer\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"DvtProfiklasisi\":\"").append(String.valueOf(rs.getString(9)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"PenggunaanApdSesuai\":\"").append(String.valueOf(rs.getString(10)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"rekapbundlehaisvap\":["+iyembuilder+"]}");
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
        myObj = new FileReader("./cache/rekapbundlehaispegawai.iyem");
        root = mapper.readTree(myObj);
        datapegawai = root.path("rekapbundlehaispegawai");
        myObj.close();
        
        myObj = new FileReader("./cache/rekapbundlehaisdepartemen.iyem");
        root = mapper.readTree(myObj);
        datadepartemen = root.path("rekapbundlehaisdepartemen");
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
        myObj = new FileReader("./cache/rekapbundlehaisruang.iyem");
        root = mapper.readTree(myObj);
        dataruang = root.path("rekapbundlehaisruang");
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
        cocokpegawai=null;
        cocokruang=null;
        daftarjabatan=null;
        jumlah=null;
        audit=null;
        na=null;
        ya=null;
        dinilai=null;
        lengkap=null;
        auditdinilai=null;
        sudahdihitung=null;
        sudahdihitungperiode=null;
        urutan=null;
    }

    private void tampilIADP(){
        Valid.tabelKosong(tabModeIADP);
        Valid.tabelKosong(tabModeJabatan);
        Valid.tabelKosong(tabModeDepartemen);
        Valid.tabelKosong(tabModePetugas);
        try{
            bacaPegawai();
            myObj = new FileReader("./cache/rekapbundlehaisiadp"+ThnCari.getSelectedItem()+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapbundlehaisiadp");
            myObj.close();
            root = null;
            jumlah=new int[13];
            audit=new int[13];
            na=new int[13];
            ya=new int[13][6];
            dinilai=new int[13][6];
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
                    if(list.path("Handhygiene").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Handhygiene").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Handhygiene").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Apd").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Apd").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Apd").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SkinAntiseptik").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("SkinAntiseptik").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("SkinAntiseptik").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("LokasiIv").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("LokasiIv").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("LokasiIv").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("PerawatanRutin").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("PerawatanRutin").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("PerawatanRutin").asText().equals("NA")){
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
                        tabModeIADP.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(ThnCari.getSelectedItem().toString()),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),""+na[i]
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModeIADP.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+ThnCari.getSelectedItem(),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),""+na[i]
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModeIADP.addRow(new Object[]{
                    "Total :",""+jumlah[0],""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),
                    ""+lengkap[0],(auditdinilai[0]==0?"-":""+(Math.round(lengkap[0]*1000.0/auditdinilai[0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
                    (dinilai[0][5]==0?"-":""+(Math.round(ya[0][5]*1000.0/dinilai[0][5])/10.0)),""+na[0]
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModeIADP.getRowCount()>0?tabModeIADP.getRowCount()-1:0));
    }

    private void tampilRincianIADP(){
        Valid.tabelKosong(tabModeJabatan);
        Valid.tabelKosong(tabModeDepartemen);
        Valid.tabelKosong(tabModePetugas);
        if((ceksukses==false)&&(TabRincian.isVisible()==true)){
            namaperiode=tbIADP.getValueAt(tbIADP.getSelectedRow(),0).toString();
            if(namaperiode.equals("Total :")){
                periodeawal=ThnCari.getSelectedItem()+"-01-01 00:00:00";
                periodeakhir=ThnCari.getSelectedItem()+"-12-31 23:59:59";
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
                    myObj = new FileReader("./cache/rekapbundlehaisiadp"+ThnCari.getSelectedItem()+".iyem");
                    root = mapper.readTree(myObj);
                    dataaudit = root.path("rekapbundlehaisiadp");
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
                    ya=new int[jumlahjabatan][6];
                    dinilai=new int[jumlahjabatan][6];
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
                                if(list.path("Handhygiene").asText().equals("Ya")){
                                    ya[kelompok][1]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Handhygiene").asText().equals("Tidak")){
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Apd").asText().equals("Ya")){
                                    ya[kelompok][2]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Apd").asText().equals("Tidak")){
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("SkinAntiseptik").asText().equals("Ya")){
                                    ya[kelompok][3]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("SkinAntiseptik").asText().equals("Tidak")){
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("LokasiIv").asText().equals("Ya")){
                                    ya[kelompok][4]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("LokasiIv").asText().equals("Tidak")){
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("PerawatanRutin").asText().equals("Ya")){
                                    ya[kelompok][5]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("PerawatanRutin").asText().equals("Tidak")){
                                    dinilai[kelompok][5]++;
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
                                itemtidak=itemtidak+", Hand Hygiene ("+(dinilai[i][1]-ya[i][1])+")";
                            }
                            if(ya[i][2]<dinilai[i][2]){
                                itemtidak=itemtidak+", APD ("+(dinilai[i][2]-ya[i][2])+")";
                            }
                            if(ya[i][3]<dinilai[i][3]){
                                itemtidak=itemtidak+", Skin Antiseptik ("+(dinilai[i][3]-ya[i][3])+")";
                            }
                            if(ya[i][4]<dinilai[i][4]){
                                itemtidak=itemtidak+", Lokasi IV ("+(dinilai[i][4]-ya[i][4])+")";
                            }
                            if(ya[i][5]<dinilai[i][5]){
                                itemtidak=itemtidak+", Perawatan Rutin ("+(dinilai[i][5]-ya[i][5])+")";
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
                        i=tbIADP.getSelectedRow();
                        tabModeJabatan.addRow(new Object[]{
                            "Total :",tbIADP.getValueAt(i,1),tbIADP.getValueAt(i,2),tbIADP.getValueAt(i,3),tbIADP.getValueAt(i,4),tbIADP.getValueAt(i,5),tbIADP.getValueAt(i,6),tbIADP.getValueAt(i,7),""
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
                    myObj = new FileReader("./cache/rekapbundlehaisiadp"+ThnCari.getSelectedItem()+".iyem");
                    root = mapper.readTree(myObj);
                    dataaudit = root.path("rekapbundlehaisiadp");
                    myObj.close();
                    root = null;
                    jumlah=new int[datadepartemen.size()];
                    audit=new int[datadepartemen.size()];
                    ya=new int[datadepartemen.size()][6];
                    dinilai=new int[datadepartemen.size()][6];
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
                                if(list.path("Handhygiene").asText().equals("Ya")){
                                    ya[kelompok][1]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Handhygiene").asText().equals("Tidak")){
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Apd").asText().equals("Ya")){
                                    ya[kelompok][2]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Apd").asText().equals("Tidak")){
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("SkinAntiseptik").asText().equals("Ya")){
                                    ya[kelompok][3]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("SkinAntiseptik").asText().equals("Tidak")){
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("LokasiIv").asText().equals("Ya")){
                                    ya[kelompok][4]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("LokasiIv").asText().equals("Tidak")){
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("PerawatanRutin").asText().equals("Ya")){
                                    ya[kelompok][5]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("PerawatanRutin").asText().equals("Tidak")){
                                    dinilai[kelompok][5]++;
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
                                itemtidak=itemtidak+", Hand Hygiene ("+(dinilai[i][1]-ya[i][1])+")";
                            }
                            if(ya[i][2]<dinilai[i][2]){
                                itemtidak=itemtidak+", APD ("+(dinilai[i][2]-ya[i][2])+")";
                            }
                            if(ya[i][3]<dinilai[i][3]){
                                itemtidak=itemtidak+", Skin Antiseptik ("+(dinilai[i][3]-ya[i][3])+")";
                            }
                            if(ya[i][4]<dinilai[i][4]){
                                itemtidak=itemtidak+", Lokasi IV ("+(dinilai[i][4]-ya[i][4])+")";
                            }
                            if(ya[i][5]<dinilai[i][5]){
                                itemtidak=itemtidak+", Perawatan Rutin ("+(dinilai[i][5]-ya[i][5])+")";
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
                        i=tbIADP.getSelectedRow();
                        tabModeDepartemen.addRow(new Object[]{
                            "Total :",tbIADP.getValueAt(i,1),tbIADP.getValueAt(i,2),tbIADP.getValueAt(i,3),tbIADP.getValueAt(i,4),tbIADP.getValueAt(i,5),tbIADP.getValueAt(i,6),tbIADP.getValueAt(i,7),""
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
                    myObj = new FileReader("./cache/rekapbundlehaisiadp"+ThnCari.getSelectedItem()+".iyem");
                    root = mapper.readTree(myObj);
                    dataaudit = root.path("rekapbundlehaisiadp");
                    myObj.close();
                    root = null;
                    jumlah=new int[datapegawai.size()];
                    audit=new int[datapegawai.size()];
                    ya=new int[datapegawai.size()][6];
                    dinilai=new int[datapegawai.size()][6];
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
                                if(list.path("Handhygiene").asText().equals("Ya")){
                                    ya[kelompok][1]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Handhygiene").asText().equals("Tidak")){
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("Apd").asText().equals("Ya")){
                                    ya[kelompok][2]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("Apd").asText().equals("Tidak")){
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("SkinAntiseptik").asText().equals("Ya")){
                                    ya[kelompok][3]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("SkinAntiseptik").asText().equals("Tidak")){
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("LokasiIv").asText().equals("Ya")){
                                    ya[kelompok][4]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("LokasiIv").asText().equals("Tidak")){
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                    adatidak=true;
                                }
                                if(list.path("PerawatanRutin").asText().equals("Ya")){
                                    ya[kelompok][5]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                    adaya=true;
                                }else if(list.path("PerawatanRutin").asText().equals("Tidak")){
                                    dinilai[kelompok][5]++;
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
                            itemtidak=itemtidak+", Hand Hygiene ("+(dinilai[urutan[i]][1]-ya[urutan[i]][1])+")";
                        }
                        if(ya[urutan[i]][2]<dinilai[urutan[i]][2]){
                            itemtidak=itemtidak+", APD ("+(dinilai[urutan[i]][2]-ya[urutan[i]][2])+")";
                        }
                        if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                            itemtidak=itemtidak+", Skin Antiseptik ("+(dinilai[urutan[i]][3]-ya[urutan[i]][3])+")";
                        }
                        if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                            itemtidak=itemtidak+", Lokasi IV ("+(dinilai[urutan[i]][4]-ya[urutan[i]][4])+")";
                        }
                        if(ya[urutan[i]][5]<dinilai[urutan[i]][5]){
                            itemtidak=itemtidak+", Perawatan Rutin ("+(dinilai[urutan[i]][5]-ya[urutan[i]][5])+")";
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
                        i=tbIADP.getSelectedRow();
                        tabModePetugas.addRow(new Object[]{
                            "Total :",tbIADP.getValueAt(i,1),tbIADP.getValueAt(i,2),tbIADP.getValueAt(i,3),tbIADP.getValueAt(i,4),tbIADP.getValueAt(i,5),tbIADP.getValueAt(i,6),tbIADP.getValueAt(i,7),""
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

    private void tampilIDO(){
        Valid.tabelKosong(tabModeIDO);
        Valid.tabelKosong(tabModeRuangIDO);
        try{
            bacaRuang();
            myObj = new FileReader("./cache/rekapbundlehaisido"+ThnCari.getSelectedItem()+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapbundlehaisido");
            myObj.close();
            root = null;
            jumlah=new int[13];
            audit=new int[13];
            na=new int[13];
            ya=new int[13][5];
            dinilai=new int[13][5];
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
                    if(list.path("PencukuranRambut").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("PencukuranRambut").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("PencukuranRambut").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Antibiotik").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Antibiotik").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Antibiotik").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Temperature").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Temperature").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Temperature").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("Sugar").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("Sugar").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("Sugar").asText().equals("NA")){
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
                        tabModeIDO.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(ThnCari.getSelectedItem().toString()),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModeIDO.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+ThnCari.getSelectedItem(),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModeIDO.addRow(new Object[]{
                    "Total :",""+jumlah[0],""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),
                    ""+lengkap[0],(auditdinilai[0]==0?"-":""+(Math.round(lengkap[0]*1000.0/auditdinilai[0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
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
        LCount.setText(""+(tabModeIDO.getRowCount()>0?tabModeIDO.getRowCount()-1:0));
    }

    private void tampilRincianIDO(){
        Valid.tabelKosong(tabModeRuangIDO);
        if((ceksukses==false)&&(ScrollRuangIDO.isVisible()==true)){
            namaperiode=tbIDO.getValueAt(tbIDO.getSelectedRow(),0).toString();
            if(namaperiode.equals("Total :")){
                periodeawal=ThnCari.getSelectedItem()+"-01-01 00:00:00";
                periodeakhir=ThnCari.getSelectedItem()+"-12-31 23:59:59";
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
                myObj = new FileReader("./cache/rekapbundlehaisido"+ThnCari.getSelectedItem()+".iyem");
                root = mapper.readTree(myObj);
                dataaudit = root.path("rekapbundlehaisido");
                myObj.close();
                root = null;
                audit=new int[dataruang.size()];
                ya=new int[dataruang.size()][5];
                dinilai=new int[dataruang.size()][5];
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
                            if(list.path("PencukuranRambut").asText().equals("Ya")){
                                ya[indeksruang][1]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("PencukuranRambut").asText().equals("Tidak")){
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Antibiotik").asText().equals("Ya")){
                                ya[indeksruang][2]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Antibiotik").asText().equals("Tidak")){
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Temperature").asText().equals("Ya")){
                                ya[indeksruang][3]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Temperature").asText().equals("Tidak")){
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("Sugar").asText().equals("Ya")){
                                ya[indeksruang][4]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("Sugar").asText().equals("Tidak")){
                                dinilai[indeksruang][4]++;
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
                        itemtidak=itemtidak+", Pencukuran Rambut ("+(dinilai[urutan[i]][1]-ya[urutan[i]][1])+")";
                    }
                    if(ya[urutan[i]][2]<dinilai[urutan[i]][2]){
                        itemtidak=itemtidak+", Antibiotik ("+(dinilai[urutan[i]][2]-ya[urutan[i]][2])+")";
                    }
                    if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                        itemtidak=itemtidak+", Temperatur ("+(dinilai[urutan[i]][3]-ya[urutan[i]][3])+")";
                    }
                    if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                        itemtidak=itemtidak+", Gula Darah ("+(dinilai[urutan[i]][4]-ya[urutan[i]][4])+")";
                    }
                    if(itemtidak.length()>0){
                        itemtidak=itemtidak.substring(2);
                    }
                    tabModeRuangIDO.addRow(new Object[]{
                        dataruang.get(urutan[i]).path("NamaRuang").asText(),""+audit[urutan[i]],""+dinilai[urutan[i]][0],""+ya[urutan[i]][0],
                        (dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),""+lengkap[urutan[i]],
                        (auditdinilai[urutan[i]]==0?"-":""+(Math.round(lengkap[urutan[i]]*1000.0/auditdinilai[urutan[i]])/10.0)),itemtidak
                    });
                }
                if(tabModeRuangIDO.getRowCount()>0){
                    i=tbIDO.getSelectedRow();
                    tabModeRuangIDO.addRow(new Object[]{
                        "Total :",tbIDO.getValueAt(i,2),tbIDO.getValueAt(i,3),tbIDO.getValueAt(i,4),tbIDO.getValueAt(i,5),tbIDO.getValueAt(i,6),tbIDO.getValueAt(i,7),""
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

    private void tampilISK(){
        Valid.tabelKosong(tabModeISK);
        Valid.tabelKosong(tabModeRuangISK);
        try{
            bacaRuang();
            myObj = new FileReader("./cache/rekapbundlehaisisk"+ThnCari.getSelectedItem()+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapbundlehaisisk");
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
                    if(list.path("PemasanganSesuaiIndikasi").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("PemasanganSesuaiIndikasi").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("PemasanganSesuaiIndikasi").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("HandHygiene").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("HandHygiene").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("HandHygiene").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("MenggunakanApdYangTepat").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("MenggunakanApdYangTepat").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("MenggunakanApdYangTepat").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("PemasanganMenggunakanAlatSteril").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("PemasanganMenggunakanAlatSteril").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("PemasanganMenggunakanAlatSteril").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SegeraDilepasSetelahTidakDiperlukan").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("SegeraDilepasSetelahTidakDiperlukan").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("SegeraDilepasSetelahTidakDiperlukan").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("PengisianBalonSesuaiPetunjuk").asText().equals("Ya")){
                        ya[periode][6]++;
                        ya[periode][0]++;
                        ya[0][6]++;
                        ya[0][0]++;
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("PengisianBalonSesuaiPetunjuk").asText().equals("Tidak")){
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("PengisianBalonSesuaiPetunjuk").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("FiksasiKateterDenganPlester").asText().equals("Ya")){
                        ya[periode][7]++;
                        ya[periode][0]++;
                        ya[0][7]++;
                        ya[0][0]++;
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("FiksasiKateterDenganPlester").asText().equals("Tidak")){
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("FiksasiKateterDenganPlester").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("UrinebagMenggantungTidakMenyentuhLantai").asText().equals("Ya")){
                        ya[periode][8]++;
                        ya[periode][0]++;
                        ya[0][8]++;
                        ya[0][0]++;
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("UrinebagMenggantungTidakMenyentuhLantai").asText().equals("Tidak")){
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("UrinebagMenggantungTidakMenyentuhLantai").asText().equals("NA")){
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
                        tabModeISK.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(ThnCari.getSelectedItem().toString()),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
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
                        tabModeISK.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+ThnCari.getSelectedItem(),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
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
                tabModeISK.addRow(new Object[]{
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
        LCount.setText(""+(tabModeISK.getRowCount()>0?tabModeISK.getRowCount()-1:0));
    }

    private void tampilRincianISK(){
        Valid.tabelKosong(tabModeRuangISK);
        if((ceksukses==false)&&(ScrollRuangISK.isVisible()==true)){
            namaperiode=tbISK.getValueAt(tbISK.getSelectedRow(),0).toString();
            if(namaperiode.equals("Total :")){
                periodeawal=ThnCari.getSelectedItem()+"-01-01 00:00:00";
                periodeakhir=ThnCari.getSelectedItem()+"-12-31 23:59:59";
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
                myObj = new FileReader("./cache/rekapbundlehaisisk"+ThnCari.getSelectedItem()+".iyem");
                root = mapper.readTree(myObj);
                dataaudit = root.path("rekapbundlehaisisk");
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
                            if(list.path("PemasanganSesuaiIndikasi").asText().equals("Ya")){
                                ya[indeksruang][1]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("PemasanganSesuaiIndikasi").asText().equals("Tidak")){
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("HandHygiene").asText().equals("Ya")){
                                ya[indeksruang][2]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("HandHygiene").asText().equals("Tidak")){
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("MenggunakanApdYangTepat").asText().equals("Ya")){
                                ya[indeksruang][3]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("MenggunakanApdYangTepat").asText().equals("Tidak")){
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("PemasanganMenggunakanAlatSteril").asText().equals("Ya")){
                                ya[indeksruang][4]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("PemasanganMenggunakanAlatSteril").asText().equals("Tidak")){
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("SegeraDilepasSetelahTidakDiperlukan").asText().equals("Ya")){
                                ya[indeksruang][5]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("SegeraDilepasSetelahTidakDiperlukan").asText().equals("Tidak")){
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("PengisianBalonSesuaiPetunjuk").asText().equals("Ya")){
                                ya[indeksruang][6]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("PengisianBalonSesuaiPetunjuk").asText().equals("Tidak")){
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("FiksasiKateterDenganPlester").asText().equals("Ya")){
                                ya[indeksruang][7]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("FiksasiKateterDenganPlester").asText().equals("Tidak")){
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("UrinebagMenggantungTidakMenyentuhLantai").asText().equals("Ya")){
                                ya[indeksruang][8]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][8]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("UrinebagMenggantungTidakMenyentuhLantai").asText().equals("Tidak")){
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
                        itemtidak=itemtidak+", Sesuai Indikasi ("+(dinilai[urutan[i]][1]-ya[urutan[i]][1])+")";
                    }
                    if(ya[urutan[i]][2]<dinilai[urutan[i]][2]){
                        itemtidak=itemtidak+", Hand Hygiene ("+(dinilai[urutan[i]][2]-ya[urutan[i]][2])+")";
                    }
                    if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                        itemtidak=itemtidak+", APD Tepat ("+(dinilai[urutan[i]][3]-ya[urutan[i]][3])+")";
                    }
                    if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                        itemtidak=itemtidak+", Alat Steril ("+(dinilai[urutan[i]][4]-ya[urutan[i]][4])+")";
                    }
                    if(ya[urutan[i]][5]<dinilai[urutan[i]][5]){
                        itemtidak=itemtidak+", Segera Dilepas ("+(dinilai[urutan[i]][5]-ya[urutan[i]][5])+")";
                    }
                    if(ya[urutan[i]][6]<dinilai[urutan[i]][6]){
                        itemtidak=itemtidak+", Pengisian Balon ("+(dinilai[urutan[i]][6]-ya[urutan[i]][6])+")";
                    }
                    if(ya[urutan[i]][7]<dinilai[urutan[i]][7]){
                        itemtidak=itemtidak+", Fiksasi Kateter ("+(dinilai[urutan[i]][7]-ya[urutan[i]][7])+")";
                    }
                    if(ya[urutan[i]][8]<dinilai[urutan[i]][8]){
                        itemtidak=itemtidak+", Urine Bag ("+(dinilai[urutan[i]][8]-ya[urutan[i]][8])+")";
                    }
                    if(itemtidak.length()>0){
                        itemtidak=itemtidak.substring(2);
                    }
                    tabModeRuangISK.addRow(new Object[]{
                        dataruang.get(urutan[i]).path("NamaRuang").asText(),""+audit[urutan[i]],""+dinilai[urutan[i]][0],""+ya[urutan[i]][0],
                        (dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),""+lengkap[urutan[i]],
                        (auditdinilai[urutan[i]]==0?"-":""+(Math.round(lengkap[urutan[i]]*1000.0/auditdinilai[urutan[i]])/10.0)),itemtidak
                    });
                }
                if(tabModeRuangISK.getRowCount()>0){
                    i=tbISK.getSelectedRow();
                    tabModeRuangISK.addRow(new Object[]{
                        "Total :",tbISK.getValueAt(i,2),tbISK.getValueAt(i,3),tbISK.getValueAt(i,4),tbISK.getValueAt(i,5),tbISK.getValueAt(i,6),tbISK.getValueAt(i,7),""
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

    private void tampilPLABSI(){
        Valid.tabelKosong(tabModePLABSI);
        Valid.tabelKosong(tabModeRuangPLABSI);
        try{
            bacaRuang();
            myObj = new FileReader("./cache/rekapbundlehaisplabsi"+ThnCari.getSelectedItem()+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapbundlehaisplabsi");
            myObj.close();
            root = null;
            jumlah=new int[13];
            audit=new int[13];
            na=new int[13];
            ya=new int[13][11];
            dinilai=new int[13][11];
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
                    if(list.path("SebelumMelakukanHandHygiene").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("SebelumMelakukanHandHygiene").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("SebelumMelakukanHandHygiene").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("MenggunakanApdLengkap").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("MenggunakanApdLengkap").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("MenggunakanApdLengkap").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("LokasiPemasanganSesuai").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("LokasiPemasanganSesuai").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("LokasiPemasanganSesuai").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("AlatYangDigunakanSteril").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("AlatYangDigunakanSteril").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("AlatYangDigunakanSteril").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("PembersihanKulit").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("PembersihanKulit").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("PembersihanKulit").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SetelahMelakukanHandHygiene").asText().equals("Ya")){
                        ya[periode][6]++;
                        ya[periode][0]++;
                        ya[0][6]++;
                        ya[0][0]++;
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("SetelahMelakukanHandHygiene").asText().equals("Tidak")){
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("SetelahMelakukanHandHygiene").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("PerawatanDressingInfus").asText().equals("Ya")){
                        ya[periode][7]++;
                        ya[periode][0]++;
                        ya[0][7]++;
                        ya[0][0]++;
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("PerawatanDressingInfus").asText().equals("Tidak")){
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("PerawatanDressingInfus").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SpoitYangDigunakanDisposible").asText().equals("Ya")){
                        ya[periode][8]++;
                        ya[periode][0]++;
                        ya[0][8]++;
                        ya[0][0]++;
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("SpoitYangDigunakanDisposible").asText().equals("Tidak")){
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("SpoitYangDigunakanDisposible").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("MemberiTanggalDanJamPemasanganInfus").asText().equals("Ya")){
                        ya[periode][9]++;
                        ya[periode][0]++;
                        ya[0][9]++;
                        ya[0][0]++;
                        dinilai[periode][9]++;
                        dinilai[periode][0]++;
                        dinilai[0][9]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("MemberiTanggalDanJamPemasanganInfus").asText().equals("Tidak")){
                        dinilai[periode][9]++;
                        dinilai[periode][0]++;
                        dinilai[0][9]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("MemberiTanggalDanJamPemasanganInfus").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SetInfusSetiap72jam").asText().equals("Ya")){
                        ya[periode][10]++;
                        ya[periode][0]++;
                        ya[0][10]++;
                        ya[0][0]++;
                        dinilai[periode][10]++;
                        dinilai[periode][0]++;
                        dinilai[0][10]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("SetInfusSetiap72jam").asText().equals("Tidak")){
                        dinilai[periode][10]++;
                        dinilai[periode][0]++;
                        dinilai[0][10]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("SetInfusSetiap72jam").asText().equals("NA")){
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
                        tabModePLABSI.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(ThnCari.getSelectedItem().toString()),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            (dinilai[i][7]==0?"-":""+(Math.round(ya[i][7]*1000.0/dinilai[i][7])/10.0)),(dinilai[i][8]==0?"-":""+(Math.round(ya[i][8]*1000.0/dinilai[i][8])/10.0)),
                            (dinilai[i][9]==0?"-":""+(Math.round(ya[i][9]*1000.0/dinilai[i][9])/10.0)),
                            (dinilai[i][10]==0?"-":""+(Math.round(ya[i][10]*1000.0/dinilai[i][10])/10.0)),""+na[i]
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModePLABSI.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+ThnCari.getSelectedItem(),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),""+lengkap[i],
                            (auditdinilai[i]==0?"-":""+(Math.round(lengkap[i]*1000.0/auditdinilai[i])/10.0)),
                            (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                            (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                            (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),(dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),
                            (dinilai[i][7]==0?"-":""+(Math.round(ya[i][7]*1000.0/dinilai[i][7])/10.0)),(dinilai[i][8]==0?"-":""+(Math.round(ya[i][8]*1000.0/dinilai[i][8])/10.0)),
                            (dinilai[i][9]==0?"-":""+(Math.round(ya[i][9]*1000.0/dinilai[i][9])/10.0)),
                            (dinilai[i][10]==0?"-":""+(Math.round(ya[i][10]*1000.0/dinilai[i][10])/10.0)),""+na[i]
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModePLABSI.addRow(new Object[]{
                    "Total :",""+jumlah[0],""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),
                    ""+lengkap[0],(auditdinilai[0]==0?"-":""+(Math.round(lengkap[0]*1000.0/auditdinilai[0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
                    (dinilai[0][5]==0?"-":""+(Math.round(ya[0][5]*1000.0/dinilai[0][5])/10.0)),(dinilai[0][6]==0?"-":""+(Math.round(ya[0][6]*1000.0/dinilai[0][6])/10.0)),
                    (dinilai[0][7]==0?"-":""+(Math.round(ya[0][7]*1000.0/dinilai[0][7])/10.0)),(dinilai[0][8]==0?"-":""+(Math.round(ya[0][8]*1000.0/dinilai[0][8])/10.0)),
                    (dinilai[0][9]==0?"-":""+(Math.round(ya[0][9]*1000.0/dinilai[0][9])/10.0)),
                    (dinilai[0][10]==0?"-":""+(Math.round(ya[0][10]*1000.0/dinilai[0][10])/10.0)),""+na[0]
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModePLABSI.getRowCount()>0?tabModePLABSI.getRowCount()-1:0));
    }

    private void tampilRincianPLABSI(){
        Valid.tabelKosong(tabModeRuangPLABSI);
        if((ceksukses==false)&&(ScrollRuangPLABSI.isVisible()==true)){
            namaperiode=tbPLABSI.getValueAt(tbPLABSI.getSelectedRow(),0).toString();
            if(namaperiode.equals("Total :")){
                periodeawal=ThnCari.getSelectedItem()+"-01-01 00:00:00";
                periodeakhir=ThnCari.getSelectedItem()+"-12-31 23:59:59";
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
                myObj = new FileReader("./cache/rekapbundlehaisplabsi"+ThnCari.getSelectedItem()+".iyem");
                root = mapper.readTree(myObj);
                dataaudit = root.path("rekapbundlehaisplabsi");
                myObj.close();
                root = null;
                audit=new int[dataruang.size()];
                ya=new int[dataruang.size()][11];
                dinilai=new int[dataruang.size()][11];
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
                            if(list.path("SebelumMelakukanHandHygiene").asText().equals("Ya")){
                                ya[indeksruang][1]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("SebelumMelakukanHandHygiene").asText().equals("Tidak")){
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("MenggunakanApdLengkap").asText().equals("Ya")){
                                ya[indeksruang][2]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("MenggunakanApdLengkap").asText().equals("Tidak")){
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("LokasiPemasanganSesuai").asText().equals("Ya")){
                                ya[indeksruang][3]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("LokasiPemasanganSesuai").asText().equals("Tidak")){
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("AlatYangDigunakanSteril").asText().equals("Ya")){
                                ya[indeksruang][4]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("AlatYangDigunakanSteril").asText().equals("Tidak")){
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("PembersihanKulit").asText().equals("Ya")){
                                ya[indeksruang][5]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("PembersihanKulit").asText().equals("Tidak")){
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("SetelahMelakukanHandHygiene").asText().equals("Ya")){
                                ya[indeksruang][6]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("SetelahMelakukanHandHygiene").asText().equals("Tidak")){
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("PerawatanDressingInfus").asText().equals("Ya")){
                                ya[indeksruang][7]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("PerawatanDressingInfus").asText().equals("Tidak")){
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("SpoitYangDigunakanDisposible").asText().equals("Ya")){
                                ya[indeksruang][8]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][8]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("SpoitYangDigunakanDisposible").asText().equals("Tidak")){
                                dinilai[indeksruang][8]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("MemberiTanggalDanJamPemasanganInfus").asText().equals("Ya")){
                                ya[indeksruang][9]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][9]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("MemberiTanggalDanJamPemasanganInfus").asText().equals("Tidak")){
                                dinilai[indeksruang][9]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("SetInfusSetiap72jam").asText().equals("Ya")){
                                ya[indeksruang][10]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][10]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("SetInfusSetiap72jam").asText().equals("Tidak")){
                                dinilai[indeksruang][10]++;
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
                        itemtidak=itemtidak+", APD Lengkap ("+(dinilai[urutan[i]][2]-ya[urutan[i]][2])+")";
                    }
                    if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                        itemtidak=itemtidak+", Lokasi Sesuai ("+(dinilai[urutan[i]][3]-ya[urutan[i]][3])+")";
                    }
                    if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                        itemtidak=itemtidak+", Alat Steril ("+(dinilai[urutan[i]][4]-ya[urutan[i]][4])+")";
                    }
                    if(ya[urutan[i]][5]<dinilai[urutan[i]][5]){
                        itemtidak=itemtidak+", Pembersihan Kulit ("+(dinilai[urutan[i]][5]-ya[urutan[i]][5])+")";
                    }
                    if(ya[urutan[i]][6]<dinilai[urutan[i]][6]){
                        itemtidak=itemtidak+", HH Sesudah ("+(dinilai[urutan[i]][6]-ya[urutan[i]][6])+")";
                    }
                    if(ya[urutan[i]][7]<dinilai[urutan[i]][7]){
                        itemtidak=itemtidak+", Dressing Infus ("+(dinilai[urutan[i]][7]-ya[urutan[i]][7])+")";
                    }
                    if(ya[urutan[i]][8]<dinilai[urutan[i]][8]){
                        itemtidak=itemtidak+", Spoit Disposable ("+(dinilai[urutan[i]][8]-ya[urutan[i]][8])+")";
                    }
                    if(ya[urutan[i]][9]<dinilai[urutan[i]][9]){
                        itemtidak=itemtidak+", Tgl Jam Infus ("+(dinilai[urutan[i]][9]-ya[urutan[i]][9])+")";
                    }
                    if(ya[urutan[i]][10]<dinilai[urutan[i]][10]){
                        itemtidak=itemtidak+", Set Infus 72 Jam ("+(dinilai[urutan[i]][10]-ya[urutan[i]][10])+")";
                    }
                    if(itemtidak.length()>0){
                        itemtidak=itemtidak.substring(2);
                    }
                    tabModeRuangPLABSI.addRow(new Object[]{
                        dataruang.get(urutan[i]).path("NamaRuang").asText(),""+audit[urutan[i]],""+dinilai[urutan[i]][0],""+ya[urutan[i]][0],
                        (dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),""+lengkap[urutan[i]],
                        (auditdinilai[urutan[i]]==0?"-":""+(Math.round(lengkap[urutan[i]]*1000.0/auditdinilai[urutan[i]])/10.0)),itemtidak
                    });
                }
                if(tabModeRuangPLABSI.getRowCount()>0){
                    i=tbPLABSI.getSelectedRow();
                    tabModeRuangPLABSI.addRow(new Object[]{
                        "Total :",tbPLABSI.getValueAt(i,2),tbPLABSI.getValueAt(i,3),tbPLABSI.getValueAt(i,4),tbPLABSI.getValueAt(i,5),tbPLABSI.getValueAt(i,6),tbPLABSI.getValueAt(i,7),""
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

    private void tampilVAP(){
        Valid.tabelKosong(tabModeVAP);
        Valid.tabelKosong(tabModeRuangVAP);
        try{
            bacaRuang();
            myObj = new FileReader("./cache/rekapbundlehaisvap"+ThnCari.getSelectedItem()+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapbundlehaisvap");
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
                    if(list.path("PosisiKepala").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("PosisiKepala").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("PosisiKepala").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("PengkajianSetiapHari").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("PengkajianSetiapHari").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("PengkajianSetiapHari").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("HandHygiene").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("HandHygiene").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("HandHygiene").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("OralHygiene").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("OralHygiene").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("OralHygiene").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SuctionManajemenSekresi").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("SuctionManajemenSekresi").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("SuctionManajemenSekresi").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("ProfilaksisPepticUlcer").asText().equals("Ya")){
                        ya[periode][6]++;
                        ya[periode][0]++;
                        ya[0][6]++;
                        ya[0][0]++;
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("ProfilaksisPepticUlcer").asText().equals("Tidak")){
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("ProfilaksisPepticUlcer").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("DvtProfiklasisi").asText().equals("Ya")){
                        ya[periode][7]++;
                        ya[periode][0]++;
                        ya[0][7]++;
                        ya[0][0]++;
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("DvtProfiklasisi").asText().equals("Tidak")){
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("DvtProfiklasisi").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("PenggunaanApdSesuai").asText().equals("Ya")){
                        ya[periode][8]++;
                        ya[periode][0]++;
                        ya[0][8]++;
                        ya[0][0]++;
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                        adaya=true;
                    }else if(list.path("PenggunaanApdSesuai").asText().equals("Tidak")){
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                        adatidak=true;
                    }else if(list.path("PenggunaanApdSesuai").asText().equals("NA")){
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
                        tabModeVAP.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(ThnCari.getSelectedItem().toString()),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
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
                        tabModeVAP.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+ThnCari.getSelectedItem(),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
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
                tabModeVAP.addRow(new Object[]{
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
        LCount.setText(""+(tabModeVAP.getRowCount()>0?tabModeVAP.getRowCount()-1:0));
    }

    private void tampilRincianVAP(){
        Valid.tabelKosong(tabModeRuangVAP);
        if((ceksukses==false)&&(ScrollRuangVAP.isVisible()==true)){
            namaperiode=tbVAP.getValueAt(tbVAP.getSelectedRow(),0).toString();
            if(namaperiode.equals("Total :")){
                periodeawal=ThnCari.getSelectedItem()+"-01-01 00:00:00";
                periodeakhir=ThnCari.getSelectedItem()+"-12-31 23:59:59";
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
                myObj = new FileReader("./cache/rekapbundlehaisvap"+ThnCari.getSelectedItem()+".iyem");
                root = mapper.readTree(myObj);
                dataaudit = root.path("rekapbundlehaisvap");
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
                            if(list.path("PosisiKepala").asText().equals("Ya")){
                                ya[indeksruang][1]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("PosisiKepala").asText().equals("Tidak")){
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("PengkajianSetiapHari").asText().equals("Ya")){
                                ya[indeksruang][2]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("PengkajianSetiapHari").asText().equals("Tidak")){
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("HandHygiene").asText().equals("Ya")){
                                ya[indeksruang][3]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("HandHygiene").asText().equals("Tidak")){
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("OralHygiene").asText().equals("Ya")){
                                ya[indeksruang][4]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("OralHygiene").asText().equals("Tidak")){
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("SuctionManajemenSekresi").asText().equals("Ya")){
                                ya[indeksruang][5]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("SuctionManajemenSekresi").asText().equals("Tidak")){
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("ProfilaksisPepticUlcer").asText().equals("Ya")){
                                ya[indeksruang][6]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("ProfilaksisPepticUlcer").asText().equals("Tidak")){
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("DvtProfiklasisi").asText().equals("Ya")){
                                ya[indeksruang][7]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("DvtProfiklasisi").asText().equals("Tidak")){
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                                adatidak=true;
                            }
                            if(list.path("PenggunaanApdSesuai").asText().equals("Ya")){
                                ya[indeksruang][8]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][8]++;
                                dinilai[indeksruang][0]++;
                                adaya=true;
                            }else if(list.path("PenggunaanApdSesuai").asText().equals("Tidak")){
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
                        itemtidak=itemtidak+", Posisi Kepala ("+(dinilai[urutan[i]][1]-ya[urutan[i]][1])+")";
                    }
                    if(ya[urutan[i]][2]<dinilai[urutan[i]][2]){
                        itemtidak=itemtidak+", Pengkajian Harian ("+(dinilai[urutan[i]][2]-ya[urutan[i]][2])+")";
                    }
                    if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                        itemtidak=itemtidak+", Hand Hygiene ("+(dinilai[urutan[i]][3]-ya[urutan[i]][3])+")";
                    }
                    if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                        itemtidak=itemtidak+", Oral Hygiene ("+(dinilai[urutan[i]][4]-ya[urutan[i]][4])+")";
                    }
                    if(ya[urutan[i]][5]<dinilai[urutan[i]][5]){
                        itemtidak=itemtidak+", Suction ("+(dinilai[urutan[i]][5]-ya[urutan[i]][5])+")";
                    }
                    if(ya[urutan[i]][6]<dinilai[urutan[i]][6]){
                        itemtidak=itemtidak+", Peptic Ulcer ("+(dinilai[urutan[i]][6]-ya[urutan[i]][6])+")";
                    }
                    if(ya[urutan[i]][7]<dinilai[urutan[i]][7]){
                        itemtidak=itemtidak+", DVT ("+(dinilai[urutan[i]][7]-ya[urutan[i]][7])+")";
                    }
                    if(ya[urutan[i]][8]<dinilai[urutan[i]][8]){
                        itemtidak=itemtidak+", APD Sesuai ("+(dinilai[urutan[i]][8]-ya[urutan[i]][8])+")";
                    }
                    if(itemtidak.length()>0){
                        itemtidak=itemtidak.substring(2);
                    }
                    tabModeRuangVAP.addRow(new Object[]{
                        dataruang.get(urutan[i]).path("NamaRuang").asText(),""+audit[urutan[i]],""+dinilai[urutan[i]][0],""+ya[urutan[i]][0],
                        (dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),""+lengkap[urutan[i]],
                        (auditdinilai[urutan[i]]==0?"-":""+(Math.round(lengkap[urutan[i]]*1000.0/auditdinilai[urutan[i]])/10.0)),itemtidak
                    });
                }
                if(tabModeRuangVAP.getRowCount()>0){
                    i=tbVAP.getSelectedRow();
                    tabModeRuangVAP.addRow(new Object[]{
                        "Total :",tbVAP.getValueAt(i,2),tbVAP.getValueAt(i,3),tbVAP.getValueAt(i,4),tbVAP.getValueAt(i,5),tbVAP.getValueAt(i,6),tbVAP.getValueAt(i,7),""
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

    private void isMenuIADP(){
        if(ChkAccorIADP.isSelected()==true){
            ChkAccorIADP.setVisible(false);
            PanelAccorIADP.setPreferredSize(new Dimension(590,HEIGHT));
            TabRincian.setVisible(true);
            ChkAccorIADP.setVisible(true);
        }else if(ChkAccorIADP.isSelected()==false){
            ChkAccorIADP.setVisible(false);
            PanelAccorIADP.setPreferredSize(new Dimension(15,HEIGHT));
            TabRincian.setVisible(false);
            Valid.tabelKosong(tabModeJabatan);
            Valid.tabelKosong(tabModeDepartemen);
            Valid.tabelKosong(tabModePetugas);
            ChkAccorIADP.setVisible(true);
        }
    }

    private void isMenuIDO(){
        if(ChkAccorIDO.isSelected()==true){
            ChkAccorIDO.setVisible(false);
            PanelAccorIDO.setPreferredSize(new Dimension(590,HEIGHT));
            ScrollRuangIDO.setVisible(true);
            ChkAccorIDO.setVisible(true);
        }else if(ChkAccorIDO.isSelected()==false){
            ChkAccorIDO.setVisible(false);
            PanelAccorIDO.setPreferredSize(new Dimension(15,HEIGHT));
            ScrollRuangIDO.setVisible(false);
            Valid.tabelKosong(tabModeRuangIDO);
            ChkAccorIDO.setVisible(true);
        }
    }

    private void isMenuISK(){
        if(ChkAccorISK.isSelected()==true){
            ChkAccorISK.setVisible(false);
            PanelAccorISK.setPreferredSize(new Dimension(590,HEIGHT));
            ScrollRuangISK.setVisible(true);
            ChkAccorISK.setVisible(true);
        }else if(ChkAccorISK.isSelected()==false){
            ChkAccorISK.setVisible(false);
            PanelAccorISK.setPreferredSize(new Dimension(15,HEIGHT));
            ScrollRuangISK.setVisible(false);
            Valid.tabelKosong(tabModeRuangISK);
            ChkAccorISK.setVisible(true);
        }
    }

    private void isMenuPLABSI(){
        if(ChkAccorPLABSI.isSelected()==true){
            ChkAccorPLABSI.setVisible(false);
            PanelAccorPLABSI.setPreferredSize(new Dimension(590,HEIGHT));
            ScrollRuangPLABSI.setVisible(true);
            ChkAccorPLABSI.setVisible(true);
        }else if(ChkAccorPLABSI.isSelected()==false){
            ChkAccorPLABSI.setVisible(false);
            PanelAccorPLABSI.setPreferredSize(new Dimension(15,HEIGHT));
            ScrollRuangPLABSI.setVisible(false);
            Valid.tabelKosong(tabModeRuangPLABSI);
            ChkAccorPLABSI.setVisible(true);
        }
    }

    private void isMenuVAP(){
        if(ChkAccorVAP.isSelected()==true){
            ChkAccorVAP.setVisible(false);
            PanelAccorVAP.setPreferredSize(new Dimension(590,HEIGHT));
            ScrollRuangVAP.setVisible(true);
            ChkAccorVAP.setVisible(true);
        }else if(ChkAccorVAP.isSelected()==false){
            ChkAccorVAP.setVisible(false);
            PanelAccorVAP.setPreferredSize(new Dimension(15,HEIGHT));
            ScrollRuangVAP.setVisible(false);
            Valid.tabelKosong(tabModeRuangVAP);
            ChkAccorVAP.setVisible(true);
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
