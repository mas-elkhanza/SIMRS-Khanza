package keuangan;
import java.util.Objects;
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
import simrskhanza.DlgCariCaraBayar;
import java.awt.event.WindowAdapter;
import javax.swing.WindowConstants;

public class DlgPiutangPercaraBayar extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement pspenjab,pspiutang;
    private ResultSet rspenjab,rspiutang; 
    private int i=0,a=0;
    private double ttlpiutang=0,ttlsisapiutang,subttlpiutang,subttlsisapiutang;
    private String stringpiutang="",stringsisapiutang="";
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private DlgCariCaraBayar penjab;

    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public DlgPiutangPercaraBayar(java.awt.Frame parent, boolean modal) {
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

        Object[] row={"No.","Cara Bayar","Tanggal Piutang","Total Piutang","Sisa Piutang","Jatuh Tempo"};
        tabMode=new DefaultTableModel(null,row){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
             Class[] types = new Class[] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, 
                java.lang.Double.class, java.lang.Double.class, java.lang.String.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbDokter.setModel(tabMode);

        tbDokter.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbDokter.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0;i < 6; i++) {
            TableColumn column = tbDokter.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(420);
            }else if(i==2){
                column.setPreferredWidth(85);
            }else if(i==3){
                column.setPreferredWidth(90);
            }else if(i==4){
                column.setPreferredWidth(90);
            }else if(i==5){
                column.setPreferredWidth(85);
            }
        }
        tbDokter.setDefaultRenderer(Object.class, new WarnaTable());   
        
        kdpenjab.setDocument(new batasInput((byte)8).getKata(kdpenjab));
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
        Kd2 = new widget.TextBox();
        internalFrame1 = new widget.InternalFrame();
        scrollPane1 = new widget.ScrollPane();
        tbDokter = new widget.Table();
        panelisi4 = new widget.panelisi();
        label11 = new widget.Label();
        Tgl1 = new widget.Tanggal();
        label18 = new widget.Label();
        Tgl2 = new widget.Tanggal();
        label17 = new widget.Label();
        kdpenjab = new widget.TextBox();
        nmpenjab = new widget.TextBox();
        BtnSeek2 = new widget.Button();
        BtnCari = new widget.Button();
        panelisi1 = new widget.panelisi();
        BtnAll = new widget.Button();
        BtnPrint = new widget.Button();
        label9 = new widget.Label();
        BtnKeluar = new widget.Button();

        Kd2.setName("Kd2"); // NOI18N
        Kd2.setPreferredSize(new java.awt.Dimension(207, 23));

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Piutang Pasien Per Cara Bayar di Billing ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50,50,50))); // NOI18N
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
        tbDokter.setToolTipText("");
        tbDokter.setName("tbDokter"); // NOI18N
        scrollPane1.setViewportView(tbDokter);

        internalFrame1.add(scrollPane1, java.awt.BorderLayout.CENTER);

        panelisi4.setName("panelisi4"); // NOI18N
        panelisi4.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi4.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tgl.Piutang :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(80, 23));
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

        label17.setText("Cara Bayar :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(75, 23));
        panelisi4.add(label17);

        kdpenjab.setName("kdpenjab"); // NOI18N
        kdpenjab.setPreferredSize(new java.awt.Dimension(70, 23));
        kdpenjab.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdpenjabKeyPressed(evt);
            }
        });
        panelisi4.add(kdpenjab);

        nmpenjab.setEditable(false);
        nmpenjab.setName("nmpenjab"); // NOI18N
        nmpenjab.setPreferredSize(new java.awt.Dimension(199, 23));
        panelisi4.add(nmpenjab);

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
                                        append("<td valign='top' colspan='6' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>PIUTANG PERCARA BAYAR<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Cara Bayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sisa Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jatuh Tempo</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(Objects.toString(tbDokter.getValueAt(i,0),"")).append("</td>").
                                            append("<td valign='top'>").append(Objects.toString(tbDokter.getValueAt(i,1),"")).append("</td>").
                                            append("<td valign='top'>").append(Objects.toString(tbDokter.getValueAt(i,2),"")).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(Objects.toString(tbDokter.getValueAt(i,3),"")))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(Objects.toString(tbDokter.getValueAt(i,4),"")))).append("</td>").
                                            append("<td valign='top'>").append(Objects.toString(tbDokter.getValueAt(i,5),"")).append("</td>").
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

                        f = new File("PiutangPercaraBayar.html");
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
                                        append("<td valign='top' colspan='6' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>PIUTANG PERCARA BAYAR<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Cara Bayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sisa Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jatuh Tempo</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(Objects.toString(tbDokter.getValueAt(i,0),"")).append("</td>").
                                            append("<td valign='top'>").append(Objects.toString(tbDokter.getValueAt(i,1),"")).append("</td>").
                                            append("<td valign='top'>").append(Objects.toString(tbDokter.getValueAt(i,2),"")).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(Objects.toString(tbDokter.getValueAt(i,3),"")))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(Objects.toString(tbDokter.getValueAt(i,4),"")))).append("</td>").
                                            append("<td valign='top'>").append(Objects.toString(tbDokter.getValueAt(i,5),"")).append("</td>").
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

                        f = new File("PiutangPercaraBayar.wps");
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
                                        append("<td valign='top' colspan='6' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>PIUTANG PERCARA BAYAR<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Cara Bayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sisa Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jatuh Tempo</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(Objects.toString(tbDokter.getValueAt(i,0),"")).append("</td>").
                                            append("<td valign='top'>").append(Objects.toString(tbDokter.getValueAt(i,1),"")).append("</td>").
                                            append("<td valign='top'>").append(Objects.toString(tbDokter.getValueAt(i,2),"")).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(Objects.toString(tbDokter.getValueAt(i,3),"")))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(Objects.toString(tbDokter.getValueAt(i,4),"")))).append("</td>").
                                            append("<td valign='top'>").append(Objects.toString(tbDokter.getValueAt(i,5),"")).append("</td>").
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

                        f = new File("PiutangPercaraBayar.xls");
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
                            "\"No.\";\"Cara Bayar\";\"Tanggal Piutang\";\"Total Piutang\";\"Sisa Piutang\";\"Jatuh Tempo\"\n"
                        );
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("\"").append(Objects.toString(tbDokter.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbDokter.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbDokter.getValueAt(i,2),"")).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(Objects.toString(tbDokter.getValueAt(i,3),"")))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(Objects.toString(tbDokter.getValueAt(i,4),"")))).append("\";\"").append(Objects.toString(tbDokter.getValueAt(i,5),"")).append("\"\n");
                        }
                        f = new File("PiutangPercaraBayar.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(htmlContent.toString());
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 5 (Jasper)":

                        StringBuilder iyemcetak = new StringBuilder();
                        for(i=0;i<tabMode.getRowCount();i++){
                            stringpiutang="";
                            try {
                                stringpiutang=Valid.SetAngka(Double.parseDouble(Objects.toString(tabMode.getValueAt(i,3),"")));
                            } catch (Exception e) {
                                stringpiutang="";
                            }
                            stringsisapiutang="";
                            try {
                                stringsisapiutang=Valid.SetAngka(Double.parseDouble(Objects.toString(tabMode.getValueAt(i,4),"")));
                            } catch (Exception e) {
                                stringsisapiutang="";
                            }
                            iyemcetak.append("{").
                                            append("\"temp1\":\"").append(Valid.teksJson(Objects.toString(tabMode.getValueAt(i,0),"").replaceAll("'","`"))).append("\",").
                                            append("\"temp2\":\"").append(Valid.teksJson(Objects.toString(tabMode.getValueAt(i,1),"").replaceAll("'","`"))).append("\",").
                                            append("\"temp3\":\"").append(Valid.teksJson(Objects.toString(tabMode.getValueAt(i,2),"").replaceAll("'","`"))).append("\",").
                                            append("\"temp4\":\"").append(Valid.teksJson(stringpiutang)).append("\",").
                                            append("\"temp5\":\"").append(Valid.teksJson(stringsisapiutang)).append("\",").
                                            append("\"temp6\":\"").append(Valid.teksJson(Objects.toString(tabMode.getValueAt(i,5),"").replaceAll("'","`"))).append("\"").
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
                        Valid.MyReportjson("rptPiutangPerCaraBayar.jasper","report","[ Piutang Per Cara Bayar ]",iyemcetak,param);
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
            Valid.pindah(evt,BtnAll,BtnKeluar);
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

    private void kdpenjabKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdpenjabKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?", nmpenjab,kdpenjab.getText()); 
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?", nmpenjab,kdpenjab.getText()); 
            BtnAll.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?", nmpenjab,kdpenjab.getText()); 
            Tgl2.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnSeek2ActionPerformed(null);
        }
    }//GEN-LAST:event_kdpenjabKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
       kdpenjab.setText("");
        nmpenjab.setText("");
        runBackground(() ->prosesCari());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, kdpenjab, BtnPrint);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

