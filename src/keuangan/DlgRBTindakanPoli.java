package keuangan;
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
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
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
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import simrskhanza.DlgCariPoli;
import simrskhanza.DlgCariCaraBayar;

public class DlgRBTindakanPoli extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private DlgCariCaraBayar penjab;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private PreparedStatement pspoli,psdokter,pstindakan,pstindakan2,pspasien,psobat,psobatlangsung,pslaborat,psdetailobat,psregistrasi,psdetailregistrasi,
            psdetaillaborat,psdetailtindakan,psdetailtindakan2,psdetailobatlangsung,pstambahan,pspotongan,psdetailtambahan,psdetailpotongan,pscarabayar,
            psitemlaborat,psdetailitemlaborat,psradiologi,psdetailradiologi;
    private ResultSet rspoli,rsdokter,rstindakan,rsobat,rsobatlangsung,rspasien,rslaborat,rsdetailobat,rsregistrasi,rsdetailregistrasi,rscarabayar,
            rsdetailtindakan,rsdetaillaborat,rsdetailobatlangsung,rstambahan,rspotongan,rsdetailtambahan,rsdetailpotongan,rsitemlaborat,
            rsdetailitemlaborat,rsradiologi,rsdetailradiologi; 
    private int i=0,a=0;
    private double obat=0,obatlangsung=0,laborat=0,radiologi=0,jm=0,jm2=0,ttlbiaya=0,detailobat=0,detailobatlangsung=0,ttlobat=0,ttlobatlangsung=0,ttllaborat=0,ttljm=0,
            detailtindakan=0,detailtindakan2=0,detaillaborat=0,tambahan,potongan,detailtambahan,detailpotongan,registrasi=0,detailregistrasi,ttlpotongan=0,ttltambahan=0,
            ttlregistrasi=0,itemlaborat=0,detailitemlaborat=0,detailradiologi=0,ttlradiologi=0;
    private String carabayar="",pilihancarabayar="";
    private DlgCariPoli poli;

    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public DlgRBTindakanPoli(java.awt.Frame parent, boolean modal) {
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

        Object[] row={"No.","Poliklinik","Jml.Pas","Obt+Emb+Tsl","Laborat","Paket Tindakan","Tambahan","Potongan","Registrasi","Radiologi","Total"};
        tabMode=new DefaultTableModel(null,row){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbDokter.setModel(tabMode);

        tbDokter.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbDokter.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0;i < 11; i++) {
            TableColumn column = tbDokter.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(280);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else{
                column.setPreferredWidth(80);
            }
        }
        tbDokter.setDefaultRenderer(Object.class, new WarnaTable());   
        
        kdpoli.setDocument(new batasInput((byte)8).getKata(kdpoli));
                     
    }
    

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        LoadHTML = new widget.editorpane();
        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N
        jPopupMenu1 = new widget.PopupMenu();
        ppTampilkanPasien = new widget.MenuItem();
        ppTampilkanSeleksi = new widget.MenuItem();
        internalFrame1 = new widget.InternalFrame();
        scrollPane1 = new widget.ScrollPane();
        tbDokter = new widget.Table();
        panelisi4 = new widget.panelisi();
        label11 = new widget.Label();
        Tgl1 = new widget.Tanggal();
        label18 = new widget.Label();
        Tgl2 = new widget.Tanggal();
        label17 = new widget.Label();
        kdpoli = new widget.TextBox();
        nmpoli = new widget.TextBox();
        BtnSeek2 = new widget.Button();
        BtnCari = new widget.Button();
        panelisi1 = new widget.panelisi();
        BtnAll = new widget.Button();
        BtnPrint = new widget.Button();
        label9 = new widget.Label();
        BtnKeluar = new widget.Button();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        ppTampilkanPasien.setBackground(new java.awt.Color(255, 255, 254));
        ppTampilkanPasien.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppTampilkanPasien.setForeground(new java.awt.Color(50, 50, 50));
        ppTampilkanPasien.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppTampilkanPasien.setText("Tampilkan Pasien");
        ppTampilkanPasien.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppTampilkanPasien.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppTampilkanPasien.setName("ppTampilkanPasien"); // NOI18N
        ppTampilkanPasien.setPreferredSize(new java.awt.Dimension(250, 26));
        ppTampilkanPasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppTampilkanPasienBtnPrintActionPerformed(evt);
            }
        });
        jPopupMenu1.add(ppTampilkanPasien);

        ppTampilkanSeleksi.setBackground(new java.awt.Color(255, 255, 254));
        ppTampilkanSeleksi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppTampilkanSeleksi.setForeground(new java.awt.Color(50, 50, 50));
        ppTampilkanSeleksi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppTampilkanSeleksi.setText("Tampilkan Pasien Per Jenis Bayar");
        ppTampilkanSeleksi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppTampilkanSeleksi.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppTampilkanSeleksi.setName("ppTampilkanSeleksi"); // NOI18N
        ppTampilkanSeleksi.setPreferredSize(new java.awt.Dimension(250, 26));
        ppTampilkanSeleksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppTampilkanSeleksiBtnPrintActionPerformed(evt);
            }
        });
        jPopupMenu1.add(ppTampilkanSeleksi);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Harian Dokter Per Poli (Non Operasi & VK) ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane1.setComponentPopupMenu(jPopupMenu1);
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
        tbDokter.setToolTipText("");
        tbDokter.setComponentPopupMenu(jPopupMenu1);
        tbDokter.setName("tbDokter"); // NOI18N
        scrollPane1.setViewportView(tbDokter);

        internalFrame1.add(scrollPane1, java.awt.BorderLayout.CENTER);

        panelisi4.setName("panelisi4"); // NOI18N
        panelisi4.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi4.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tgl.Tindakan :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(85, 23));
        panelisi4.add(label11);

        Tgl1.setDisplayFormat("dd-MM-yyyy");
        Tgl1.setName("Tgl1"); // NOI18N
        Tgl1.setPreferredSize(new java.awt.Dimension(100, 23));
        Tgl1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tgl1KeyPressed(evt);
            }
        });
        panelisi4.add(Tgl1);

        label18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label18.setText("s.d.");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(30, 23));
        panelisi4.add(label18);

        Tgl2.setDisplayFormat("dd-MM-yyyy");
        Tgl2.setName("Tgl2"); // NOI18N
        Tgl2.setPreferredSize(new java.awt.Dimension(100, 23));
        Tgl2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tgl2KeyPressed(evt);
            }
        });
        panelisi4.add(Tgl2);

        label17.setText("Poli :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi4.add(label17);

        kdpoli.setName("kdpoli"); // NOI18N
        kdpoli.setPreferredSize(new java.awt.Dimension(70, 23));
        kdpoli.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdpoliKeyPressed(evt);
            }
        });
        panelisi4.add(kdpoli);

        nmpoli.setEditable(false);
        nmpoli.setName("nmpoli"); // NOI18N
        nmpoli.setPreferredSize(new java.awt.Dimension(203, 23));
        panelisi4.add(nmpoli);

        BtnSeek2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek2.setMnemonic('3');
        BtnSeek2.setToolTipText("Alt+3");
        BtnSeek2.setName("BtnSeek2"); // NOI18N
        BtnSeek2.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek2ActionPerformed(evt);
            }
        });
        BtnSeek2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSeek2KeyPressed(evt);
            }
        });
        panelisi4.add(BtnSeek2);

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
        panelisi4.add(BtnCari);

        internalFrame1.add(panelisi4, java.awt.BorderLayout.PAGE_START);

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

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

        label9.setName("label9"); // NOI18N
        label9.setPreferredSize(new java.awt.Dimension(450, 30));
        panelisi1.add(label9);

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
/*
private void KdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TKdKeyPressed
    Valid.pindah(evt,BtnCari,Nm);
}//GEN-LAST:event_TKdKeyPressed
*/

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            //TCari.requestFocus();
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
                                        append("<td valign='top' colspan='11' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>RB TINDAKAN POLI<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poliklinik</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jml.Pas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Obt+Emb+Tsl</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laborat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Paket Tindakan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tambahan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Potongan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Registrasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Radiologi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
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
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,10).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1210px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("RBTindakanPoli.html");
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
                                        append("<td valign='top' colspan='11' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>RB TINDAKAN POLI<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poliklinik</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jml.Pas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Obt+Emb+Tsl</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laborat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Paket Tindakan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tambahan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Potongan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Registrasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Radiologi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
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
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,10).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1210px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("RBTindakanPoli.wps");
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
                                        append("<td valign='top' colspan='11' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>RB TINDAKAN POLI<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poliklinik</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jml.Pas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Obt+Emb+Tsl</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laborat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Paket Tindakan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tambahan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Potongan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Registrasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Radiologi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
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
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,10).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1210px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("RBTindakanPoli.xls");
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
                            "\"No.\";\"Poliklinik\";\"Jml.Pas\";\"Obt+Emb+Tsl\";\"Laborat\";\"Paket Tindakan\";\"Tambahan\";\"Potongan\";\"Registrasi\";\"Radiologi\";\"Total\"\n"
                        );
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("\"").append(tbDokter.getValueAt(i,0).toString()).append("\";\"").append(tbDokter.getValueAt(i,1).toString()).append("\";\"").append(tbDokter.getValueAt(i,2).toString()).append("\";\"").append(tbDokter.getValueAt(i,3).toString()).append("\";\"").append(tbDokter.getValueAt(i,4).toString()).append("\";\"").append(tbDokter.getValueAt(i,5).toString()).append("\";\"").append(tbDokter.getValueAt(i,6).toString()).append("\";\"").append(tbDokter.getValueAt(i,7).toString()).append("\";\"").append(tbDokter.getValueAt(i,8).toString()).append("\";\"").append(tbDokter.getValueAt(i,9).toString()).append("\";\"").append(tbDokter.getValueAt(i,10).toString()).append("\"\n");
                        }
                        f = new File("RBTindakanPoli.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(htmlContent.toString());
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 5 (Jasper)":

                        StringBuilder iyemcetak = new StringBuilder();
                        int row=tabMode.getRowCount();
                        for(int r=0;r<row;r++){
                            iyemcetak.append("{").
                                            append("\"temp1\":\"").append(Valid.teksJson(tabMode.getValueAt(r,0).toString().replaceAll("'","`"))).append("\",").
                                            append("\"temp2\":\"").append(Valid.teksJson(tabMode.getValueAt(r,1).toString().replaceAll("'","`"))).append("\",").
                                            append("\"temp3\":\"").append(Valid.teksJson(tabMode.getValueAt(r,2).toString().replaceAll("'","`"))).append("\",").
                                            append("\"temp4\":\"").append(Valid.teksJson(tabMode.getValueAt(r,3).toString().replaceAll("'","`"))).append("\",").
                                            append("\"temp5\":\"").append(Valid.teksJson(tabMode.getValueAt(r,4).toString().replaceAll("'","`"))).append("\",").
                                            append("\"temp6\":\"").append(Valid.teksJson(tabMode.getValueAt(r,5).toString().replaceAll("'","`"))).append("\",").
                                            append("\"temp7\":\"").append(Valid.teksJson(tabMode.getValueAt(r,6).toString().replaceAll("'","`"))).append("\",").
                                            append("\"temp8\":\"").append(Valid.teksJson(tabMode.getValueAt(r,7).toString().replaceAll("'","`"))).append("\",").
                                            append("\"temp9\":\"").append(Valid.teksJson(tabMode.getValueAt(r,8).toString().replaceAll("'","`"))).append("\",").
                                            append("\"temp10\":\"").append(Valid.teksJson(tabMode.getValueAt(r,9).toString().replaceAll("'","`"))).append("\",").
                                            append("\"temp11\":\"").append(Valid.teksJson(tabMode.getValueAt(r,10).toString().replaceAll("'","`"))).append("\"").
                                        append("},");
                        }

                        Map<String, Object> param = new HashMap<>();
                            param.put("namars",akses.getnamars());
                            param.put("alamatrs",akses.getalamatrs());
                            param.put("kotars",akses.getkabupatenrs());
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("kontakrs",akses.getkontakrs());
                            param.put("emailrs",akses.getemailrs());
                            param.put("logo",cachelogo.getLogo());
                        Valid.MyReportjson("rptRBTindakanPoli.jasper","report","[ Rekap Harian Dokter Per Poli ]",iyemcetak,param);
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
            Valid.pindah(evt,Tgl2,BtnKeluar);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnPrint,Tgl1);}
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void kdpoliKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdpoliKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            Sequel.cariIsi("select poliklinik.nm_poli from poliklinik where poliklinik.kd_poli=?", nmpoli,kdpoli.getText()); 
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            Sequel.cariIsi("select poliklinik.nm_poli from poliklinik where poliklinik.kd_poli=?", nmpoli,kdpoli.getText()); 
            BtnAll.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            Sequel.cariIsi("select poliklinik.nm_poli from poliklinik where poliklinik.kd_poli=?", nmpoli,kdpoli.getText()); 
            Tgl2.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnSeek2ActionPerformed(null);
        }
    }//GEN-LAST:event_kdpoliKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        kdpoli.setText("");
        nmpoli.setText("");
        runBackground(() ->prosesCari());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnPrint, BtnKeluar);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

