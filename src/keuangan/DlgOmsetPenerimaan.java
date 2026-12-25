/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgLhtBiaya.java
 *
 * Created on 12 Jul 10, 16:21:34
 */

package keuangan;

import fungsi.WarnaTable;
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
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

/**
 *
 * @author perpustakaan
 */
public final class DlgOmsetPenerimaan extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabMode2,tabMode3,tabMode4,tabMode5,tabMode6,tabMode7,tabMode8,tabMode9,tabMode10,tabMode11;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private double rawatjalan=0,rawatinap=0,jualbebas=0,pemasukanlain=0,deposit=0,bayarpiutang=0,bayarpiutanguang=0,bayarpiutangjasa=0,labkesling=0,jualtoko=0,bayarpiutangtoko=0;

    /** Creates new form DlgLhtBiaya
     * @param parent
     * @param modal */
    public DlgOmsetPenerimaan(java.awt.Frame parent, boolean modal) {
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
        setSize(885,674);

        tabMode=new DefaultTableModel(null,new Object[]{"Tanggal","No.Nota","No.Rawat","No.RM","Nama Pasien","Akun Bayar","Pembayaran"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
              Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Double.class, 
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbRawatJalan.setModel(tabMode);
        tbRawatJalan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRawatJalan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 7; i++) {
            TableColumn column = tbRawatJalan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(103);
            }else if(i==2){
                column.setPreferredWidth(103);
            }else if(i==3){
                column.setPreferredWidth(80);
            }else if(i==4){
                column.setPreferredWidth(180);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if(i==6){
                column.setPreferredWidth(100);
            }
        }
        tbRawatJalan.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode2=new DefaultTableModel(null,new Object[]{"Tanggal","No.Nota","No.Rawat","No.RM","Nama Pasien","Akun Bayar","Pembayaran"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
              Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Double.class, 
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbRawatInap.setModel(tabMode2);
        tbRawatInap.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRawatInap.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 7; i++) {
            TableColumn column = tbRawatInap.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(103);
            }else if(i==2){
                column.setPreferredWidth(103);
            }else if(i==3){
                column.setPreferredWidth(80);
            }else if(i==4){
                column.setPreferredWidth(180);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if(i==6){
                column.setPreferredWidth(100);
            }
        }
        tbRawatInap.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode3=new DefaultTableModel(null,new Object[]{"Tanggal","No.Nota","Jenis Harga","No.RM","Nama Pasien","Akun Bayar","Pembayaran"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
              Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Double.class, 
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbPenjualanBebas.setModel(tabMode3);
        tbPenjualanBebas.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPenjualanBebas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 7; i++) {
            TableColumn column = tbPenjualanBebas.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(103);
            }else if(i==2){
                column.setPreferredWidth(103);
            }else if(i==3){
                column.setPreferredWidth(80);
            }else if(i==4){
                column.setPreferredWidth(180);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if(i==6){
                column.setPreferredWidth(100);
            }
        }
        tbPenjualanBebas.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode4=new DefaultTableModel(null,new Object[]{"Tanggal","Nomor","Terima Dari","Keperluan","Kategori","Pemasukan"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
              Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Double.class, 
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbPemasukanLain.setModel(tabMode4);
        tbPemasukanLain.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPemasukanLain.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 6; i++) {
            TableColumn column = tbPemasukanLain.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(103);
            }else if(i==2){
                column.setPreferredWidth(168);
            }else if(i==3){
                column.setPreferredWidth(190);
            }else if(i==4){
                column.setPreferredWidth(205);
            }else if(i==5){
                column.setPreferredWidth(100);
            }
        }
        tbPemasukanLain.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode5=new DefaultTableModel(null,new Object[]{"Tanggal","No.Deposit","No.Rawat","No.RM","Nama Pasien","Akun Bayar","Deposit"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
              Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Double.class, 
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbDeposit.setModel(tabMode5);
        tbDeposit.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbDeposit.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 7; i++) {
            TableColumn column = tbDeposit.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(103);
            }else if(i==2){
                column.setPreferredWidth(103);
            }else if(i==3){
                column.setPreferredWidth(80);
            }else if(i==4){
                column.setPreferredWidth(176);
            }else if(i==5){
                column.setPreferredWidth(204);
            }else if(i==6){
                column.setPreferredWidth(100);
            }
        }
        tbDeposit.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode6=new DefaultTableModel(null,new Object[]{"Tanggal","No.Tagihan","No.RM","Nama Pasien","Akun Bayar","Akun Piutang","Pembayaran"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
              Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Double.class, 
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbPiutangPasienDibayar.setModel(tabMode6);
        tbPiutangPasienDibayar.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPiutangPasienDibayar.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 7; i++) {
            TableColumn column = tbPiutangPasienDibayar.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(103);
            }else if(i==2){
                column.setPreferredWidth(80);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(166);
            }else if(i==5){
                column.setPreferredWidth(167);
            }else if(i==6){
                column.setPreferredWidth(100);
            }
        }
        tbPiutangPasienDibayar.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode7=new DefaultTableModel(null,new Object[]{"Tanggal","No.Tagihan","Kode","Peminjam","Akun Bayar","Pembayaran"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
              Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Double.class 
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbPiutangUangDibayar.setModel(tabMode7);
        tbPiutangUangDibayar.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPiutangUangDibayar.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 6; i++) {
            TableColumn column = tbPiutangUangDibayar.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(103);
            }else if(i==2){
                column.setPreferredWidth(80);
            }else if(i==3){
                column.setPreferredWidth(210);
            }else if(i==4){
                column.setPreferredWidth(180);
            }else if(i==5){
                column.setPreferredWidth(100);
            }
        }
        tbPiutangUangDibayar.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode8=new DefaultTableModel(null,new Object[]{"Tanggal","No.Tagihan","Kode","Instansi/Perusahaan","Akun Bayar","Pembayaran"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
              Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Double.class 
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbPiutangJasaDibayar.setModel(tabMode8);
        tbPiutangJasaDibayar.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPiutangJasaDibayar.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 6; i++) {
            TableColumn column = tbPiutangJasaDibayar.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(103);
            }else if(i==2){
                column.setPreferredWidth(80);
            }else if(i==3){
                column.setPreferredWidth(210);
            }else if(i==4){
                column.setPreferredWidth(180);
            }else if(i==5){
                column.setPreferredWidth(100);
            }
        }
        tbPiutangJasaDibayar.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode9=new DefaultTableModel(null,new Object[]{"Tanggal","No.Bayar/Nota","No.Permintaan","No.Pelanggan","Nama Pelanggan","Akun Bayar","Pembayaran"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
              Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Double.class 
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbLabKesehatanLingkungan.setModel(tabMode9);
        tbLabKesehatanLingkungan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbLabKesehatanLingkungan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 7; i++) {
            TableColumn column = tbLabKesehatanLingkungan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(103);
            }else if(i==2){
                column.setPreferredWidth(103);
            }else if(i==3){
                column.setPreferredWidth(80);
            }else if(i==4){
                column.setPreferredWidth(210);
            }else if(i==5){
                column.setPreferredWidth(180);
            }else if(i==6){
                column.setPreferredWidth(100);
            }
        }
        tbLabKesehatanLingkungan.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode10=new DefaultTableModel(null,new Object[]{"Tanggal","No.Nota","Jenis Jual","No.Member","Nama Member","Akun Bayar","Pembayaran"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
              Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Double.class, 
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbPenjualanToko.setModel(tabMode10);
        tbPenjualanToko.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPenjualanToko.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 7; i++) {
            TableColumn column = tbPenjualanToko.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(103);
            }else if(i==2){
                column.setPreferredWidth(103);
            }else if(i==3){
                column.setPreferredWidth(80);
            }else if(i==4){
                column.setPreferredWidth(180);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if(i==6){
                column.setPreferredWidth(100);
            }
        }
        tbPenjualanToko.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode11=new DefaultTableModel(null,new Object[]{"Tanggal","No.Tagihan","No.Member","Nama Member","Akun Bayar","Pembayaran"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
              Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Double.class, 
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbPiutangTokoDibayar.setModel(tabMode11);
        tbPiutangTokoDibayar.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPiutangTokoDibayar.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 6; i++) {
            TableColumn column = tbPiutangTokoDibayar.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(103);
            }else if(i==2){
                column.setPreferredWidth(80);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(166);
            }else if(i==5){
                column.setPreferredWidth(100);
            }
        }
        tbPiutangTokoDibayar.setDefaultRenderer(Object.class, new WarnaTable());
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
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        BtnCari = new widget.Button();
        jLabel16 = new javax.swing.JLabel();
        LCountTotal = new javax.swing.JLabel();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel10 = new javax.swing.JLabel();
        LCountRawatJalan = new javax.swing.JLabel();
        LCountRawatInap = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        LCountJualBebas = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        LCountPemasukanLain = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        LCountDeposit = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        LCountPiutangDibayar = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        LCountPiutangUang = new javax.swing.JLabel();
        LCountPiutangJasa = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        LCountKesehatanLingkungan = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        LCountJualToko = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        LCountPiutangTokoDibayar = new javax.swing.JLabel();
        TabRawat = new widget.TabPane();
        Scroll = new widget.ScrollPane();
        tbRawatJalan = new widget.Table();
        Scroll2 = new widget.ScrollPane();
        tbRawatInap = new widget.Table();
        Scroll3 = new widget.ScrollPane();
        tbPenjualanBebas = new widget.Table();
        Scroll4 = new widget.ScrollPane();
        tbPemasukanLain = new widget.Table();
        Scroll7 = new widget.ScrollPane();
        tbDeposit = new widget.Table();
        Scroll8 = new widget.ScrollPane();
        tbPiutangPasienDibayar = new widget.Table();
        Scroll9 = new widget.ScrollPane();
        tbPiutangUangDibayar = new widget.Table();
        Scroll10 = new widget.ScrollPane();
        tbPiutangJasaDibayar = new widget.Table();
        Scroll11 = new widget.ScrollPane();
        tbLabKesehatanLingkungan = new widget.Table();
        Scroll12 = new widget.ScrollPane();
        tbPenjualanToko = new widget.Table();
        Scroll13 = new widget.ScrollPane();
        tbPiutangTokoDibayar = new widget.Table();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Penerimaan/Omset/Kas Masuk ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 160));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tanggal :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass8.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "05-12-2025" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass8.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass8.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "05-12-2025" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass8.add(DTPCari2);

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
        panelGlass8.add(BtnCari);

        jLabel16.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(50, 50, 50));
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel16.setText("Total Penerimaan :");
        jLabel16.setName("jLabel16"); // NOI18N
        jLabel16.setPreferredSize(new java.awt.Dimension(100, 23));
        panelGlass8.add(jLabel16);

        LCountTotal.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        LCountTotal.setForeground(new java.awt.Color(50, 50, 50));
        LCountTotal.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCountTotal.setText("0");
        LCountTotal.setName("LCountTotal"); // NOI18N
        LCountTotal.setPreferredSize(new java.awt.Dimension(180, 23));
        panelGlass8.add(LCountTotal);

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
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 104));
        panelGlass9.setLayout(null);

        jLabel10.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(50, 50, 50));
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel10.setText("Rawat Jalan :");
        jLabel10.setName("jLabel10"); // NOI18N
        jLabel10.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel10);
        jLabel10.setBounds(0, 10, 120, 23);

        LCountRawatJalan.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        LCountRawatJalan.setForeground(new java.awt.Color(50, 50, 50));
        LCountRawatJalan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCountRawatJalan.setText("0");
        LCountRawatJalan.setName("LCountRawatJalan"); // NOI18N
        LCountRawatJalan.setPreferredSize(new java.awt.Dimension(180, 23));
        panelGlass9.add(LCountRawatJalan);
        LCountRawatJalan.setBounds(124, 10, 110, 23);

        LCountRawatInap.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        LCountRawatInap.setForeground(new java.awt.Color(50, 50, 50));
        LCountRawatInap.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCountRawatInap.setText("0");
        LCountRawatInap.setName("LCountRawatInap"); // NOI18N
        LCountRawatInap.setPreferredSize(new java.awt.Dimension(180, 23));
        panelGlass9.add(LCountRawatInap);
        LCountRawatInap.setBounds(318, 10, 110, 23);

        jLabel11.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(50, 50, 50));
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel11.setText("Rawat Inap :");
        jLabel11.setName("jLabel11"); // NOI18N
        jLabel11.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel11);
        jLabel11.setBounds(234, 10, 80, 23);

        jLabel12.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(50, 50, 50));
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel12.setText("Penjualan Bebas :");
        jLabel12.setName("jLabel12"); // NOI18N
        jLabel12.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel12);
        jLabel12.setBounds(430, 10, 100, 23);

        LCountJualBebas.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        LCountJualBebas.setForeground(new java.awt.Color(50, 50, 50));
        LCountJualBebas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCountJualBebas.setText("0");
        LCountJualBebas.setName("LCountJualBebas"); // NOI18N
        LCountJualBebas.setPreferredSize(new java.awt.Dimension(180, 23));
        panelGlass9.add(LCountJualBebas);
        LCountJualBebas.setBounds(534, 10, 110, 23);

        jLabel13.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(50, 50, 50));
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel13.setText("Pemasukan Lain-lain :");
        jLabel13.setName("jLabel13"); // NOI18N
        jLabel13.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel13);
        jLabel13.setBounds(0, 40, 120, 23);

        LCountPemasukanLain.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        LCountPemasukanLain.setForeground(new java.awt.Color(50, 50, 50));
        LCountPemasukanLain.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCountPemasukanLain.setText("0");
        LCountPemasukanLain.setName("LCountPemasukanLain"); // NOI18N
        LCountPemasukanLain.setPreferredSize(new java.awt.Dimension(180, 23));
        panelGlass9.add(LCountPemasukanLain);
        LCountPemasukanLain.setBounds(124, 40, 110, 23);

        jLabel14.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(50, 50, 50));
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel14.setText("Deposit :");
        jLabel14.setName("jLabel14"); // NOI18N
        jLabel14.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel14);
        jLabel14.setBounds(234, 40, 80, 23);

        LCountDeposit.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        LCountDeposit.setForeground(new java.awt.Color(50, 50, 50));
        LCountDeposit.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCountDeposit.setText("0");
        LCountDeposit.setName("LCountDeposit"); // NOI18N
        LCountDeposit.setPreferredSize(new java.awt.Dimension(180, 23));
        panelGlass9.add(LCountDeposit);
        LCountDeposit.setBounds(318, 40, 110, 23);

        jLabel15.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(50, 50, 50));
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel15.setText("Piutang Pasien :");
        jLabel15.setName("jLabel15"); // NOI18N
        jLabel15.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel15);
        jLabel15.setBounds(430, 40, 100, 23);

        LCountPiutangDibayar.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        LCountPiutangDibayar.setForeground(new java.awt.Color(50, 50, 50));
        LCountPiutangDibayar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCountPiutangDibayar.setText("0");
        LCountPiutangDibayar.setName("LCountPiutangDibayar"); // NOI18N
        LCountPiutangDibayar.setPreferredSize(new java.awt.Dimension(180, 23));
        panelGlass9.add(LCountPiutangDibayar);
        LCountPiutangDibayar.setBounds(534, 40, 110, 23);

        jLabel17.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(50, 50, 50));
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel17.setText("Piutang Uang :");
        jLabel17.setName("jLabel17"); // NOI18N
        jLabel17.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel17);
        jLabel17.setBounds(0, 70, 120, 23);

        jLabel18.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(50, 50, 50));
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel18.setText("Piutang Jasa :");
        jLabel18.setName("jLabel18"); // NOI18N
        jLabel18.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel18);
        jLabel18.setBounds(234, 70, 80, 23);

        LCountPiutangUang.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        LCountPiutangUang.setForeground(new java.awt.Color(50, 50, 50));
        LCountPiutangUang.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCountPiutangUang.setText("0");
        LCountPiutangUang.setName("LCountPiutangUang"); // NOI18N
        LCountPiutangUang.setPreferredSize(new java.awt.Dimension(180, 23));
        panelGlass9.add(LCountPiutangUang);
        LCountPiutangUang.setBounds(124, 70, 110, 23);

        LCountPiutangJasa.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        LCountPiutangJasa.setForeground(new java.awt.Color(50, 50, 50));
        LCountPiutangJasa.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCountPiutangJasa.setText("0");
        LCountPiutangJasa.setName("LCountPiutangJasa"); // NOI18N
        LCountPiutangJasa.setPreferredSize(new java.awt.Dimension(180, 23));
        panelGlass9.add(LCountPiutangJasa);
        LCountPiutangJasa.setBounds(318, 70, 110, 23);

        jLabel20.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(50, 50, 50));
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel20.setText("Lab Kesling :");
        jLabel20.setName("jLabel20"); // NOI18N
        jLabel20.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel20);
        jLabel20.setBounds(430, 70, 100, 23);

        LCountKesehatanLingkungan.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        LCountKesehatanLingkungan.setForeground(new java.awt.Color(50, 50, 50));
        LCountKesehatanLingkungan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCountKesehatanLingkungan.setText("0");
        LCountKesehatanLingkungan.setName("LCountKesehatanLingkungan"); // NOI18N
        LCountKesehatanLingkungan.setPreferredSize(new java.awt.Dimension(180, 23));
        panelGlass9.add(LCountKesehatanLingkungan);
        LCountKesehatanLingkungan.setBounds(534, 70, 110, 23);

        jLabel22.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(50, 50, 50));
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel22.setText("Penjualan Toko :");
        jLabel22.setName("jLabel22"); // NOI18N
        jLabel22.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel22);
        jLabel22.setBounds(647, 10, 100, 23);

        LCountJualToko.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        LCountJualToko.setForeground(new java.awt.Color(50, 50, 50));
        LCountJualToko.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCountJualToko.setText("0");
        LCountJualToko.setName("LCountJualToko"); // NOI18N
        LCountJualToko.setPreferredSize(new java.awt.Dimension(180, 23));
        panelGlass9.add(LCountJualToko);
        LCountJualToko.setBounds(751, 10, 110, 23);

        jLabel23.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(50, 50, 50));
        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel23.setText("Piutang Toko :");
        jLabel23.setName("jLabel23"); // NOI18N
        jLabel23.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel23);
        jLabel23.setBounds(647, 40, 100, 23);

        LCountPiutangTokoDibayar.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        LCountPiutangTokoDibayar.setForeground(new java.awt.Color(50, 50, 50));
        LCountPiutangTokoDibayar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCountPiutangTokoDibayar.setText("0");
        LCountPiutangTokoDibayar.setName("LCountPiutangTokoDibayar"); // NOI18N
        LCountPiutangTokoDibayar.setPreferredSize(new java.awt.Dimension(180, 23));
        panelGlass9.add(LCountPiutangTokoDibayar);
        LCountPiutangTokoDibayar.setBounds(751, 40, 110, 23);

        jPanel3.add(panelGlass9, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        TabRawat.setBackground(new java.awt.Color(255, 255, 254));
        TabRawat.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        TabRawat.setForeground(new java.awt.Color(50, 50, 50));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N

        Scroll.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbRawatJalan.setName("tbRawatJalan"); // NOI18N
        Scroll.setViewportView(tbRawatJalan);

        TabRawat.addTab("Rawat Jalan", Scroll);

        Scroll2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll2.setName("Scroll2"); // NOI18N
        Scroll2.setOpaque(true);

        tbRawatInap.setName("tbRawatInap"); // NOI18N
        Scroll2.setViewportView(tbRawatInap);

        TabRawat.addTab("Rawat Inap", Scroll2);

        Scroll3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll3.setName("Scroll3"); // NOI18N
        Scroll3.setOpaque(true);

        tbPenjualanBebas.setName("tbPenjualanBebas"); // NOI18N
        Scroll3.setViewportView(tbPenjualanBebas);

        TabRawat.addTab("Penjualan Bebas", Scroll3);

        Scroll4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll4.setName("Scroll4"); // NOI18N
        Scroll4.setOpaque(true);

        tbPemasukanLain.setName("tbPemasukanLain"); // NOI18N
        Scroll4.setViewportView(tbPemasukanLain);

        TabRawat.addTab("Pemasukan Lain-lain", Scroll4);

        Scroll7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll7.setName("Scroll7"); // NOI18N
        Scroll7.setOpaque(true);

        tbDeposit.setName("tbDeposit"); // NOI18N
        Scroll7.setViewportView(tbDeposit);

        TabRawat.addTab("Deposit", Scroll7);

        Scroll8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll8.setName("Scroll8"); // NOI18N
        Scroll8.setOpaque(true);

        tbPiutangPasienDibayar.setName("tbPiutangPasienDibayar"); // NOI18N
        Scroll8.setViewportView(tbPiutangPasienDibayar);

        TabRawat.addTab("Piutang Pasien Dibayar", Scroll8);

        Scroll9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll9.setName("Scroll9"); // NOI18N
        Scroll9.setOpaque(true);

        tbPiutangUangDibayar.setName("tbPiutangUangDibayar"); // NOI18N
        Scroll9.setViewportView(tbPiutangUangDibayar);

        TabRawat.addTab("Piutang Peminjaman Uang Dibayar", Scroll9);

        Scroll10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll10.setName("Scroll10"); // NOI18N
        Scroll10.setOpaque(true);

        tbPiutangJasaDibayar.setName("tbPiutangJasaDibayar"); // NOI18N
        Scroll10.setViewportView(tbPiutangJasaDibayar);

        TabRawat.addTab("Piutang Jasa Perusahaan Dibayar", Scroll10);

        Scroll11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll11.setName("Scroll11"); // NOI18N
        Scroll11.setOpaque(true);

        tbLabKesehatanLingkungan.setName("tbLabKesehatanLingkungan"); // NOI18N
        Scroll11.setViewportView(tbLabKesehatanLingkungan);

        TabRawat.addTab("Lab Kesehatan Lingkungan", Scroll11);

        Scroll12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll12.setName("Scroll12"); // NOI18N
        Scroll12.setOpaque(true);

        tbPenjualanToko.setName("tbPenjualanToko"); // NOI18N
        Scroll12.setViewportView(tbPenjualanToko);

        TabRawat.addTab("Penjualan Toko", Scroll12);

        Scroll13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll13.setName("Scroll13"); // NOI18N
        Scroll13.setOpaque(true);

        tbPiutangTokoDibayar.setName("tbPiutangTokoDibayar"); // NOI18N
        Scroll13.setViewportView(tbPiutangTokoDibayar);

        TabRawat.addTab("Piutang Toko Dibayar", Scroll13);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, DTPCari2, BtnPrint);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnPrint,DTPCari2);}
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnPrint, BtnKeluar);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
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
            StringBuilder htmlContent;

            String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)","Laporan 5 (Jasper)"},"Laporan 1 (HTML)");
            if(pilihan==null){
                pilihan="";
            }
            switch (pilihan) {
                case "Laporan 1 (HTML)":
                    htmlContent = new StringBuilder();
                    if(tabMode.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Pembayaran Pasien Rawat Jalan</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRawatJalan.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode2.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Pembayaran Pasien Rawat Inap</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode2.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRawatInap.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode3.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Penjualan Bebas</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Harga</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode3.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPenjualanBebas.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode4.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='6'><b>Penerimaan Pemasukan Lain-lain</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nomor</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Terima Dari</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keperluan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kategori</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemasukan</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode4.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPemasukanLain.getValueAt(i,5).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode5.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Deposit Pasien</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Deposit</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Deposit</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode5.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbDeposit.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode6.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Pembayaran Piutang</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Tagihan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Piutang</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode6.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPiutangPasienDibayar.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode7.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='6'><b>Penerimaan Pembayaran Piutang Peminjaman Uang</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Tagihan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Peminjam</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode7.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPiutangUangDibayar.getValueAt(i,5).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode8.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='6'><b>Penerimaan Pembayaran Piutang Jasa Perusahaan</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Tagihan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Instansi/Perusahaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode8.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPiutangJasaDibayar.getValueAt(i,5).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode9.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Pembayaran Laborat Kesehatan Lingkungan</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Bayar/Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode9.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbLabKesehatanLingkungan.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode10.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Penjualan Toko</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Jual</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Member</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Member</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode10.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPenjualanToko.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode11.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='6'><b>Penerimaan Pembayaran Piutang Toko</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Tagihan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Member</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Member</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode11.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPiutangTokoDibayar.getValueAt(i,5).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    LoadHTML.setText(
                        "<html>"+
                           htmlContent.toString()+
                        "</html>"
                    );
                    htmlContent=null;

                    f = new File("OmsetPenerimaan.html");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>OMSET PENERIMAAN<br><br></font>"+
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
                    if(tabMode.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Pembayaran Pasien Rawat Jalan</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRawatJalan.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode2.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Pembayaran Pasien Rawat Inap</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode2.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRawatInap.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode3.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Penjualan Bebas</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Harga</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode3.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPenjualanBebas.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode4.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='6'><b>Penerimaan Pemasukan Lain-lain</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nomor</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Terima Dari</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keperluan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kategori</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemasukan</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode4.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPemasukanLain.getValueAt(i,5).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode5.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Deposit Pasien</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Deposit</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Deposit</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode5.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbDeposit.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode6.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Pembayaran Piutang</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Tagihan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Piutang</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode6.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPiutangPasienDibayar.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode7.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='6'><b>Penerimaan Pembayaran Piutang Peminjaman Uang</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Tagihan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Peminjam</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode7.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPiutangUangDibayar.getValueAt(i,5).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode8.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='6'><b>Penerimaan Pembayaran Piutang Jasa Perusahaan</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Tagihan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Instansi/Perusahaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode8.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPiutangJasaDibayar.getValueAt(i,5).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode9.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Pembayaran Laborat Kesehatan Lingkungan</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Bayar/Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode9.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbLabKesehatanLingkungan.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode10.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Penjualan Toko</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Jual</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Member</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Member</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode10.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPenjualanToko.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode11.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='6'><b>Penerimaan Pembayaran Piutang Toko</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Tagihan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Member</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Member</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode11.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPiutangTokoDibayar.getValueAt(i,5).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    LoadHTML.setText(
                        "<html>"+
                           htmlContent.toString()+
                        "</html>"
                    );
                    htmlContent=null;

                    f = new File("OmsetPenerimaan.wps");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>OMSET PENERIMAAN<br><br></font>"+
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
                    if(tabMode.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Pembayaran Pasien Rawat Jalan</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatJalan.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRawatJalan.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode2.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Pembayaran Pasien Rawat Inap</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode2.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbRawatInap.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRawatInap.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode3.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Penjualan Bebas</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Harga</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode3.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanBebas.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPenjualanBebas.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode4.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='6'><b>Penerimaan Pemasukan Lain-lain</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nomor</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Terima Dari</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keperluan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kategori</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemasukan</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode4.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPemasukanLain.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPemasukanLain.getValueAt(i,5).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode5.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Deposit Pasien</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Deposit</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Deposit</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode5.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDeposit.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbDeposit.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode6.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Pembayaran Piutang</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Tagihan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Piutang</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode6.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangPasienDibayar.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPiutangPasienDibayar.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode7.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='6'><b>Penerimaan Pembayaran Piutang Peminjaman Uang</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Tagihan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Peminjam</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode7.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangUangDibayar.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPiutangUangDibayar.getValueAt(i,5).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode8.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='6'><b>Penerimaan Pembayaran Piutang Jasa Perusahaan</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Tagihan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Instansi/Perusahaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode8.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangJasaDibayar.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPiutangJasaDibayar.getValueAt(i,5).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode9.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Pembayaran Laborat Kesehatan Lingkungan</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Bayar/Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode9.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbLabKesehatanLingkungan.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbLabKesehatanLingkungan.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode10.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='7'><b>Penerimaan Penjualan Toko</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Jual</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Member</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Member</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode10.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPenjualanToko.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPenjualanToko.getValueAt(i,6).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    if(tabMode11.getRowCount()!=0){
                        htmlContent.append("<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'><td colspan='6'><b>Penerimaan Pembayaran Piutang Toko</b></td></tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Tagihan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Member</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Member</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Akun Bayar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pembayaran</b></td>").
                                        append("</tr>");
                        for (int i = 0; i < tabMode11.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPiutangTokoDibayar.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbPiutangTokoDibayar.getValueAt(i,5).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("</table><br>");
                    }
                    LoadHTML.setText(
                        "<html>"+
                           htmlContent.toString()+
                        "</html>"
                    );
                    htmlContent=null;

                    f = new File("OmsetPenerimaan.xls");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>OMSET PENERIMAAN<br><br></font>"+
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
                    if(tabMode.getRowCount()!=0){
                        htmlContent.append("\"Penerimaan Pembayaran Pasien Rawat Jalan\"\n");
                        htmlContent.append("\"Tanggal\";\"No.Nota\";\"No.Rawat\";\"No.RM\";\"Nama Pasien\";\"Akun Bayar\";\"Pembayaran\"\n");
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbRawatJalan.getValueAt(i,0).toString()).append("\";\"").append(tbRawatJalan.getValueAt(i,1).toString()).append("\";\"").append(tbRawatJalan.getValueAt(i,2).toString()).append("\";\"").append(tbRawatJalan.getValueAt(i,3).toString()).append("\";\"").append(tbRawatJalan.getValueAt(i,4).toString()).append("\";\"").append(tbRawatJalan.getValueAt(i,5).toString()).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbRawatJalan.getValueAt(i,6).toString()))).append("\"\n");
                        }
                        htmlContent.append("\n");
                    }
                    if(tabMode2.getRowCount()!=0){
                        htmlContent.append("\"Penerimaan Pembayaran Pasien Rawat Inap\"\n");
                        htmlContent.append("\"Tanggal\";\"No.Nota\";\"No.Rawat\";\"No.RM\";\"Nama Pasien\";\"Akun Bayar\";\"Pembayaran\"\n");
                        for (int i = 0; i < tabMode2.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbRawatInap.getValueAt(i,0).toString()).append("\";\"").append(tbRawatInap.getValueAt(i,1).toString()).append("\";\"").append(tbRawatInap.getValueAt(i,2).toString()).append("\";\"").append(tbRawatInap.getValueAt(i,3).toString()).append("\";\"").append(tbRawatInap.getValueAt(i,4).toString()).append("\";\"").append(tbRawatInap.getValueAt(i,5).toString()).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbRawatInap.getValueAt(i,6).toString()))).append("\"\n");
                        }
                        htmlContent.append("\n");
                    }
                    if(tabMode3.getRowCount()!=0){
                        htmlContent.append("\"Penerimaan Penjualan Bebas\"\n");
                        htmlContent.append("\"Tanggal\";\"No.Nota\";\"Jenis Harga\";\"No.RM\";\"Nama Pasien\";\"Akun Bayar\";\"Pembayaran\"\n");
                        for (int i = 0; i < tabMode3.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbPenjualanBebas.getValueAt(i,0).toString()).append("\";\"").append(tbPenjualanBebas.getValueAt(i,1).toString()).append("\";\"").append(tbPenjualanBebas.getValueAt(i,2).toString()).append("\";\"").append(tbPenjualanBebas.getValueAt(i,3).toString()).append("\";\"").append(tbPenjualanBebas.getValueAt(i,4).toString()).append("\";\"").append(tbPenjualanBebas.getValueAt(i,5).toString()).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbPenjualanBebas.getValueAt(i,6).toString()))).append("\"\n");
                        }
                        htmlContent.append("\n");
                    }
                    if(tabMode4.getRowCount()!=0){
                        htmlContent.append("\"Penerimaan Pemasukan Lain-lain\"\n");
                        htmlContent.append("\"Tanggal\";\"Nomor\";\"Terima Dari\";\"Keperluan\";\"Kategori\";\"Pemasukan\"\n");
                        for (int i = 0; i < tabMode4.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbPemasukanLain.getValueAt(i,0).toString()).append("\";\"").append(tbPemasukanLain.getValueAt(i,1).toString()).append("\";\"").append(tbPemasukanLain.getValueAt(i,2).toString()).append("\";\"").append(tbPemasukanLain.getValueAt(i,3).toString()).append("\";\"").append(tbPemasukanLain.getValueAt(i,4).toString()).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbPemasukanLain.getValueAt(i,5).toString()))).append("\"\n");
                        }
                        htmlContent.append("\n");
                    }
                    if(tabMode5.getRowCount()!=0){
                        htmlContent.append("\"Penerimaan Deposit Pasien\"\n");
                        htmlContent.append("\"Tanggal\";\"No.Deposit\";\"No.Rawat\";\"No.RM\";\"Nama Pasien\";\"Akun Bayar\";\"Deposit\"\n");
                        for (int i = 0; i < tabMode5.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbDeposit.getValueAt(i,0).toString()).append("\";\"").append(tbDeposit.getValueAt(i,1).toString()).append("\";\"").append(tbDeposit.getValueAt(i,2).toString()).append("\";\"").append(tbDeposit.getValueAt(i,3).toString()).append("\";\"").append(tbDeposit.getValueAt(i,4).toString()).append("\";\"").append(tbDeposit.getValueAt(i,5).toString()).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbDeposit.getValueAt(i,6).toString()))).append("\"\n");
                        }
                        htmlContent.append("\n");
                    }
                    if(tabMode6.getRowCount()!=0){
                        htmlContent.append("\"Penerimaan Pembayaran Piutang\"\n");
                        htmlContent.append("\"Tanggal\";\"No.Tagihan\";\"No.RM\";\"Nama Pasien\";\"Akun Bayar\";\"Akun Piutang\";\"Pembayaran\"\n");
                        for (int i = 0; i < tabMode6.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbPiutangPasienDibayar.getValueAt(i,0).toString()).append("\";\"").append(tbPiutangPasienDibayar.getValueAt(i,1).toString()).append("\";\"").append(tbPiutangPasienDibayar.getValueAt(i,2).toString()).append("\";\"").append(tbPiutangPasienDibayar.getValueAt(i,3).toString()).append("\";\"").append(tbPiutangPasienDibayar.getValueAt(i,4).toString()).append("\";\"").append(tbPiutangPasienDibayar.getValueAt(i,5).toString()).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbPiutangPasienDibayar.getValueAt(i,6).toString()))).append("\"\n");
                        }
                        htmlContent.append("\n");
                    }
                    if(tabMode7.getRowCount()!=0){
                        htmlContent.append("\"Penerimaan Pembayaran Piutang Peminjaman Uang\"\n");
                        htmlContent.append("\"Tanggal\";\"No.Tagihan\";\"Kode\";\"Peminjam\";\"Akun Bayar\";\"Pembayaran\"\n");
                        for (int i = 0; i < tabMode7.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbPiutangUangDibayar.getValueAt(i,0).toString()).append("\";\"").append(tbPiutangUangDibayar.getValueAt(i,1).toString()).append("\";\"").append(tbPiutangUangDibayar.getValueAt(i,2).toString()).append("\";\"").append(tbPiutangUangDibayar.getValueAt(i,3).toString()).append("\";\"").append(tbPiutangUangDibayar.getValueAt(i,4).toString()).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbPiutangUangDibayar.getValueAt(i,5).toString()))).append("\"\n");
                        }
                        htmlContent.append("\n");
                    }
                    if(tabMode8.getRowCount()!=0){
                        htmlContent.append("\"Penerimaan Pembayaran Piutang Jasa Perusahaan\"\n");
                        htmlContent.append("\"Tanggal\";\"No.Tagihan\";\"Kode\";\"Instansi/Perusahaan\";\"Akun Bayar\";\"Pembayaran\"\n");
                        for (int i = 0; i < tabMode8.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbPiutangJasaDibayar.getValueAt(i,0).toString()).append("\";\"").append(tbPiutangJasaDibayar.getValueAt(i,1).toString()).append("\";\"").append(tbPiutangJasaDibayar.getValueAt(i,2).toString()).append("\";\"").append(tbPiutangJasaDibayar.getValueAt(i,3).toString()).append("\";\"").append(tbPiutangJasaDibayar.getValueAt(i,4).toString()).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbPiutangJasaDibayar.getValueAt(i,5).toString()))).append("\"\n");
                        }
                        htmlContent.append("\n");
                    }
                    if(tabMode9.getRowCount()!=0){
                        htmlContent.append("\"Penerimaan Pembayaran Laborat Kesehatan Lingkungan\"\n");
                        htmlContent.append("\"Tanggal\";\"No.Bayar/Nota\";\"No.Permintaan\";\"No.Pelanggan\";\"Nama Pelanggan\";\"Akun Bayar\";\"Pembayaran\"\n");
                        for (int i = 0; i < tabMode9.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbLabKesehatanLingkungan.getValueAt(i,0).toString()).append("\";\"").append(tbLabKesehatanLingkungan.getValueAt(i,1).toString()).append("\";\"").append(tbLabKesehatanLingkungan.getValueAt(i,2).toString()).append("\";\"").append(tbLabKesehatanLingkungan.getValueAt(i,3).toString()).append("\";\"").append(tbLabKesehatanLingkungan.getValueAt(i,4).toString()).append("\";\"").append(tbLabKesehatanLingkungan.getValueAt(i,5).toString()).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbLabKesehatanLingkungan.getValueAt(i,6).toString()))).append("\"\n");
                        }
                        htmlContent.append("\n");
                    }
                    if(tabMode10.getRowCount()!=0){
                        htmlContent.append("\"Penerimaan Penjualan Toko\"\n");
                        htmlContent.append("\"Tanggal\";\"No.Nota\";\"Jenis Jual\";\"No.Member\";\"Nama Member\";\"Akun Bayar\";\"Pembayaran\"\n");
                        for (int i = 0; i < tabMode10.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbPenjualanToko.getValueAt(i,0).toString()).append("\";\"").append(tbPenjualanToko.getValueAt(i,1).toString()).append("\";\"").append(tbPenjualanToko.getValueAt(i,2).toString()).append("\";\"").append(tbPenjualanToko.getValueAt(i,3).toString()).append("\";\"").append(tbPenjualanToko.getValueAt(i,4).toString()).append("\";\"").append(tbPenjualanToko.getValueAt(i,5).toString()).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbPenjualanToko.getValueAt(i,6).toString()))).append("\"\n");
                        }
                        htmlContent.append("\n");
                    }
                    if(tabMode11.getRowCount()!=0){
                        htmlContent.append("\"Penerimaan Pembayaran Piutang Toko\"\n");
                        htmlContent.append("\"Tanggal\";\"No.Tagihan\";\"No.Member\";\"Nama Member\";\"Akun Bayar\";\"Pembayaran\"\n");
                        for (int i = 0; i < tabMode11.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbPiutangTokoDibayar.getValueAt(i,0).toString()).append("\";\"").append(tbPiutangTokoDibayar.getValueAt(i,1).toString()).append("\";\"").append(tbPiutangTokoDibayar.getValueAt(i,2).toString()).append("\";\"").append(tbPiutangTokoDibayar.getValueAt(i,3).toString()).append("\";\"").append(tbPiutangTokoDibayar.getValueAt(i,4).toString()).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbPiutangTokoDibayar.getValueAt(i,5).toString()))).append("\"\n");
                        }
                        htmlContent.append("\n");
                    }
                    f = new File("OmsetPenerimaan.csv");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(htmlContent.toString());
                    bw.close();
                    htmlContent=null;
                    Valid.panggilUrl2(f.toString());
                    break;
                case "Laporan 5 (Jasper)":
                    if(tabMode.getRowCount()!=0){
                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        Valid.MyReportqry("rptOmsetRalan.jasper","report","::[ Penerimaan Pembayaran Pasien Rawat Jalan ]::",
                            "select DATE_FORMAT(nota_jalan.tanggal,'%Y-%m-%d') as tanggal,nota_jalan.no_nota,nota_jalan.no_rawat,reg_periksa.no_rkm_medis,"+
                            "pasien.nm_pasien,detail_nota_jalan.nama_bayar,detail_nota_jalan.besar_bayar "+
                            "from nota_jalan inner join reg_periksa on nota_jalan.no_rawat=reg_periksa.no_rawat "+
                            "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                            "inner join detail_nota_jalan on detail_nota_jalan.no_rawat=reg_periksa.no_rawat "+
                            "where nota_jalan.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+"' order by nota_jalan.tanggal,nota_jalan.jam ",param);
                    }

                    if(tabMode2.getRowCount()!=0){
                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        Valid.MyReportqry("rptOmsetRanap.jasper","report","::[ Penerimaan Pembayaran Pasien Rawat Inap ]::",
                            "select DATE_FORMAT(nota_inap.tanggal,'%Y-%m-%d') as tanggal,nota_inap.no_nota,nota_inap.no_rawat,reg_periksa.no_rkm_medis,"+
                            "pasien.nm_pasien,detail_nota_inap.nama_bayar,detail_nota_inap.besar_bayar "+
                            "from nota_inap inner join reg_periksa on nota_inap.no_rawat=reg_periksa.no_rawat "+
                            "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                            "inner join detail_nota_inap on detail_nota_inap.no_rawat=reg_periksa.no_rawat "+
                            "where nota_inap.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+"' order by nota_inap.tanggal,nota_inap.jam ",param);
                    }

                    if(tabMode3.getRowCount()!=0){
                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        Valid.MyReportqry("rptOmsetPenjualanObat.jasper","report","::[ Penerimaan Penjualan Bebas ]::",
                            "select DATE_FORMAT(penjualan.tgl_jual,'%Y-%m-%d') as tanggal,penjualan.nota_jual,penjualan.jns_jual,penjualan.no_rkm_medis,"+
                            "penjualan.nm_pasien,penjualan.nama_bayar,round(penjualan.ongkir+penjualan.ppn+sum(detailjual.total)) as total "+
                            "from penjualan inner join detailjual on detailjual.nota_jual=penjualan.nota_jual "+
                            "where penjualan.status='Sudah Dibayar' and penjualan.tgl_jual between '"+Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+"' "+
                            "group by penjualan.nota_jual order by penjualan.tgl_jual,penjualan.nota_jual ",param);
                    }

                    if(tabMode4.getRowCount()!=0){
                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        Valid.MyReportqry("rptOmsetPemasukanLain.jasper","report","::[ Penerimaan Pemasukan Lain-lain ]::",
                            "select DATE_FORMAT(pemasukan_lain.tanggal,'%Y-%m-%d') as tanggal,pemasukan_lain.no_masuk,pemasukan_lain.keterangan,"+
                            "pemasukan_lain.keperluan,kategori_pemasukan_lain.nama_kategori,pemasukan_lain.besar "+
                            "from pemasukan_lain inner join kategori_pemasukan_lain on pemasukan_lain.kode_kategori=kategori_pemasukan_lain.kode_kategori "+
                            "where pemasukan_lain.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+" 00:00:00"+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+" 23:59:59' order by pemasukan_lain.tanggal ",param);
                    }

                    if(tabMode5.getRowCount()!=0){
                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        Valid.MyReportqry("rptOmsetDeposit.jasper","report","::[ Penerimaan Deposit Pasien ]::",
                            "select DATE_FORMAT(deposit.tgl_deposit,'%Y-%m-%d') as tanggal,deposit.no_deposit,deposit.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,deposit.nama_bayar, "+
                            "deposit.besar_deposit from deposit inner join reg_periksa on deposit.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                            "where deposit.tgl_deposit between '"+Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+" 00:00:00"+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+" 23:59:59"+"' order by deposit.tgl_deposit ",param);
                    }

                    if(tabMode6.getRowCount()!=0){
                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        Valid.MyReportqry("rptOmsetPiutangDibayar.jasper","report","::[ Penerimaan Pembayaran Piutang ]::",
                            "select DATE_FORMAT(bayar_piutang.tgl_bayar,'%Y-%m-%d') as tanggal,bayar_piutang.no_rawat,bayar_piutang.no_rkm_medis,pasien.nm_pasien,"+
                            "rekening.nm_rek,rekening2.nm_rek,bayar_piutang.besar_cicilan "+
                            "from bayar_piutang inner join pasien on bayar_piutang.no_rkm_medis=pasien.no_rkm_medis "+
                            "inner join rekening on rekening.kd_rek=bayar_piutang.kd_rek "+
                            "inner join rekening as rekening2 on rekening2.kd_rek=bayar_piutang.kd_rek_kontra "+
                            "where bayar_piutang.tgl_bayar between '"+Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+" 00:00:00' and '"+Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+" 23:59:59' order by bayar_piutang.tgl_bayar ",param);
                    }

                    if(tabMode7.getRowCount()!=0){
                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        Valid.MyReportqry("rptOmsetPiutangUangDibayar.jasper","report","::[ Penerimaan Pembayaran Piutang Peminjaman Uang ]::",
                            "select DATE_FORMAT(bayar_piutang_lainlain.tgl_bayar,'%Y-%m-%d') as tanggal,bayar_piutang_lainlain.nota_piutang,bayar_piutang_lainlain.kode_peminjam,"+
                            "peminjampiutang.nama_peminjam,bayar_piutang_lainlain.nama_bayar,bayar_piutang_lainlain.besar_cicilan "+
                            "from bayar_piutang_lainlain inner join peminjampiutang on bayar_piutang_lainlain.kode_peminjam=peminjampiutang.kode_peminjam "+
                            "where bayar_piutang_lainlain.tgl_bayar between '"+Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+" 00:00:00' and '"+Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+" 23:59:59' order by bayar_piutang_lainlain.tgl_bayar ",param);
                    }

                    if(tabMode8.getRowCount()!=0){
                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        Valid.MyReportqry("rptOmsetPiutangJasaDibayar.jasper","report","::[ Penerimaan Pembayaran Piutang Jasa Perusahaan ]::",
                            "select DATE_FORMAT(bayar_piutang_jasa_perusahaan.tgl_bayar,'%Y-%m-%d') as tanggal,bayar_piutang_jasa_perusahaan.no_piutang,bayar_piutang_jasa_perusahaan.kode_perusahaan,"+
                            "perusahaan_pasien.nama_perusahaan,bayar_piutang_jasa_perusahaan.nama_bayar,bayar_piutang_jasa_perusahaan.besar_cicilan "+
                            "from bayar_piutang_jasa_perusahaan inner join perusahaan_pasien on bayar_piutang_jasa_perusahaan.kode_perusahaan=perusahaan_pasien.kode_perusahaan "+
                            "where bayar_piutang_jasa_perusahaan.tgl_bayar between '"+Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+" 00:00:00' and '"+Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+" 23:59:59' order by bayar_piutang_jasa_perusahaan.tgl_bayar ",param);
                    }

                    if(tabMode9.getRowCount()!=0){
                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        Valid.MyReportqry("rptOmsetLabKesehetanLingkungan.jasper","report","::[ Penerimaan Pembayaran Laborat Kesehatan Lingkungan ]::",
                            "select DATE_FORMAT(labkesling_pembayaran_pengujian_sampel.tanggal,'%Y-%m-%d'),labkesling_pembayaran_pengujian_sampel.no_pembayaran,labkesling_pembayaran_pengujian_sampel.no_permintaan,"+
                            "labkesling_permintaan_pengujian_sampel.kode_pelanggan,labkesling_pelanggan.nama_pelanggan,labkesling_detail_pembayaran_pengujian_sampel.nama_bayar,labkesling_detail_pembayaran_pengujian_sampel.besar_bayar "+
                            "from labkesling_pembayaran_pengujian_sampel inner join labkesling_permintaan_pengujian_sampel on labkesling_pembayaran_pengujian_sampel.no_permintaan=labkesling_permintaan_pengujian_sampel.no_permintaan "+
                            "inner join labkesling_pelanggan on labkesling_permintaan_pengujian_sampel.kode_pelanggan=labkesling_pelanggan.kode_pelanggan "+
                            "inner join labkesling_detail_pembayaran_pengujian_sampel on labkesling_detail_pembayaran_pengujian_sampel.no_pembayaran=labkesling_pembayaran_pengujian_sampel.no_pembayaran "+
                            "where labkesling_pembayaran_pengujian_sampel.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+" 00:00:00' and '"+Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+" 23:59:59' order by labkesling_pembayaran_pengujian_sampel.tanggal ",param);
                    }

                    if(tabMode10.getRowCount()!=0){
                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        Valid.MyReportqry("rptOmsetPenjualanToko.jasper","report","::[ Penerimaan Penjualan Toko ]::",
                            "select DATE_FORMAT(tokopenjualan.tgl_jual,'%Y-%m-%d') as tanggal,tokopenjualan.nota_jual,tokopenjualan.jns_jual,tokopenjualan.no_member,"+
                            "tokopenjualan.nm_member,tokopenjualan.nama_bayar,(tokopenjualan.ongkir+tokopenjualan.ppn+tokopenjualan.total) as total "+
                            "from tokopenjualan where tokopenjualan.tgl_jual between '"+Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+"' "+
                            "order by tokopenjualan.tgl_jual,tokopenjualan.nota_jual ",param);
                    }

                    if(tabMode11.getRowCount()!=0){
                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        Valid.MyReportqry("rptOmsetPiutangTokoDibayar.jasper","report","::[ Penerimaan Pembayaran Piutang Toko ]::",
                            "select DATE_FORMAT(toko_bayar_piutang.tgl_bayar,'%Y-%m-%d') as tanggal,toko_bayar_piutang.nota_piutang,"+
                            "toko_bayar_piutang.no_member,tokomember.nama,rekening.nm_rek,toko_bayar_piutang.besar_cicilan "+
                            "from toko_bayar_piutang inner join tokomember on toko_bayar_piutang.no_member=tokomember.no_member "+
                            "inner join rekening on rekening.kd_rek=toko_bayar_piutang.kd_rek "+
                            "where toko_bayar_piutang.tgl_bayar between '"+Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+" 00:00:00' and '"+Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+" 23:59:59' order by toko_bayar_piutang.tgl_bayar ",param);
                    }
                    break;
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }

        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnPrintActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgOmsetPenerimaan dialog = new DlgOmsetPenerimaan(new javax.swing.JFrame(), true);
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
    private widget.Button BtnCari;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private javax.swing.JLabel LCountDeposit;
    private javax.swing.JLabel LCountJualBebas;
    private javax.swing.JLabel LCountJualToko;
    private javax.swing.JLabel LCountKesehatanLingkungan;
    private javax.swing.JLabel LCountPemasukanLain;
    private javax.swing.JLabel LCountPiutangDibayar;
    private javax.swing.JLabel LCountPiutangJasa;
    private javax.swing.JLabel LCountPiutangTokoDibayar;
    private javax.swing.JLabel LCountPiutangUang;
    private javax.swing.JLabel LCountRawatInap;
    private javax.swing.JLabel LCountRawatJalan;
    private javax.swing.JLabel LCountTotal;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll10;
    private widget.ScrollPane Scroll11;
    private widget.ScrollPane Scroll12;
    private widget.ScrollPane Scroll13;
    private widget.ScrollPane Scroll2;
    private widget.ScrollPane Scroll3;
    private widget.ScrollPane Scroll4;
    private widget.ScrollPane Scroll7;
    private widget.ScrollPane Scroll8;
    private widget.ScrollPane Scroll9;
    private widget.TabPane TabRawat;
    private widget.InternalFrame internalFrame1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private widget.Label jLabel19;
    private javax.swing.JLabel jLabel20;
    private widget.Label jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JPanel jPanel3;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.Table tbDeposit;
    private widget.Table tbLabKesehatanLingkungan;
    private widget.Table tbPemasukanLain;
    private widget.Table tbPenjualanBebas;
    private widget.Table tbPenjualanToko;
    private widget.Table tbPiutangJasaDibayar;
    private widget.Table tbPiutangPasienDibayar;
    private widget.Table tbPiutangTokoDibayar;
    private widget.Table tbPiutangUangDibayar;
    private widget.Table tbRawatInap;
    private widget.Table tbRawatJalan;
    // End of variables declaration//GEN-END:variables

    public void tampil(){
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
        try{    
            Valid.tabelKosong(tabMode);
            rawatjalan=0;
            ps=koneksi.prepareStatement(
                    "select DATE_FORMAT(nota_jalan.tanggal,'%Y-%m-%d'),nota_jalan.no_nota,nota_jalan.no_rawat,reg_periksa.no_rkm_medis,"+
                    "pasien.nm_pasien,detail_nota_jalan.nama_bayar,detail_nota_jalan.besar_bayar "+
                    "from nota_jalan inner join reg_periksa on nota_jalan.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                    "inner join detail_nota_jalan on detail_nota_jalan.no_rawat=reg_periksa.no_rawat "+
                    "where nota_jalan.tanggal between ? and ? order by nota_jalan.tanggal,nota_jalan.jam ");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem().toString()+""));
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem().toString()+""));
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getDouble(7)
                    });
                    rawatjalan=rawatjalan+rs.getDouble(7);
                }
            } catch (Exception e) {
                System.out.println("Notif Rawat Jalan : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            LCountRawatJalan.setText(Valid.SetAngka(rawatjalan));
            
            Valid.tabelKosong(tabMode2);
            rawatinap=0;
            ps=koneksi.prepareStatement(
                    "select DATE_FORMAT(nota_inap.tanggal,'%Y-%m-%d'),nota_inap.no_nota,nota_inap.no_rawat,reg_periksa.no_rkm_medis,"+
                    "pasien.nm_pasien,detail_nota_inap.nama_bayar,detail_nota_inap.besar_bayar "+
                    "from nota_inap inner join reg_periksa on nota_inap.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                    "inner join detail_nota_inap on detail_nota_inap.no_rawat=reg_periksa.no_rawat "+
                    "where nota_inap.tanggal between ? and ? order by nota_inap.tanggal,nota_inap.jam ");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem().toString()+""));
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem().toString()+""));
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode2.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getDouble(7)
                    });
                    rawatinap=rawatinap+rs.getDouble(7);
                }
            } catch (Exception e) {
                System.out.println("Notif Rawat Inap : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            LCountRawatInap.setText(Valid.SetAngka(rawatinap));
            
            Valid.tabelKosong(tabMode3);
            jualbebas=0;
            ps=koneksi.prepareStatement(
                    "select DATE_FORMAT(penjualan.tgl_jual,'%Y-%m-%d'),penjualan.nota_jual,penjualan.jns_jual,penjualan.no_rkm_medis,"+
                    "penjualan.nm_pasien,penjualan.nama_bayar,(penjualan.ongkir+penjualan.ppn+sum(detailjual.total)) "+
                    "from penjualan inner join detailjual on detailjual.nota_jual=penjualan.nota_jual "+
                    "where penjualan.status='Sudah Dibayar' and penjualan.tgl_jual between ? and ? "+
                    "group by penjualan.nota_jual order by penjualan.tgl_jual,penjualan.nota_jual ");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem().toString()+""));
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem().toString()+""));
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode3.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),Math.round(rs.getDouble(7))
                    });
                    jualbebas=jualbebas+rs.getDouble(7);
                }
            } catch (Exception e) {
                System.out.println("Notif Jual Bebas : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            LCountJualBebas.setText(Valid.SetAngka(jualbebas));
            
            Valid.tabelKosong(tabMode4);
            pemasukanlain=0;
            ps=koneksi.prepareStatement(
                    "select DATE_FORMAT(pemasukan_lain.tanggal,'%Y-%m-%d'),pemasukan_lain.no_masuk,pemasukan_lain.keterangan,"+
                    "pemasukan_lain.keperluan,kategori_pemasukan_lain.nama_kategori,pemasukan_lain.besar "+
                    "from pemasukan_lain inner join kategori_pemasukan_lain on pemasukan_lain.kode_kategori=kategori_pemasukan_lain.kode_kategori "+
                    "where pemasukan_lain.tanggal between ? and ? order by pemasukan_lain.tanggal ");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode4.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getDouble(6)
                    });
                    pemasukanlain=pemasukanlain+rs.getDouble(6);
                }
            } catch (Exception e) {
                System.out.println("Notif Pemasukan Lain : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            LCountPemasukanLain.setText(Valid.SetAngka(pemasukanlain));
            
            Valid.tabelKosong(tabMode5);
            deposit=0;
            ps=koneksi.prepareStatement(
                    "select DATE_FORMAT(deposit.tgl_deposit,'%Y-%m-%d'),deposit.no_deposit,deposit.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,deposit.nama_bayar, "+
                    "deposit.besar_deposit from deposit inner join reg_periksa on deposit.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "where deposit.tgl_deposit between ? and ? order by deposit.tgl_deposit ");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode5.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getDouble(7)
                    });
                    deposit=deposit+rs.getDouble(7);
                }
            } catch (Exception e) {
                System.out.println("Notif Deposit : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            LCountDeposit.setText(Valid.SetAngka(deposit));
            
            Valid.tabelKosong(tabMode6);
            bayarpiutang=0;
            ps=koneksi.prepareStatement(
                    "select DATE_FORMAT(bayar_piutang.tgl_bayar,'%Y-%m-%d'),bayar_piutang.no_rawat,bayar_piutang.no_rkm_medis,pasien.nm_pasien,"+
                    "rekening.nm_rek,rekening2.nm_rek,bayar_piutang.besar_cicilan "+
                    "from bayar_piutang inner join pasien on bayar_piutang.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join rekening on rekening.kd_rek=bayar_piutang.kd_rek "+
                    "inner join rekening as rekening2 on rekening2.kd_rek=bayar_piutang.kd_rek_kontra "+
                    "where bayar_piutang.tgl_bayar between ? and ? order by bayar_piutang.tgl_bayar ");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode6.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getDouble(7)
                    });
                    bayarpiutang=bayarpiutang+rs.getDouble(7);
                }
            } catch (Exception e) {
                System.out.println("Notif Deposit : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            LCountPiutangDibayar.setText(Valid.SetAngka(bayarpiutang));
            
            Valid.tabelKosong(tabMode7);
            bayarpiutanguang=0;
            ps=koneksi.prepareStatement(
                    "select DATE_FORMAT(bayar_piutang_lainlain.tgl_bayar,'%Y-%m-%d'),bayar_piutang_lainlain.nota_piutang,bayar_piutang_lainlain.kode_peminjam,"+
                    "peminjampiutang.nama_peminjam,bayar_piutang_lainlain.nama_bayar,bayar_piutang_lainlain.besar_cicilan "+
                    "from bayar_piutang_lainlain inner join peminjampiutang on bayar_piutang_lainlain.kode_peminjam=peminjampiutang.kode_peminjam "+
                    "where bayar_piutang_lainlain.tgl_bayar between ? and ? order by bayar_piutang_lainlain.tgl_bayar ");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode7.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getDouble(6)
                    });
                    bayarpiutanguang=bayarpiutanguang+rs.getDouble(6);
                }
            } catch (Exception e) {
                System.out.println("Notif Deposit : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            LCountPiutangUang.setText(Valid.SetAngka(bayarpiutanguang));
            
            Valid.tabelKosong(tabMode8);
            bayarpiutangjasa=0;
            ps=koneksi.prepareStatement(
                    "select DATE_FORMAT(bayar_piutang_jasa_perusahaan.tgl_bayar,'%Y-%m-%d'),bayar_piutang_jasa_perusahaan.no_piutang,bayar_piutang_jasa_perusahaan.kode_perusahaan,"+
                    "perusahaan_pasien.nama_perusahaan,bayar_piutang_jasa_perusahaan.nama_bayar,bayar_piutang_jasa_perusahaan.besar_cicilan "+
                    "from bayar_piutang_jasa_perusahaan inner join perusahaan_pasien on bayar_piutang_jasa_perusahaan.kode_perusahaan=perusahaan_pasien.kode_perusahaan "+
                    "where bayar_piutang_jasa_perusahaan.tgl_bayar between ? and ? order by bayar_piutang_jasa_perusahaan.tgl_bayar ");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode8.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getDouble(6)
                    });
                    bayarpiutangjasa=bayarpiutangjasa+rs.getDouble(6);
                }
            } catch (Exception e) {
                System.out.println("Notif Deposit : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            LCountPiutangJasa.setText(Valid.SetAngka(bayarpiutangjasa));
            
            Valid.tabelKosong(tabMode9);
            labkesling=0;
            ps=koneksi.prepareStatement(
                    "select DATE_FORMAT(labkesling_pembayaran_pengujian_sampel.tanggal,'%Y-%m-%d'),labkesling_pembayaran_pengujian_sampel.no_pembayaran,labkesling_pembayaran_pengujian_sampel.no_permintaan,"+
                    "labkesling_permintaan_pengujian_sampel.kode_pelanggan,labkesling_pelanggan.nama_pelanggan,labkesling_detail_pembayaran_pengujian_sampel.nama_bayar,labkesling_detail_pembayaran_pengujian_sampel.besar_bayar "+
                    "from labkesling_pembayaran_pengujian_sampel inner join labkesling_permintaan_pengujian_sampel on labkesling_pembayaran_pengujian_sampel.no_permintaan=labkesling_permintaan_pengujian_sampel.no_permintaan "+
                    "inner join labkesling_pelanggan on labkesling_permintaan_pengujian_sampel.kode_pelanggan=labkesling_pelanggan.kode_pelanggan "+
                    "inner join labkesling_detail_pembayaran_pengujian_sampel on labkesling_detail_pembayaran_pengujian_sampel.no_pembayaran=labkesling_pembayaran_pengujian_sampel.no_pembayaran "+
                    "where labkesling_pembayaran_pengujian_sampel.tanggal between ? and ? order by labkesling_pembayaran_pengujian_sampel.tanggal");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode9.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getDouble(7)
                    });
                    labkesling=labkesling+rs.getDouble(7);
                }
            } catch (Exception e) {
                System.out.println("Notif Labkesling : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            LCountKesehatanLingkungan.setText(Valid.SetAngka(labkesling));
            
            Valid.tabelKosong(tabMode10);
            jualtoko=0;
            ps=koneksi.prepareStatement(
                    "select DATE_FORMAT(tokopenjualan.tgl_jual,'%Y-%m-%d'),tokopenjualan.nota_jual,tokopenjualan.jns_jual,tokopenjualan.no_member,"+
                    "tokopenjualan.nm_member,tokopenjualan.nama_bayar,(tokopenjualan.ongkir+tokopenjualan.ppn+tokopenjualan.total) "+
                    "from tokopenjualan where tokopenjualan.tgl_jual between ? and ? order by tokopenjualan.tgl_jual,tokopenjualan.nota_jual ");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem().toString()+""));
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem().toString()+""));
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode10.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),Math.round(rs.getDouble(7))
                    });
                    jualtoko=jualtoko+rs.getDouble(7);
                }
            } catch (Exception e) {
                System.out.println("Notif Jual Toko : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            LCountJualToko.setText(Valid.SetAngka(jualtoko));
            
            Valid.tabelKosong(tabMode11);
            bayarpiutangtoko=0;
            ps=koneksi.prepareStatement(
                    "select DATE_FORMAT(toko_bayar_piutang.tgl_bayar,'%Y-%m-%d'),toko_bayar_piutang.nota_piutang,"+
                    "toko_bayar_piutang.no_member,tokomember.nama,rekening.nm_rek,toko_bayar_piutang.besar_cicilan "+
                    "from toko_bayar_piutang inner join tokomember on toko_bayar_piutang.no_member=tokomember.no_member "+
                    "inner join rekening on rekening.kd_rek=toko_bayar_piutang.kd_rek "+
                    "where toko_bayar_piutang.tgl_bayar between ? and ? order by toko_bayar_piutang.tgl_bayar ");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem().toString()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem().toString()+"")+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode11.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getDouble(6)
                    });
                    bayarpiutangtoko=bayarpiutangtoko+rs.getDouble(6);
                }
            } catch (Exception e) {
                System.out.println("Notif Deposit : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            LCountPiutangTokoDibayar.setText(Valid.SetAngka(bayarpiutangtoko));
            
            LCountTotal.setText(Valid.SetAngka(rawatjalan+rawatinap+jualbebas+pemasukanlain+deposit+bayarpiutang+bayarpiutanguang+bayarpiutangjasa+labkesling+jualtoko+bayarpiutangtoko));
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        this.setCursor(Cursor.getDefaultCursor());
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