private void BtnSeek2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek2ActionPerformed
        if (penjab == null || !penjab.isDisplayable()) {
            penjab=new DlgCariCaraBayar(null,false);
            penjab.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            penjab.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(penjab.getTable().getSelectedRow()!= -1){
                        kdpenjab.setText(penjab.getTable().getValueAt(penjab.getTable().getSelectedRow(),1).toString());
                        nmpenjab.setText(penjab.getTable().getValueAt(penjab.getTable().getSelectedRow(),2).toString());
                        runBackground(() ->prosesCari());
                    }
                    kdpenjab.requestFocus();
                    penjab=null;
                }
                @Override
                public void windowActivated(WindowEvent e) {
                    penjab.emptTeks();
                }
            });

            penjab.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        penjab.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            penjab.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            penjab.setLocationRelativeTo(internalFrame1);
        }
        if (!penjab.isVisible()) {
            penjab.isCek();
        }

        if (penjab.isVisible()) {
            penjab.toFront();
        }else{
            penjab.setVisible(true);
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
            Valid.pindah(evt, kdpenjab, BtnAll);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void Tgl1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tgl1KeyPressed
        Valid.pindah(evt, BtnKeluar, Tgl2);
    }//GEN-LAST:event_Tgl1KeyPressed

    private void Tgl2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tgl2KeyPressed
        Valid.pindah(evt, Tgl1,kdpenjab);
    }//GEN-LAST:event_Tgl2KeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        Tgl1.requestFocus();
        runBackground(() ->prosesCari());
    }//GEN-LAST:event_formWindowOpened

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgPiutangPercaraBayar dialog = new DlgPiutangPercaraBayar(new javax.swing.JFrame(), true);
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
    private widget.TextBox Kd2;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.InternalFrame internalFrame1;
    private widget.TextBox kdpenjab;
    private widget.Label label11;
    private widget.Label label17;
    private widget.Label label18;
    private widget.Label label9;
    private widget.TextBox nmpenjab;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi4;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbDokter;
    // End of variables declaration//GEN-END:variables

    private void prosesCari() {             
        try{   
           this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
           Valid.tabelKosong(tabMode);
           pspenjab=koneksi.prepareStatement("select penjab.kd_pj,penjab.png_jawab from penjab "+(nmpenjab.getText().trim().equals("")?"":"where penjab.png_jawab=? "));
           try {                 
                if(!nmpenjab.getText().trim().equals("")){
                    pspenjab.setString(1,nmpenjab.getText()); 
                }
                    
                rspenjab=pspenjab.executeQuery();
                i=1;
                ttlpiutang=0;ttlsisapiutang=0;
                while(rspenjab.next()){
                    tabMode.addRow(new Object[]{i+". ",rspenjab.getString("png_jawab"),"",null,null,""});
                    pspiutang=koneksi.prepareStatement(
                       "select piutang_pasien.no_rawat, piutang_pasien.tgl_piutang, concat(piutang_pasien.no_rkm_medis,' ',pasien.nm_pasien) as pasien, detail_piutang_pasien.totalpiutang, detail_piutang_pasien.sisapiutang, detail_piutang_pasien.tgltempo "+
                       "from piutang_pasien inner join pasien on piutang_pasien.no_rkm_medis=pasien.no_rkm_medis inner join reg_periksa on piutang_pasien.no_rawat=reg_periksa.no_rawat inner join detail_piutang_pasien on piutang_pasien.no_rawat=detail_piutang_pasien.no_rawat "+
                       "inner join penjab on reg_periksa.kd_pj=penjab.kd_pj where penjab.png_jawab like ? and piutang_pasien.tgl_piutang between ? and ? order by piutang_pasien.tgl_piutang");
                    try {
                        pspiutang.setString(1,rspenjab.getString("png_jawab"));
                        pspiutang.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                        pspiutang.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                        a=1;
                        rspiutang=pspiutang.executeQuery();               
                        subttlpiutang=0;subttlsisapiutang=0;
                        while(rspiutang.next()){
                            subttlpiutang=subttlpiutang+rspiutang.getDouble("totalpiutang");
                            ttlpiutang=ttlpiutang+rspiutang.getDouble("totalpiutang");
                            subttlsisapiutang=subttlsisapiutang+rspiutang.getDouble("sisapiutang");
                            ttlsisapiutang=ttlsisapiutang+rspiutang.getDouble("sisapiutang");
                            tabMode.addRow(new Object[]{
                                "",a+". "+rspiutang.getString("no_rawat")+" "+rspiutang.getString("pasien"),rspiutang.getString("tgl_piutang"),rspiutang.getDouble("totalpiutang"),rspiutang.getDouble("sisapiutang"),rspiutang.getString("tgltempo")
                            });
                            a++;
                        }
                        if(subttlpiutang>0){
                            tabMode.addRow(new Object[]{"","Subtotal ",":",subttlpiutang,subttlsisapiutang,""});
                        }  
                        i++;
                    } catch (Exception e) {
                        System.out.println("Notifikasi Piutang : "+e);
                    } finally{
                        if(rspiutang!=null){
                            rspiutang.close();
                        }
                        if(pspiutang!=null){
                            pspiutang.close();
                        }
                    }
                    i++;
                }
                tabMode.addRow(new Object[]{">>","Total ",":",ttlpiutang,ttlsisapiutang,""});
           } catch (Exception e) {
               System.out.println(e);
           } finally{
               if(rspenjab!=null){
                   rspenjab.close();
               }
               if(pspenjab!=null){
                   pspenjab.close();
               }
           }                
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