private void BtnSeek2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek2ActionPerformed
        if (poli == null || !poli.isDisplayable()) {
            poli=new DlgCariPoli(null,false);
            poli.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            poli.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(poli.getTable().getSelectedRow()!= -1){
                        kdpoli.setText(poli.getTable().getValueAt(poli.getTable().getSelectedRow(),0).toString());
                        nmpoli.setText(poli.getTable().getValueAt(poli.getTable().getSelectedRow(),1).toString());
                        runBackground(() ->prosesCari());
                    }
                    kdpoli.requestFocus();
                    poli=null;
                }
                @Override
                public void windowActivated(WindowEvent e) {
                    poli.emptTeks();
                }
            });

            poli.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            poli.setLocationRelativeTo(internalFrame1);
        }
        if (!poli.isVisible()) {
            poli.isCek();
        }

        if (poli.isVisible()) {
            poli.toFront();
        }else{
            poli.setVisible(true);
        }
}//GEN-LAST:event_BtnSeek2ActionPerformed

private void BtnSeek2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSeek2KeyPressed
   //Valid.pindah(evt,DTPCari2,TCari);
}//GEN-LAST:event_BtnSeek2KeyPressed

private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        runBackground(() ->prosesCari());
}//GEN-LAST:event_BtnCariActionPerformed

private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, kdpoli, BtnAll);
        }
}//GEN-LAST:event_BtnCariKeyPressed

private void ppTampilkanPasienBtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppTampilkanPasienBtnPrintActionPerformed
     runBackground(() ->prosesCari2());
}//GEN-LAST:event_ppTampilkanPasienBtnPrintActionPerformed

    private void ppTampilkanSeleksiBtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppTampilkanSeleksiBtnPrintActionPerformed
        if (penjab == null || !penjab.isDisplayable()) {
            penjab=new DlgCariCaraBayar(null,false);
            penjab.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            penjab.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(penjab.getTable().getSelectedRow()!= -1){
                        pilihancarabayar=(penjab.getTable().getValueAt(penjab.getTable().getSelectedRow(),1).toString());
                    }     
                    runBackground(() ->prosesCari3());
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
               
        if (penjab == null) return;
        if (!penjab.isVisible()) {
            penjab.emptTeks();
            penjab.isCek();
        }  
        if (penjab.isVisible()) {
            penjab.toFront();
            return;
        }    
        penjab.setVisible(true);
    }//GEN-LAST:event_ppTampilkanSeleksiBtnPrintActionPerformed

    private void Tgl1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tgl1KeyPressed
        Valid.pindah(evt, BtnKeluar,Tgl2);
    }//GEN-LAST:event_Tgl1KeyPressed

    private void Tgl2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tgl2KeyPressed
        Valid.pindah(evt, Tgl1,kdpoli);
    }//GEN-LAST:event_Tgl2KeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgRBTindakanPoli dialog = new DlgRBTindakanPoli(new javax.swing.JFrame(), true);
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
    private widget.Button BtnSeek2;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.InternalFrame internalFrame1;
    private widget.PopupMenu jPopupMenu1;
    private widget.TextBox kdpoli;
    private widget.Label label11;
    private widget.Label label17;
    private widget.Label label18;
    private widget.Label label9;
    private widget.TextBox nmpoli;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi4;
    private widget.MenuItem ppTampilkanPasien;
    private widget.MenuItem ppTampilkanSeleksi;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbDokter;
    // End of variables declaration//GEN-END:variables

    private void prosesCari() {            
        try{   
           Valid.tabelKosong(tabMode); 
           pspoli=koneksi.prepareStatement("select kd_poli,nm_poli from poliklinik where  kd_poli like ?");
           try {
               pspoli.setString(1,"%"+kdpoli.getText()+"%"); 
               rspoli=pspoli.executeQuery();
               i=1;
               ttlbiaya=0;
               ttljm=0;
               ttllaborat=0;
               ttlobat=0;
               ttlobatlangsung=0;
               ttlpotongan=0;
               ttlregistrasi=0;
               ttltambahan=0;
               ttlradiologi=0;
               while(rspoli.next()){
                   tabMode.addRow(new Object[]{i+". ",rspoli.getString(2),"","","","","","","","",""});
                   psdokter=koneksi.prepareStatement(
                           "select dokter.kd_dokter,dokter.nm_dokter,count(dokter.kd_dokter) as jumlah from dokter inner join reg_periksa "+
                           "on reg_periksa.kd_dokter=dokter.kd_dokter where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                           "reg_periksa.kd_poli=? and reg_periksa.tgl_registrasi between ? and ? group by dokter.kd_dokter");
                   try {
                       psdokter.setString(1,rspoli.getString(1));
                       psdokter.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                       psdokter.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                       rsdokter=psdokter.executeQuery();
                       a=1;
                       while(rsdokter.next()){
                           jm=0;
                           pstindakan=koneksi.prepareStatement(
                                   "select sum(rawat_jl_dr.biaya_rawat) from rawat_jl_dr inner join reg_periksa "+
                                   "on reg_periksa.no_rawat=rawat_jl_dr.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                   "rawat_jl_dr.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               pstindakan.setString(1,rsdokter.getString(1));
                               pstindakan.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               pstindakan.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               pstindakan.setString(4,rspoli.getString(1));
                               rstindakan=pstindakan.executeQuery();
                               if(rstindakan.next()){
                                  jm=rstindakan.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rstindakan!=null){
                                   rstindakan.close();
                               }
                               if(pstindakan!=null){
                                   pstindakan.close();
                               }
                           }
                           jm2=0;
                           pstindakan2=koneksi.prepareStatement(
                                   "select sum(rawat_jl_drpr.biaya_rawat) from rawat_jl_drpr inner join reg_periksa "+
                                   "on reg_periksa.no_rawat=rawat_jl_drpr.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                   "rawat_jl_drpr.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               pstindakan2.setString(1,rsdokter.getString(1));
                               pstindakan2.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               pstindakan2.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               pstindakan2.setString(4,rspoli.getString(1));
                               rstindakan=pstindakan2.executeQuery();
                               if(rstindakan.next()){
                                  jm2=rstindakan.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rstindakan!=null){
                                   rstindakan.close();
                               }
                               if(pstindakan2!=null){
                                   pstindakan2.close();
                               }
                           }
                           ttljm=ttljm+jm+jm2;
                   
                           obat=0;
                           psobat=koneksi.prepareStatement(
                                   "select sum(detail_pemberian_obat.total) from detail_pemberian_obat inner join reg_periksa "+
                                   "on detail_pemberian_obat.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                   "reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               psobat.setString(1,rsdokter.getString(1));
                               psobat.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               psobat.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               psobat.setString(4,rspoli.getString(1));
                               rsobat=psobat.executeQuery();
                               if(rsobat.next()){
                                  obat=rsobat.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rsobat!=null){
                                   rsobat.close();
                               }
                               if(psobat!=null){
                                   psobat.close();
                               }
                           }
                           ttlobat=ttlobat+obat;
                   
                           obatlangsung=0;
                           psobatlangsung=koneksi.prepareStatement(
                                   "select sum(tagihan_obat_langsung.besar_tagihan) from tagihan_obat_langsung inner join reg_periksa "+
                                   "on tagihan_obat_langsung.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                   "reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               psobatlangsung.setString(1,rsdokter.getString(1));
                               psobatlangsung.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               psobatlangsung.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               psobatlangsung.setString(4,rspoli.getString(1));
                               rsobatlangsung=psobatlangsung.executeQuery();
                               if(rsobatlangsung.next()){
                                  obatlangsung=rsobatlangsung.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rsobatlangsung!=null){
                                   rsobatlangsung.close();
                               }
                               if(psobatlangsung!=null){
                                   psobatlangsung.close();
                               }
                           }
                           ttlobatlangsung=ttlobatlangsung+obatlangsung;
                   
                           laborat=0;
                           pslaborat=koneksi.prepareStatement(
                                   "select sum(periksa_lab.biaya) from periksa_lab inner join reg_periksa on periksa_lab.no_rawat=reg_periksa.no_rawat "+
                                   "where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               pslaborat.setString(1,rsdokter.getString(1));
                               pslaborat.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               pslaborat.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               pslaborat.setString(4,rspoli.getString(1));
                               rslaborat=pslaborat.executeQuery();
                               if(rslaborat.next()){
                                  laborat=rslaborat.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rslaborat!=null){
                                   rslaborat.close();
                               }
                               if(pslaborat!=null){
                                   pslaborat.close();
                               }
                           }
                           itemlaborat=0;
                           psitemlaborat=koneksi.prepareStatement(
                                   "select sum(detail_periksa_lab.biaya_item) as total from detail_periksa_lab "+
                                   "inner join periksa_lab inner join reg_periksa on periksa_lab.no_rawat=reg_periksa.no_rawat  "+
                                   "and detail_periksa_lab.no_rawat=periksa_lab.no_rawat and detail_periksa_lab.kd_jenis_prw=periksa_lab.kd_jenis_prw "+
                                   "and detail_periksa_lab.tgl_periksa=periksa_lab.tgl_periksa and detail_periksa_lab.jam=periksa_lab.jam "+
                                   "where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               psitemlaborat.setString(1,rsdokter.getString(1));
                               psitemlaborat.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               psitemlaborat.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               psitemlaborat.setString(4,rspoli.getString(1));
                               rsitemlaborat=psitemlaborat.executeQuery();
                               if(rsitemlaborat.next()){
                                  itemlaborat=rsitemlaborat.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rsitemlaborat!=null){
                                   rsitemlaborat.close();
                               }
                               if(psitemlaborat!=null){
                                   psitemlaborat.close();
                               }
                           }
                           ttllaborat=ttllaborat+laborat+itemlaborat;
                   
                           tambahan=0;
                           pstambahan=koneksi.prepareStatement(
                                   "select sum(tambahan_biaya.besar_biaya) from tambahan_biaya inner join reg_periksa "+
                                   "on tambahan_biaya.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                   "reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               pstambahan.setString(1,rsdokter.getString(1));
                               pstambahan.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               pstambahan.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               pstambahan.setString(4,rspoli.getString(1));
                               rstambahan=pstambahan.executeQuery();
                               if(rstambahan.next()){
                                  tambahan=rstambahan.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rstambahan!=null){
                                   rstambahan.close();
                               }
                               if(pstambahan!=null){
                                   pstambahan.close();
                               }
                           }
                           ttltambahan=ttltambahan+tambahan;
                   
                           potongan=0;
                           pspotongan=koneksi.prepareStatement(
                                   "select sum(pengurangan_biaya.besar_pengurangan) from pengurangan_biaya inner join reg_periksa "+
                                   "on pengurangan_biaya.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                   "reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               pspotongan.setString(1,rsdokter.getString(1));
                               pspotongan.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               pspotongan.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               pspotongan.setString(4,rspoli.getString(1));
                               rspotongan=pspotongan.executeQuery();
                               if(rspotongan.next()){
                                  potongan=rspotongan.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rspotongan!=null){
                                   rspotongan.close();
                               }
                               if(pspotongan!=null){
                                   pspotongan.close();
                               }
                           }
                           ttlpotongan=ttlpotongan+potongan;
                   
                           registrasi=0;
                           psregistrasi=koneksi.prepareStatement(
                                   "select sum(reg_periksa.biaya_reg) from reg_periksa where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and reg_periksa.kd_dokter=? "+
                                   "and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               psregistrasi.setString(1,rsdokter.getString(1));
                               psregistrasi.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               psregistrasi.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               psregistrasi.setString(4,rspoli.getString(1));
                               rsregistrasi=psregistrasi.executeQuery();
                               if(rsregistrasi.next()){
                                  registrasi=rsregistrasi.getDouble(1); 
                               }  
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rsregistrasi!=null){
                                   rsregistrasi.close();
                               }
                               if(psregistrasi!=null){
                                   psregistrasi.close();
                               }
                           }
                           ttlregistrasi=ttlregistrasi+registrasi;
                   
                           radiologi=0;
                           psradiologi=koneksi.prepareStatement(
                                   "select sum(periksa_radiologi.biaya) from periksa_radiologi inner join reg_periksa "+
                                   "on periksa_radiologi.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                   "reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               psradiologi.setString(1,rsdokter.getString(1));
                               psradiologi.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               psradiologi.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               psradiologi.setString(4,rspoli.getString(1));
                               rsradiologi=psradiologi.executeQuery();
                               if(rsradiologi.next()){
                                  radiologi=rsradiologi.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rsradiologi!=null){
                                   rsradiologi.close();
                               }
                               if(psradiologi!=null){
                                   psradiologi.close();
                               }
                           }
                           ttlradiologi=ttlradiologi+radiologi;
                   
                           ttlbiaya=ttlbiaya+jm+jm2+obat+obatlangsung+laborat+radiologi+itemlaborat+tambahan+registrasi-potongan;
                           tabMode.addRow(new Object[]{"",a+". "+rsdokter.getString(2),rsdokter.getString(3),Valid.SetAngka(obat+obatlangsung),Valid.SetAngka(laborat+itemlaborat),Valid.SetAngka(jm+jm2),Valid.SetAngka(tambahan),Valid.SetAngka(potongan),Valid.SetAngka(registrasi),Valid.SetAngka(radiologi),Valid.SetAngka(jm+jm2+obat+obatlangsung+laborat+radiologi+itemlaborat+tambahan+registrasi-potongan)});
                           a++;
                       }
                   } catch (Exception e) {
                       System.out.println("Notif : "+e);
                   } finally{
                       if(rsdokter!=null){
                           rsdokter.close();
                       }
                       if(psdokter!=null){
                           psdokter.close();
                       }
                   }
                   i++;
               }
           } catch (Exception e) {
               System.out.println("Notif : "+e);
           } finally{
               if(rspoli!=null){
                   rspoli.close();
               }
               if(pspoli!=null){
                   pspoli.close();
               }
           }
           tabMode.addRow(new Object[]{">>","Total :","",Valid.SetAngka(ttlobat+ttlobatlangsung),Valid.SetAngka(ttllaborat),Valid.SetAngka(ttljm),Valid.SetAngka(ttltambahan),Valid.SetAngka(ttlpotongan),Valid.SetAngka(ttlregistrasi),Valid.SetAngka(ttlradiologi),Valid.SetAngka(ttlbiaya)});
        }catch(Exception e){
            System.out.println("Catatan  "+e);
        }
    }
    
    private void prosesCari2() {            
        try{ 
           Valid.tabelKosong(tabMode); 
           pspoli=koneksi.prepareStatement("select kd_poli,nm_poli from poliklinik where  kd_poli like ?");
           try {
               pspoli.setString(1,"%"+kdpoli.getText()+"%"); 
               rspoli=pspoli.executeQuery();
               i=1;
               ttlbiaya=0;
               ttljm=0;
               ttllaborat=0;
               ttlobat=0;
               ttlobatlangsung=0;
               ttlpotongan=0;
               ttlregistrasi=0;
               ttltambahan=0;
               ttlradiologi=0;
               while(rspoli.next()){
                   tabMode.addRow(new Object[]{i+". ",rspoli.getString(2),"","","","","","","","",""});
                   psdokter=koneksi.prepareStatement(
                           "select dokter.kd_dokter,dokter.nm_dokter,count(dokter.kd_dokter) as jumlah from dokter inner join reg_periksa "+
                           "on reg_periksa.kd_dokter=dokter.kd_dokter where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                           "reg_periksa.kd_poli=? and reg_periksa.tgl_registrasi between ? and ? group by dokter.kd_dokter");
                   try {
                       psdokter.setString(1,rspoli.getString(1));
                       psdokter.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                       psdokter.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                       rsdokter=psdokter.executeQuery();
                       a=1;
                       while(rsdokter.next()){
                           jm=0;
                           pstindakan=koneksi.prepareStatement(
                                   "select sum(rawat_jl_dr.biaya_rawat) from rawat_jl_dr inner join reg_periksa "+
                                   "on reg_periksa.no_rawat=rawat_jl_dr.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                   "rawat_jl_dr.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               pstindakan.setString(1,rsdokter.getString(1));
                               pstindakan.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               pstindakan.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               pstindakan.setString(4,rspoli.getString(1));
                               rstindakan=pstindakan.executeQuery();
                               if(rstindakan.next()){
                                  jm=rstindakan.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rstindakan!=null){
                                   rstindakan.close();
                               }
                               if(pstindakan!=null){
                                   pstindakan.close();
                               }
                           }
                           jm2=0;
                           pstindakan2=koneksi.prepareStatement(
                                   "select sum(rawat_jl_drpr.biaya_rawat) from rawat_jl_drpr inner join reg_periksa "+
                                   "on reg_periksa.no_rawat=rawat_jl_drpr.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                   "rawat_jl_drpr.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               pstindakan2.setString(1,rsdokter.getString(1));
                               pstindakan2.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               pstindakan2.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               pstindakan2.setString(4,rspoli.getString(1));
                               rstindakan=pstindakan2.executeQuery();
                               if(rstindakan.next()){
                                  jm2=rstindakan.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rstindakan!=null){
                                   rstindakan.close();
                               }
                               if(pstindakan2!=null){
                                   pstindakan2.close();
                               }
                           }
                           ttljm=ttljm+jm+jm2;
                   
                           obat=0;
                           psobat=koneksi.prepareStatement(
                                   "select sum(detail_pemberian_obat.total) from detail_pemberian_obat inner join reg_periksa "+
                                   "on detail_pemberian_obat.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                   "reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               psobat.setString(1,rsdokter.getString(1));
                               psobat.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               psobat.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               psobat.setString(4,rspoli.getString(1));
                               rsobat=psobat.executeQuery();
                               if(rsobat.next()){
                                  obat=rsobat.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rsobat!=null){
                                   rsobat.close();
                               }
                               if(psobat!=null){
                                   psobat.close();
                               }
                           }
                           ttlobat=ttlobat+obat;
                   
                           obatlangsung=0;
                           psobatlangsung=koneksi.prepareStatement(
                                   "select sum(tagihan_obat_langsung.besar_tagihan) from tagihan_obat_langsung inner join reg_periksa "+
                                   "on tagihan_obat_langsung.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                   "reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               psobatlangsung.setString(1,rsdokter.getString(1));
                               psobatlangsung.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               psobatlangsung.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               psobatlangsung.setString(4,rspoli.getString(1));
                               rsobatlangsung=psobatlangsung.executeQuery();
                               if(rsobatlangsung.next()){
                                  obatlangsung=rsobatlangsung.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rsobatlangsung!=null){
                                   rsobatlangsung.close();
                               }
                               if(psobatlangsung!=null){
                                   psobatlangsung.close();
                               }
                           }
                           ttlobatlangsung=ttlobatlangsung+obatlangsung;
                   
                           laborat=0;
                           pslaborat=koneksi.prepareStatement(
                                   "select sum(periksa_lab.biaya) from periksa_lab inner join reg_periksa on periksa_lab.no_rawat=reg_periksa.no_rawat "+
                                   "where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               pslaborat.setString(1,rsdokter.getString(1));
                               pslaborat.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               pslaborat.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               pslaborat.setString(4,rspoli.getString(1));
                               rslaborat=pslaborat.executeQuery();
                               if(rslaborat.next()){
                                  laborat=rslaborat.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rslaborat!=null){
                                   rslaborat.close();
                               }
                               if(pslaborat!=null){
                                   pslaborat.close();
                               }
                           }
                           itemlaborat=0;
                           psitemlaborat=koneksi.prepareStatement(
                                   "select sum(detail_periksa_lab.biaya_item) as total from detail_periksa_lab "+
                                   "inner join periksa_lab inner join reg_periksa on periksa_lab.no_rawat=reg_periksa.no_rawat  "+
                                   "and detail_periksa_lab.no_rawat=periksa_lab.no_rawat and detail_periksa_lab.kd_jenis_prw=periksa_lab.kd_jenis_prw "+
                                   "and detail_periksa_lab.tgl_periksa=periksa_lab.tgl_periksa and detail_periksa_lab.jam=periksa_lab.jam "+
                                   "where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               psitemlaborat.setString(1,rsdokter.getString(1));
                               psitemlaborat.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               psitemlaborat.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               psitemlaborat.setString(4,rspoli.getString(1));
                               rsitemlaborat=psitemlaborat.executeQuery();
                               if(rsitemlaborat.next()){
                                  itemlaborat=rsitemlaborat.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rsitemlaborat!=null){
                                   rsitemlaborat.close();
                               }
                               if(psitemlaborat!=null){
                                   psitemlaborat.close();
                               }
                           }
                           ttllaborat=ttllaborat+laborat+itemlaborat;
                   
                           tambahan=0;
                           pstambahan=koneksi.prepareStatement(
                                   "select sum(tambahan_biaya.besar_biaya) from tambahan_biaya inner join reg_periksa "+
                                   "on tambahan_biaya.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                   "reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               pstambahan.setString(1,rsdokter.getString(1));
                               pstambahan.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               pstambahan.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               pstambahan.setString(4,rspoli.getString(1));
                               rstambahan=pstambahan.executeQuery();
                               if(rstambahan.next()){
                                  tambahan=rstambahan.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rstambahan!=null){
                                   rstambahan.close();
                               }
                               if(pstambahan!=null){
                                   pstambahan.close();
                               }
                           }
                           ttltambahan=ttltambahan+tambahan;
                   
                           potongan=0;
                           pspotongan=koneksi.prepareStatement(
                                   "select sum(pengurangan_biaya.besar_pengurangan) from pengurangan_biaya inner join reg_periksa "+
                                   "on pengurangan_biaya.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                   "reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               pspotongan.setString(1,rsdokter.getString(1));
                               pspotongan.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               pspotongan.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               pspotongan.setString(4,rspoli.getString(1));
                               rspotongan=pspotongan.executeQuery();
                               if(rspotongan.next()){
                                  potongan=rspotongan.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rspotongan!=null){
                                   rspotongan.close();
                               }
                               if(pspotongan!=null){
                                   pspotongan.close();
                               }
                           }
                           ttlpotongan=ttlpotongan+potongan;
                   
                           registrasi=0;
                           psregistrasi=koneksi.prepareStatement(
                                   "select sum(reg_periksa.biaya_reg) from reg_periksa where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and reg_periksa.kd_dokter=? "+
                                   "and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               psregistrasi.setString(1,rsdokter.getString(1));
                               psregistrasi.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               psregistrasi.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               psregistrasi.setString(4,rspoli.getString(1));
                               rsregistrasi=psregistrasi.executeQuery();
                               if(rsregistrasi.next()){
                                  registrasi=rsregistrasi.getDouble(1); 
                               }  
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rsregistrasi!=null){
                                   rsregistrasi.close();
                               }
                               if(psregistrasi!=null){
                                   psregistrasi.close();
                               }
                           }
                           ttlregistrasi=ttlregistrasi+registrasi;
                   
                           radiologi=0;
                           psradiologi=koneksi.prepareStatement(
                                   "select sum(periksa_radiologi.biaya) from periksa_radiologi inner join reg_periksa "+
                                   "on periksa_radiologi.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                   "reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                           try {
                               psradiologi.setString(1,rsdokter.getString(1));
                               psradiologi.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               psradiologi.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               psradiologi.setString(4,rspoli.getString(1));
                               rsradiologi=psradiologi.executeQuery();
                               if(rsradiologi.next()){
                                  radiologi=rsradiologi.getDouble(1); 
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rsradiologi!=null){
                                   rsradiologi.close();
                               }
                               if(psradiologi!=null){
                                   psradiologi.close();
                               }
                           }
                           ttlradiologi=ttlradiologi+radiologi;
                   
                           ttlbiaya=ttlbiaya+jm+jm2+obat+obatlangsung+laborat+radiologi+itemlaborat+tambahan+registrasi-potongan;
                           tabMode.addRow(new Object[]{"",a+". "+rsdokter.getString(2),rsdokter.getString(3),Valid.SetAngka(obat+obatlangsung),Valid.SetAngka(laborat+itemlaborat),Valid.SetAngka(jm+jm2),Valid.SetAngka(tambahan),Valid.SetAngka(potongan),Valid.SetAngka(registrasi),Valid.SetAngka(radiologi),Valid.SetAngka(jm+jm2+obat+obatlangsung+laborat+radiologi+itemlaborat+tambahan+registrasi-potongan)});
                                                        
                           pspasien=koneksi.prepareStatement(
                                   "select reg_periksa.tgl_registrasi,reg_periksa.no_rkm_medis,pasien.nm_pasien,reg_periksa.no_rawat,reg_periksa.kd_pj "+
                                   "from pasien inner join reg_periksa on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                   "where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_dokter=? and reg_periksa.kd_poli=? order by reg_periksa.kd_pj,reg_periksa.tgl_registrasi");
                           try {
                               pspasien.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               pspasien.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               pspasien.setString(3,rsdokter.getString(1));
                               pspasien.setString(4,rspoli.getString(1));
                               rspasien=pspasien.executeQuery();
                               while(rspasien.next()){
                                   detailtindakan=0;
                                   psdetailtindakan=koneksi.prepareStatement(
                                           "select sum(rawat_jl_dr.biaya_rawat) from rawat_jl_dr inner join reg_periksa "+
                                           "on reg_periksa.no_rawat=rawat_jl_dr.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and reg_periksa.no_rawat=? and reg_periksa.kd_dokter=? "+
                                           "and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                                   try {
                                       psdetailtindakan.setString(1,rspasien.getString(4));
                                       psdetailtindakan.setString(2,rsdokter.getString(1));
                                       psdetailtindakan.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                       psdetailtindakan.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                       psdetailtindakan.setString(5,rspoli.getString(1));
                                       rsdetailtindakan=psdetailtindakan.executeQuery();
                                       if(rsdetailtindakan.next()){
                                           detailtindakan=rsdetailtindakan.getDouble(1);
                                       }
                                   } catch (Exception e) {
                                       System.out.println("Notif : "+e);
                                   } finally{
                                       if(rsdetailtindakan!=null){
                                           rsdetailtindakan.close();
                                       }
                                       if(psdetailtindakan!=null){
                                           psdetailtindakan.close();
                                       }
                                   }
                                   detailtindakan2=0;
                                   psdetailtindakan2=koneksi.prepareStatement(
                                           "select sum(rawat_jl_drpr.biaya_rawat) from rawat_jl_drpr inner join reg_periksa "+
                                           "on reg_periksa.no_rawat=rawat_jl_drpr.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and reg_periksa.no_rawat=? and reg_periksa.kd_dokter=? "+
                                           "and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                                   try {
                                       psdetailtindakan2.setString(1,rspasien.getString(4));
                                       psdetailtindakan2.setString(2,rsdokter.getString(1));
                                       psdetailtindakan2.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                       psdetailtindakan2.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                       psdetailtindakan2.setString(5,rspoli.getString(1));
                                       rsdetailtindakan=psdetailtindakan2.executeQuery();
                                       if(rsdetailtindakan.next()){
                                           detailtindakan2=rsdetailtindakan.getDouble(1);
                                       }
                                   } catch (Exception e) {
                                       System.out.println("Notif : "+e);
                                   } finally{
                                       if(rsdetailtindakan!=null){
                                           rsdetailtindakan.close();
                                       }
                                       if(psdetailtindakan2!=null){
                                           psdetailtindakan2.close();
                                       }
                                   }
                       
                                   detailobat=0;
                                   psdetailobat=koneksi.prepareStatement(
                                           "select sum(detail_pemberian_obat.total) from detail_pemberian_obat inner join reg_periksa "+
                                           "on detail_pemberian_obat.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) "+
                                           "and reg_periksa.no_rawat=? and reg_periksa.kd_dokter=? "+
                                           "and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                                   try {
                                       psdetailobat.setString(1,rspasien.getString(4));
                                       psdetailobat.setString(2,rsdokter.getString(1));
                                       psdetailobat.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                       psdetailobat.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                       psdetailobat.setString(5,rspoli.getString(1));
                                       rsdetailobat=psdetailobat.executeQuery();
                                       if(rsdetailobat.next()){
                                           detailobat=rsdetailobat.getDouble(1);
                                       }
                                   } catch (Exception e) {
                                       System.out.println("Notif : "+e);
                                   } finally{
                                       if(rsdetailobat!=null){
                                           rsdetailobat.close();
                                       }
                                       if(psdetailobat!=null){
                                           psdetailobat.close();
                                       }
                                   }
                       
                                   detailobatlangsung=0;
                                   psdetailobatlangsung=koneksi.prepareStatement(
                                           "select sum(tagihan_obat_langsung.besar_tagihan) from tagihan_obat_langsung inner join reg_periksa "+
                                           "on tagihan_obat_langsung.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                           "tagihan_obat_langsung.no_rawat=? and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=? ");
                                   try {
                                       psdetailobatlangsung.setString(1,rspasien.getString(4));
                                       psdetailobatlangsung.setString(2,rsdokter.getString(1));
                                       psdetailobatlangsung.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                       psdetailobatlangsung.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                       psdetailobatlangsung.setString(5,rspoli.getString(1));
                                       rsdetailobatlangsung=psdetailobatlangsung.executeQuery();
                                       if(rsdetailobatlangsung.next()){
                                           detailobatlangsung=rsdetailobatlangsung.getDouble(1);
                                       }
                                   } catch (Exception e) {
                                       System.out.println("Notif : "+e);
                                   } finally{
                                       if(rsdetailobatlangsung!=null){
                                           rsdetailobatlangsung.close();
                                       }
                                       if(psdetailobatlangsung!=null){
                                           psdetailobatlangsung.close();
                                       }
                                   }
                       
                                   detaillaborat=0;
                                   psdetaillaborat=koneksi.prepareStatement(
                                           "select sum(periksa_lab.biaya) from periksa_lab inner join reg_periksa on periksa_lab.no_rawat=reg_periksa.no_rawat "+
                                           "where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and periksa_lab.no_rawat=? and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=? ");
                                   try {
                                       psdetaillaborat.setString(1,rspasien.getString(4));
                                       psdetaillaborat.setString(2,rsdokter.getString(1));
                                       psdetaillaborat.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                       psdetaillaborat.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                       psdetaillaborat.setString(5,rspoli.getString(1));
                                       rsdetaillaborat=psdetaillaborat.executeQuery();
                                       if(rsdetaillaborat.next()){
                                            detailitemlaborat=0;
                                            psdetailitemlaborat=koneksi.prepareStatement("select sum(detail_periksa_lab.biaya_item) as total from detail_periksa_lab inner join periksa_lab "+
                                                    "inner join reg_periksa on periksa_lab.no_rawat=reg_periksa.no_rawat and detail_periksa_lab.no_rawat=periksa_lab.no_rawat "+
                                                    "and detail_periksa_lab.kd_jenis_prw=periksa_lab.kd_jenis_prw  and detail_periksa_lab.tgl_periksa=periksa_lab.tgl_periksa and detail_periksa_lab.jam=periksa_lab.jam "+
                                                    "where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and periksa_lab.no_rawat=? and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                                            try {
                                                psdetailitemlaborat.setString(1,rspasien.getString(4));
                                                psdetailitemlaborat.setString(2,rsdokter.getString(1));
                                                psdetailitemlaborat.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                                psdetailitemlaborat.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                                psdetailitemlaborat.setString(5,rspoli.getString(1));
                                                rsdetailitemlaborat=psdetailitemlaborat.executeQuery();
                                                if(rsdetailitemlaborat.next()){
                                                    detailitemlaborat=rsdetailitemlaborat.getDouble(1);
                                                }
                                            } catch (Exception e) {
                                                System.out.println("Notif : "+e);
                                            } finally{
                                                if(rsdetailitemlaborat!=null){
                                                    rsdetailitemlaborat.close();
                                                }
                                                if(psdetailitemlaborat!=null){
                                                    psdetailitemlaborat.close();
                                                }
                                            }
                                            detaillaborat=rsdetaillaborat.getDouble(1)+detailitemlaborat;
                                       }
                                   } catch (Exception e) {
                                       System.out.println("Notif : "+e);
                                   } finally{
                                       if(rsdetaillaborat!=null){
                                           rsdetaillaborat.close();
                                       }
                                       if(psdetaillaborat!=null){
                                           psdetaillaborat.close();
                                       }
                                   }
                       
                                   detailtambahan=0;
                                   psdetailtambahan=koneksi.prepareStatement(
                                           "select sum(tambahan_biaya.besar_biaya) from tambahan_biaya inner join reg_periksa "+
                                           "on tambahan_biaya.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                           "tambahan_biaya.no_rawat=? and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                                   try {
                                       psdetailtambahan.setString(1,rspasien.getString(4));
                                       psdetailtambahan.setString(2,rsdokter.getString(1));
                                       psdetailtambahan.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                       psdetailtambahan.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                       psdetailtambahan.setString(5,rspoli.getString(1));
                                       rsdetailtambahan=psdetailtambahan.executeQuery();
                                       if(rsdetailtambahan.next()){
                                           detailtambahan=rsdetailtambahan.getDouble(1);
                                       }
                                   } catch (Exception e) {
                                       System.out.println("Notif : "+e);
                                   } finally{
                                       if(rsdetailtambahan!=null){
                                           rsdetailtambahan.close();
                                       }
                                       if(psdetailtambahan!=null){
                                           psdetailtambahan.close();
                                       }
                                   }
                       
                                   detailpotongan=0;
                                   psdetailpotongan=koneksi.prepareStatement(
                                           "select sum(pengurangan_biaya.besar_pengurangan) from pengurangan_biaya inner join reg_periksa "+
                                           "on pengurangan_biaya.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                           "pengurangan_biaya.no_rawat=? and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                                   try {
                                       psdetailpotongan.setString(1,rspasien.getString(4));
                                       psdetailpotongan.setString(2,rsdokter.getString(1));
                                       psdetailpotongan.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                       psdetailpotongan.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                       psdetailpotongan.setString(5,rspoli.getString(1));
                                       rsdetailpotongan=psdetailpotongan.executeQuery();
                                       if(rsdetailpotongan.next()){
                                           detailpotongan=rsdetailpotongan.getDouble(1);
                                       }
                                   } catch (Exception e) {
                                       System.out.println("Notif : "+e);
                                   } finally{
                                       if(rsdetailpotongan!=null){
                                           rsdetailpotongan.close();
                                       }
                                       if(psdetailpotongan!=null){
                                           psdetailpotongan.close();
                                       }
                                   }
                       
                                   detailregistrasi=0;
                                   psdetailregistrasi=koneksi.prepareStatement(
                                           "select sum(reg_periksa.biaya_reg) from reg_periksa where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and reg_periksa.no_rawat=? and reg_periksa.kd_dokter=? "+
                                           "and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                                   try {
                                       psdetailregistrasi.setString(1,rspasien.getString(4));
                                       psdetailregistrasi.setString(2,rsdokter.getString(1));
                                       psdetailregistrasi.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                       psdetailregistrasi.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                       psdetailregistrasi.setString(5,rspoli.getString(1));
                                       rsdetailregistrasi=psdetailregistrasi.executeQuery();
                                       if(rsdetailregistrasi.next()){
                                           detailregistrasi=rsdetailregistrasi.getDouble(1);
                                       }
                                   } catch (Exception e) {
                                       System.out.println("Notif : "+e);
                                   } finally{
                                       if(rsdetailregistrasi!=null){
                                           rsdetailregistrasi.close();
                                       }
                                       if(psdetailregistrasi!=null){
                                           psdetailregistrasi.close();
                                       }
                                   }
                       
                                   detailradiologi=0;
                                   psdetailradiologi=koneksi.prepareStatement(
                                           "select sum(periksa_radiologi.biaya) from periksa_radiologi inner join reg_periksa on periksa_radiologi.no_rawat=reg_periksa.no_rawat "+
                                           "where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and periksa_radiologi.no_rawat=? and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=? ");
                                   try {
                                       psdetailradiologi.setString(1,rspasien.getString(4));
                                       psdetailradiologi.setString(2,rsdokter.getString(1));
                                       psdetailradiologi.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                       psdetailradiologi.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                       psdetailradiologi.setString(5,rspoli.getString(1));
                                       rsdetailradiologi=psdetailradiologi.executeQuery();
                                       if(rsdetailradiologi.next()){
                                            detailradiologi=rsdetailradiologi.getDouble(1);
                                       }
                                   } catch (Exception e) {
                                       System.out.println("Notif : "+e);
                                   } finally{
                                       if(rsdetailradiologi!=null){
                                           rsdetailradiologi.close();
                                       }
                                       if(psdetailradiologi!=null){
                                           psdetailradiologi.close();
                                       }
                                   }
                       
                                   carabayar="";
                                   pscarabayar=koneksi.prepareStatement("select penjab.png_jawab from penjab where penjab.kd_pj=?");
                                   try {
                                       pscarabayar.setString(1,rspasien.getString(5));
                                       rscarabayar=pscarabayar.executeQuery();
                                       if(rscarabayar.next()){
                                           carabayar=rscarabayar.getString(1);
                                       }                       
                                   } catch (Exception e) {
                                       System.out.println("Notif : "+e);
                                   } finally{
                                       if(rscarabayar!=null){
                                           rscarabayar.close();
                                       }
                                       if(pscarabayar!=null){
                                           pscarabayar.close();
                                       }
                                   }
                       
                                   tabMode.addRow(new Object[]{"",rspasien.getString(1)+" "+rspasien.getString(3)+" ("+carabayar+")","",Valid.SetAngka(detailobat+detailobatlangsung),Valid.SetAngka(detaillaborat),Valid.SetAngka(detailtindakan+detailtindakan2),
                                       Valid.SetAngka(detailtambahan),Valid.SetAngka(detailpotongan),Valid.SetAngka(detailregistrasi),Valid.SetAngka(detailradiologi),Valid.SetAngka(detailtindakan+detailtindakan2+detailobat+detailobatlangsung+detaillaborat+detailtambahan+detailregistrasi-detailpotongan+detailradiologi)});
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rspasien!=null){
                                   rspasien.close();
                               }
                               if(pspasien!=null){
                                   pspasien.close();
                               }
                           }
                           a++;
                       }
                   } catch (Exception e) {
                       System.out.println("Notif : "+e);
                   } finally{
                       if(rsdokter!=null){
                           rsdokter.close();
                       }
                       if(psdokter!=null){
                           psdokter.close();
                       }
                   }
                   i++;
               }
           } catch (Exception e) {
               System.out.println("Notif : "+e);
           } finally{
               if(rspoli!=null){
                   rspoli.close();
               }
               if(pspoli!=null){
                   pspoli.close();
               }
           }
           tabMode.addRow(new Object[]{">>","Total :","",Valid.SetAngka(ttlobat+ttlobatlangsung),Valid.SetAngka(ttllaborat),Valid.SetAngka(ttljm),Valid.SetAngka(ttltambahan),Valid.SetAngka(ttlpotongan),Valid.SetAngka(ttlregistrasi),Valid.SetAngka(ttlradiologi),Valid.SetAngka(ttlbiaya)});
        }catch(Exception e){
            System.out.println("Catatan  "+e);
        }
    }
    
    private void prosesCari3() {            
        try{   
           this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
           Valid.tabelKosong(tabMode); 
           pspoli=koneksi.prepareStatement("select kd_poli,nm_poli from poliklinik where  kd_poli like ?");
           try {
               pspoli.setString(1,"%"+kdpoli.getText()+"%"); 
               rspoli=pspoli.executeQuery();
               i=1;
               ttlbiaya=0;
               ttljm=0;
               ttllaborat=0;
               ttlobat=0;
               ttlobatlangsung=0;
               ttlpotongan=0;
               ttlregistrasi=0;
               ttlradiologi=0;
               ttltambahan=0;
               while(rspoli.next()){
                   tabMode.addRow(new Object[]{i+". ",rspoli.getString(2),"","","","","","","","",""});
                   psdokter=koneksi.prepareStatement(
                           "select dokter.kd_dokter,dokter.nm_dokter,count(dokter.kd_dokter) as jumlah from dokter inner join reg_periksa "+
                           "on reg_periksa.kd_dokter=dokter.kd_dokter where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                           "reg_periksa.kd_poli=? and reg_periksa.tgl_registrasi between ? and ? group by dokter.kd_dokter");
                   try {
                       psdokter.setString(1,rspoli.getString(1));
                       psdokter.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                       psdokter.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                       rsdokter=psdokter.executeQuery();
                       a=1;
                       while(rsdokter.next()){                   
                           tabMode.addRow(new Object[]{"",a+". "+rsdokter.getString(2),rsdokter.getString(3),"","","","","","","",""});                                                        
                           pspasien=koneksi.prepareStatement(
                                   "select reg_periksa.tgl_registrasi,reg_periksa.no_rkm_medis,pasien.nm_pasien,reg_periksa.no_rawat,reg_periksa.kd_pj "+
                                   "from pasien inner join reg_periksa on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                   "where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_dokter=? and reg_periksa.kd_poli=? order by reg_periksa.kd_pj,reg_periksa.tgl_registrasi");
                           try {
                               pspasien.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                               pspasien.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                               pspasien.setString(3,rsdokter.getString(1));
                               pspasien.setString(4,rspoli.getString(1));
                               rspasien=pspasien.executeQuery();
                               while(rspasien.next()){
                                   if(pilihancarabayar.equals(rspasien.getString(5))){
                                        detailtindakan=0;
                                        psdetailtindakan=koneksi.prepareStatement(
                                                "select sum(rawat_jl_dr.biaya_rawat) from rawat_jl_dr inner join reg_periksa "+
                                                "on reg_periksa.no_rawat=rawat_jl_dr.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and reg_periksa.no_rawat=? and reg_periksa.kd_dokter=? "+
                                                "and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                                        try {
                                            psdetailtindakan.setString(1,rspasien.getString(4));
                                            psdetailtindakan.setString(2,rsdokter.getString(1));
                                            psdetailtindakan.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                            psdetailtindakan.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                            psdetailtindakan.setString(5,rspoli.getString(1));
                                            rsdetailtindakan=psdetailtindakan.executeQuery();
                                            if(rsdetailtindakan.next()){
                                                detailtindakan=rsdetailtindakan.getDouble(1);
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notif : "+e);
                                        } finally{
                                            if(rsdetailtindakan!=null){
                                                rsdetailtindakan.close();
                                            }
                                            if(psdetailtindakan!=null){
                                                psdetailtindakan.close();
                                            }
                                        }
                                        detailtindakan2=0;
                                        psdetailtindakan2=koneksi.prepareStatement(
                                                "select sum(rawat_jl_drpr.biaya_rawat) from rawat_jl_drpr inner join reg_periksa "+
                                                "on reg_periksa.no_rawat=rawat_jl_drpr.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and reg_periksa.no_rawat=? and reg_periksa.kd_dokter=? "+
                                                "and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                                        try {
                                            psdetailtindakan2.setString(1,rspasien.getString(4));
                                            psdetailtindakan2.setString(2,rsdokter.getString(1));
                                            psdetailtindakan2.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                            psdetailtindakan2.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                            psdetailtindakan2.setString(5,rspoli.getString(1));
                                            rsdetailtindakan=psdetailtindakan2.executeQuery();
                                            if(rsdetailtindakan.next()){
                                                detailtindakan2=rsdetailtindakan.getDouble(1);
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notif : "+e);
                                        } finally{
                                            if(rsdetailtindakan!=null){
                                                rsdetailtindakan.close();
                                            }
                                            if(psdetailtindakan2!=null){
                                                psdetailtindakan2.close();
                                            }
                                        }
                                        ttljm=ttljm+detailtindakan+detailtindakan2;

                                        detailobat=0;
                                        psdetailobat=koneksi.prepareStatement(
                                                "select sum(detail_pemberian_obat.total) from detail_pemberian_obat inner join reg_periksa "+
                                                "on detail_pemberian_obat.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) "+
                                                "and reg_periksa.no_rawat=? and reg_periksa.kd_dokter=? "+
                                                "and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                                        try {
                                            psdetailobat.setString(1,rspasien.getString(4));
                                            psdetailobat.setString(2,rsdokter.getString(1));
                                            psdetailobat.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                            psdetailobat.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                            psdetailobat.setString(5,rspoli.getString(1));
                                            rsdetailobat=psdetailobat.executeQuery();
                                            if(rsdetailobat.next()){
                                                detailobat=rsdetailobat.getDouble(1);
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notif : "+e);
                                        } finally{
                                            if(rsdetailobat!=null){
                                                rsdetailobat.close();
                                            }
                                            if(psdetailobat!=null){
                                                psdetailobat.close();
                                            }
                                        }
                                        ttlobat=ttlobat+detailobat;

                                        detailobatlangsung=0;
                                        psdetailobatlangsung=koneksi.prepareStatement(
                                                "select sum(tagihan_obat_langsung.besar_tagihan) from tagihan_obat_langsung inner join reg_periksa "+
                                                "on tagihan_obat_langsung.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                                "tagihan_obat_langsung.no_rawat=? and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=? ");
                                        try {
                                            psdetailobatlangsung.setString(1,rspasien.getString(4));
                                            psdetailobatlangsung.setString(2,rsdokter.getString(1));
                                            psdetailobatlangsung.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                            psdetailobatlangsung.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                            psdetailobatlangsung.setString(5,rspoli.getString(1));
                                            rsdetailobatlangsung=psdetailobatlangsung.executeQuery();
                                            if(rsdetailobatlangsung.next()){
                                                detailobatlangsung=rsdetailobatlangsung.getDouble(1);
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notif : "+e);
                                        } finally{
                                            if(rsdetailobatlangsung!=null){
                                                rsdetailobatlangsung.close();
                                            }
                                            if(psdetailobatlangsung!=null){
                                                psdetailobatlangsung.close();
                                            }
                                        }
                                        ttlobatlangsung=ttlobatlangsung+detailobatlangsung;

                                        detaillaborat=0;
                                        psdetaillaborat=koneksi.prepareStatement(
                                                "select sum(periksa_lab.biaya) from periksa_lab inner join reg_periksa on periksa_lab.no_rawat=reg_periksa.no_rawat "+
                                                "where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and periksa_lab.no_rawat=? and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=? ");
                                        try {
                                            psdetaillaborat.setString(1,rspasien.getString(4));
                                            psdetaillaborat.setString(2,rsdokter.getString(1));
                                            psdetaillaborat.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                            psdetaillaborat.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                            psdetaillaborat.setString(5,rspoli.getString(1));
                                            rsdetaillaborat=psdetaillaborat.executeQuery();
                                            if(rsdetaillaborat.next()){
                                                 detailitemlaborat=0;
                                                 psdetailitemlaborat=koneksi.prepareStatement("select sum(detail_periksa_lab.biaya_item) as total from detail_periksa_lab inner join periksa_lab "+
                                                         "inner join reg_periksa on periksa_lab.no_rawat=reg_periksa.no_rawat and detail_periksa_lab.no_rawat=periksa_lab.no_rawat "+
                                                         "and detail_periksa_lab.kd_jenis_prw=periksa_lab.kd_jenis_prw  and detail_periksa_lab.tgl_periksa=periksa_lab.tgl_periksa and detail_periksa_lab.jam=periksa_lab.jam "+
                                                         "where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and periksa_lab.no_rawat=? and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                                                 try {
                                                     psdetailitemlaborat.setString(1,rspasien.getString(4));
                                                     psdetailitemlaborat.setString(2,rsdokter.getString(1));
                                                     psdetailitemlaborat.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                                     psdetailitemlaborat.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                                     psdetailitemlaborat.setString(5,rspoli.getString(1));
                                                     rsdetailitemlaborat=psdetailitemlaborat.executeQuery();
                                                     if(rsdetailitemlaborat.next()){
                                                         detailitemlaborat=rsdetailitemlaborat.getDouble(1);
                                                     }
                                                 } catch (Exception e) {
                                                     System.out.println("Notif : "+e);
                                                 } finally{
                                                     if(rsdetailitemlaborat!=null){
                                                         rsdetailitemlaborat.close();
                                                     }
                                                     if(psdetailitemlaborat!=null){
                                                         psdetailitemlaborat.close();
                                                     }
                                                 }
                                                 detaillaborat=rsdetaillaborat.getDouble(1)+detailitemlaborat;
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notif : "+e);
                                        } finally{
                                            if(rsdetaillaborat!=null){
                                                rsdetaillaborat.close();
                                            }
                                            if(psdetaillaborat!=null){
                                                psdetaillaborat.close();
                                            }
                                        }
                                        ttllaborat=ttllaborat+detaillaborat;

                                        detailtambahan=0;
                                        psdetailtambahan=koneksi.prepareStatement(
                                                "select sum(tambahan_biaya.besar_biaya) from tambahan_biaya inner join reg_periksa "+
                                                "on tambahan_biaya.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                                "tambahan_biaya.no_rawat=? and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                                        try {
                                            psdetailtambahan.setString(1,rspasien.getString(4));
                                            psdetailtambahan.setString(2,rsdokter.getString(1));
                                            psdetailtambahan.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                            psdetailtambahan.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                            psdetailtambahan.setString(5,rspoli.getString(1));
                                            rsdetailtambahan=psdetailtambahan.executeQuery();
                                            if(rsdetailtambahan.next()){
                                                detailtambahan=rsdetailtambahan.getDouble(1);
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notif : "+e);
                                        } finally{
                                            if(rsdetailtambahan!=null){
                                                rsdetailtambahan.close();
                                            }
                                            if(psdetailtambahan!=null){
                                                psdetailtambahan.close();
                                            }
                                        }
                                        ttltambahan=ttltambahan+detailtambahan;

                                        detailpotongan=0;
                                        psdetailpotongan=koneksi.prepareStatement(
                                                "select sum(pengurangan_biaya.besar_pengurangan) from pengurangan_biaya inner join reg_periksa "+
                                                "on pengurangan_biaya.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and "+
                                                "pengurangan_biaya.no_rawat=? and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                                        try {
                                            psdetailpotongan.setString(1,rspasien.getString(4));
                                            psdetailpotongan.setString(2,rsdokter.getString(1));
                                            psdetailpotongan.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                            psdetailpotongan.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                            psdetailpotongan.setString(5,rspoli.getString(1));
                                            rsdetailpotongan=psdetailpotongan.executeQuery();
                                            if(rsdetailpotongan.next()){
                                                detailpotongan=rsdetailpotongan.getDouble(1);
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notif : "+e);
                                        } finally{
                                            if(rsdetailpotongan!=null){
                                                rsdetailpotongan.close();
                                            }
                                            if(psdetailpotongan!=null){
                                                psdetailpotongan.close();
                                            }
                                        }
                                        ttlpotongan=ttlpotongan+detailpotongan;

                                        detailregistrasi=0;
                                        psdetailregistrasi=koneksi.prepareStatement(
                                                "select sum(reg_periksa.biaya_reg) from reg_periksa where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and reg_periksa.no_rawat=? and reg_periksa.kd_dokter=? "+
                                                "and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=?");
                                        try {
                                            psdetailregistrasi.setString(1,rspasien.getString(4));
                                            psdetailregistrasi.setString(2,rsdokter.getString(1));
                                            psdetailregistrasi.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                            psdetailregistrasi.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                            psdetailregistrasi.setString(5,rspoli.getString(1));
                                            rsdetailregistrasi=psdetailregistrasi.executeQuery();
                                            if(rsdetailregistrasi.next()){
                                                detailregistrasi=rsdetailregistrasi.getDouble(1);
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notif : "+e);
                                        } finally{
                                            if(rsdetailregistrasi!=null){
                                                rsdetailregistrasi.close();
                                            }
                                            if(psdetailregistrasi!=null){
                                                psdetailregistrasi.close();
                                            }
                                        }
                                        ttlregistrasi=ttlregistrasi+detailregistrasi;
                            
                                        detailradiologi=0;
                                        psdetailradiologi=koneksi.prepareStatement(
                                                "select sum(periksa_radiologi.biaya) from periksa_radiologi inner join reg_periksa on periksa_radiologi.no_rawat=reg_periksa.no_rawat "+
                                                "where reg_periksa.no_rawat not in(select no_rawat from kamar_inap) and periksa_radiologi.no_rawat=? and reg_periksa.kd_dokter=? and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.kd_poli=? ");
                                        try {
                                            psdetailradiologi.setString(1,rspasien.getString(4));
                                            psdetailradiologi.setString(2,rsdokter.getString(1));
                                            psdetailradiologi.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                                            psdetailradiologi.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                                            psdetailradiologi.setString(5,rspoli.getString(1));
                                            rsdetailradiologi=psdetailradiologi.executeQuery();
                                            if(rsdetailradiologi.next()){
                                                 detailradiologi=rsdetailradiologi.getDouble(1);
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notif : "+e);
                                        } finally{
                                            if(rsdetailradiologi!=null){
                                                rsdetailradiologi.close();
                                            }
                                            if(psdetailradiologi!=null){
                                                psdetailradiologi.close();
                                            }
                                        }
                                        ttlradiologi=ttlradiologi+detailradiologi;
                            
                                        ttlbiaya=ttlbiaya+detaillaborat+detailradiologi+detailobat+detailobatlangsung-detailpotongan+detailregistrasi+detailtambahan+detailtindakan+detailtindakan2;

                                        carabayar="";
                                        pscarabayar=koneksi.prepareStatement("select penjab.png_jawab from penjab where penjab.kd_pj=?");
                                        try {
                                            pscarabayar.setString(1,rspasien.getString(5));
                                            rscarabayar=pscarabayar.executeQuery();
                                            if(rscarabayar.next()){
                                                carabayar=rscarabayar.getString(1);
                                            }   
                                        } catch (Exception e) {
                                            System.out.println("Notif : "+e);
                                        } finally{
                                            if(rscarabayar!=null){
                                                rscarabayar.close();
                                            }
                                            if(pscarabayar!=null){
                                                pscarabayar.close();
                                            }
                                        }
                                        tabMode.addRow(new Object[]{"",rspasien.getString(1)+" "+rspasien.getString(3)+" ("+carabayar+")","",Valid.SetAngka(detailobat+detailobatlangsung),Valid.SetAngka(detaillaborat),Valid.SetAngka(detailtindakan+detailtindakan2),
                                            Valid.SetAngka(detailtambahan),Valid.SetAngka(detailpotongan),Valid.SetAngka(detailregistrasi),Valid.SetAngka(detailradiologi),Valid.SetAngka(detailtindakan+detailtindakan2+detailobat+detailobatlangsung+detaillaborat+detailradiologi+detailtambahan+detailregistrasi-detailpotongan)});
                                   }                       
                               }
                           } catch (Exception e) {
                               System.out.println("Notif : "+e);
                           } finally{
                               if(rspasien!=null){
                                   rspasien.close();
                               }
                               if(pspasien!=null){
                                   pspasien.close();
                               }
                           }
                           a++;
                       }
                   } catch (Exception e) {
                       System.out.println("Notif : "+e);
                   } finally{
                       if(rsdokter!=null){
                           rsdokter.close();
                       }
                       if(psdokter!=null){
                           psdokter.close();
                       }
                   }
                   i++;
               }
           } catch (Exception e) {
               System.out.println("Notif : "+e);
           } finally{
               if(rspoli!=null){
                   rspoli.close();
               }
               if(pspoli!=null){
                   pspoli.close();
               }
           }
           tabMode.addRow(new Object[]{">>","Total ",":",Valid.SetAngka(ttlobat+ttlobatlangsung),Valid.SetAngka(ttllaborat),Valid.SetAngka(ttljm),Valid.SetAngka(ttltambahan),Valid.SetAngka(ttlpotongan),Valid.SetAngka(ttlregistrasi),Valid.SetAngka(ttlradiologi),Valid.SetAngka(ttlbiaya)});
           this.setCursor(Cursor.getDefaultCursor());             
        }catch(Exception e){
            System.out.println("Catatan  "+e);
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
