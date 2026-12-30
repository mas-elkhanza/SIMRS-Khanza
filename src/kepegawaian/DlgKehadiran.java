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
import java.sql.SQLException;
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

/**
 *
 * @author dosen
 */
public final class DlgKehadiran extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps,ps2;
    private ResultSet rs,rs2;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private String hadir="0",siang="0",malam="0",tepatwaktu="0",toleransi="0",
            terlambat1="0",terlambat2="0",terlambat3="0",pagi="0",keterlambatan="0",durasi="0";
    private int liburhariraya=0,liburakhad=0,jumlahhari=0,wajibmasuk=0;
    
    /** Creates new form DlgBangsal
     * @param parent
     * @param modal */
    public DlgKehadiran(java.awt.Frame parent, boolean modal) {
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
        tabMode=new DefaultTableModel(null,new Object[]{
                "NIP","Nama","Departemen","Kehadiran","Pagi","Siang","Malam","Tepat Waktu","Toleransi","Terlambat I","Terlambat II","Keterlambatan","Durasi","Wajib Masuk","% Hadir"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbBangsal.setModel(tabMode);
        tbBangsal.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 15; i++) {
            TableColumn column = tbBangsal.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(100);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(70);
            }else if(i==4){
                column.setPreferredWidth(40);
            }else if(i==5){
                column.setPreferredWidth(40);
            }else if(i==6){
                column.setPreferredWidth(40);
            }else if(i==7){
                column.setPreferredWidth(70);
            }else if(i==8){
                column.setPreferredWidth(60);
            }else if(i==9){
                column.setPreferredWidth(70);
            }else if(i==10){
                column.setPreferredWidth(70);
            }else if(i==11){
                column.setPreferredWidth(85);
            }else if(i==12){
                column.setPreferredWidth(85);
            }else if(i==13){
                column.setPreferredWidth(75);
            }else if(i==14){
                column.setPreferredWidth(55);
            }
        }
        tbBangsal.setDefaultRenderer(Object.class, new WarnaTable());
        TCari.setDocument(new batasInput((int)100).getKata(TCari));
         
        loadTahun();
        Valid.loadCombo(Departemen,"nama","departemen");
        Departemen.addItem("Semua");
        Departemen.setSelectedItem("Semua");
        Valid.loadCombo(StatusKerja,"ktg","stts_kerja");
        StatusKerja.addItem("Semua");
        StatusKerja.setSelectedItem("Semua");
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
        Scroll = new widget.ScrollPane();
        tbBangsal = new widget.Table();
        jPanel1 = new javax.swing.JPanel();
        panelGlass7 = new widget.panelisi();
        label11 = new widget.Label();
        ThnCari = new widget.ComboBox();
        BlnCari = new widget.ComboBox();
        label12 = new widget.Label();
        Departemen = new widget.ComboBox();
        label13 = new widget.Label();
        StatusKerja = new widget.ComboBox();
        panelGlass5 = new widget.panelisi();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Kehadiran ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbBangsal.setAutoCreateRowSorter(false);
        tbBangsal.setName("tbBangsal"); // NOI18N
        Scroll.setViewportView(tbBangsal);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel1.setName("jPanel1"); // NOI18N
        jPanel1.setOpaque(false);
        jPanel1.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass7.setName("panelGlass7"); // NOI18N
        panelGlass7.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass7.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tahun & Bulan :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass7.add(label11);

        ThnCari.setName("ThnCari"); // NOI18N
        ThnCari.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass7.add(ThnCari);

        BlnCari.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12" }));
        BlnCari.setName("BlnCari"); // NOI18N
        BlnCari.setPreferredSize(new java.awt.Dimension(62, 23));
        panelGlass7.add(BlnCari);

        label12.setText("Departemen :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass7.add(label12);

        Departemen.setName("Departemen"); // NOI18N
        Departemen.setPreferredSize(new java.awt.Dimension(155, 23));
        panelGlass7.add(Departemen);

        label13.setText("Status Kerja :");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass7.add(label13);

        StatusKerja.setName("StatusKerja"); // NOI18N
        StatusKerja.setPreferredSize(new java.awt.Dimension(155, 23));
        panelGlass7.add(StatusKerja);

        jPanel1.add(panelGlass7, java.awt.BorderLayout.PAGE_START);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(55, 55));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(66, 23));
        jLabel6.setRequestFocusEnabled(false);
        panelGlass5.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(195, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass5.add(TCari);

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
        panelGlass5.add(BtnCari);

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(57, 23));
        panelGlass5.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass5.add(LCount);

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
        BtnAll.setMnemonic('m');
        BtnAll.setText("Semua");
        BtnAll.setToolTipText("Alt+m");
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

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnAll,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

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
        Departemen.setSelectedItem("Semua");
        StatusKerja.setSelectedItem("Semua");
        runBackground(() ->tampil());
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            TCari.setText("");
            runBackground(() ->tampil());
        }else{
            Valid.pindah(evt, TCari, BtnAll);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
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
                                        append("<td valign='top' colspan='15' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>REKAP KEHADIRAN PEGAWAI<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Departemen</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kehadiran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pagi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Siang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Malam</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tepat Waktu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Toleransi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Terlambat I</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Terlambat II</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterlambatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Durasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Wajib Masuk</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>% Hadir</b></td>").
                                    append("</tr>");
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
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
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,13).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,14).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1650px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("RekapKehadiranPegawai.html");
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
                                        append("<td valign='top' colspan='15' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>REKAP KEHADIRAN PEGAWAI<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Departemen</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kehadiran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pagi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Siang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Malam</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tepat Waktu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Toleransi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Terlambat I</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Terlambat II</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterlambatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Durasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Wajib Masuk</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>% Hadir</b></td>").
                                    append("</tr>");
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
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
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,13).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,14).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1650px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("RekapKehadiranPegawai.wps");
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
                                        append("<td valign='top' colspan='15' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>REKAP KEHADIRAN PEGAWAI<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Departemen</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kehadiran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pagi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Siang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Malam</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tepat Waktu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Toleransi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Terlambat I</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Terlambat II</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterlambatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Durasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Wajib Masuk</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>% Hadir</b></td>").
                                    append("</tr>");
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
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
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,13).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,14).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1650px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("RekapKehadiranPegawai.xls");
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
                            "\"NIP\";\"Nama\";\"Departemen\";\"Kehadiran\";\"Pagi\";\"Siang\";\"Malam\";\"Tepat Waktu\";\"Toleransi\";\"Terlambat I\";\"Terlambat II\";\"Keterlambatan\";\"Durasi\";\"Wajib Masuk\";\"% Hadir\"\n"
                        );
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbBangsal.getValueAt(i,0).toString()).append("\";\"").append(tbBangsal.getValueAt(i,1).toString()).append("\";\"").append(tbBangsal.getValueAt(i,2).toString()).append("\";\"").append(tbBangsal.getValueAt(i,3).toString()).append("\";\"").append(tbBangsal.getValueAt(i,4).toString()).append("\";\"").append(tbBangsal.getValueAt(i,5).toString()).append("\";\"").append(tbBangsal.getValueAt(i,6).toString()).append("\";\"").append(tbBangsal.getValueAt(i,7).toString()).append("\";\"").append(tbBangsal.getValueAt(i,8).toString()).append("\";\"").append(tbBangsal.getValueAt(i,9).toString()).append("\";\"").append(tbBangsal.getValueAt(i,10).toString()).append("\";\"").append(tbBangsal.getValueAt(i,11).toString()).append("\";\"").append(tbBangsal.getValueAt(i,12).toString()).append("\";\"").append(tbBangsal.getValueAt(i,13).toString()).append("\";\"").append(tbBangsal.getValueAt(i,14).toString()).append("\"\n");
                        }
                        f = new File("RekapKehadiranPegawai.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(htmlContent.toString());
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 5 (Jasper)":
                        StringBuilder iyemcetak = new StringBuilder();
                        for(int r=0;r<tbBangsal.getRowCount();r++){  
                                iyemcetak.append("{").
                                                append("\"temp1\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,0).toString().replaceAll("'","`"))).append("\",").
                                                append("\"temp2\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,1).toString().replaceAll("'","`"))).append("\",").
                                                append("\"temp3\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,2).toString().replaceAll("'","`"))).append("\",").
                                                append("\"temp4\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,3).toString().replaceAll("'","`"))).append("\",").
                                                append("\"temp5\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,4).toString().replaceAll("'","`"))).append("\",").
                                                append("\"temp6\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,5).toString().replaceAll("'","`"))).append("\",").
                                                append("\"temp7\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,6).toString().replaceAll("'","`"))).append("\",").
                                                append("\"temp8\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,7).toString().replaceAll("'","`"))).append("\",").
                                                append("\"temp9\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,8).toString().replaceAll("'","`"))).append("\",").
                                                append("\"temp10\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,9).toString().replaceAll("'","`"))).append("\",").
                                                append("\"temp11\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,10).toString().replaceAll("'","`"))).append("\",").
                                                append("\"temp12\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,11).toString().replaceAll("'","`"))).append("\",").
                                                append("\"temp13\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,12).toString().replaceAll("'","`"))).append("\",").
                                                append("\"temp14\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,13).toString().replaceAll("'","`"))).append("\",").
                                                append("\"temp15\":\"").append(Valid.teksJson(tbBangsal.getValueAt(r,14).toString().replaceAll("'","`"))).append("\"").
                                            append("},");
                        }
            
                        Map<String, Object> param = new HashMap<>();                 
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());   
                        param.put("tahun","BULAN "+BlnCari.getSelectedItem()+" TAHUN "+ThnCari.getSelectedItem());   
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                        Valid.MyReportjson("rptHadir.jasper","report","::[ Rekap Kehadiran Pegawai ]::",iyemcetak,param);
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
            Valid.pindah(evt,BtnPrint,BtnAll);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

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
            DlgKehadiran dialog = new DlgKehadiran(new javax.swing.JFrame(), true);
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
    private widget.ComboBox BlnCari;
    private widget.Button BtnAll;
    private widget.Button BtnCari;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.ComboBox Departemen;
    private widget.Label LCount;
    private widget.ScrollPane Scroll;
    private widget.ComboBox StatusKerja;
    private widget.TextBox TCari;
    private widget.ComboBox ThnCari;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private javax.swing.JPanel jPanel1;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label13;
    private widget.panelisi panelGlass5;
    private widget.panelisi panelGlass7;
    private widget.Table tbBangsal;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement(
                   "select pegawai.nik,pegawai.nama,departemen.nama,pegawai.id,pegawai.wajibmasuk from pegawai inner join departemen on pegawai.departemen=departemen.dep_id "+
                   "inner join stts_kerja on stts_kerja.stts=pegawai.stts_kerja where pegawai.stts_aktif<>'KELUAR' and departemen.nama like ? and stts_kerja.ktg like ? "+
                   (TCari.getText().trim().equals("")?"":" and (pegawai.nik like ? or pegawai.nama like ?) ")+"order by pegawai.nik ");    
            try {
                ps.setString(1,"%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%");
                ps.setString(2,"%"+StatusKerja.getSelectedItem().toString().replaceAll("Semua","")+"%");
                if(!TCari.getText().trim().equals("")){
                    ps.setString(3,"%"+TCari.getText().trim()+"%");
                    ps.setString(4,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                liburhariraya=Sequel.cariInteger("select count(set_hari_libur.tanggal) from set_hari_libur where left(set_hari_libur.tanggal,7)=?",ThnCari.getSelectedItem().toString()+"-"+BlnCari.getSelectedItem().toString());
                liburakhad=Valid.hariAkhad(Integer.parseInt(BlnCari.getSelectedItem().toString()),Integer.parseInt(ThnCari.getSelectedItem().toString()));
                jumlahhari=Valid.jumlahHari(Integer.parseInt(BlnCari.getSelectedItem().toString()),Integer.parseInt(ThnCari.getSelectedItem().toString()));
                
                while(rs.next()){
                    hadir="0";pagi="0";siang="0";malam="0";tepatwaktu="0";toleransi="0";terlambat1="0";terlambat2="0";keterlambatan="0";durasi="0"; 
                    wajibmasuk=0;
                    if(rs.getString("wajibmasuk").equals("-1")){
                        wajibmasuk=0;
                    }else if(rs.getString("wajibmasuk").equals("-2")){
                        wajibmasuk=jumlahhari-4;
                    }else if(rs.getString("wajibmasuk").equals("-3")){
                        wajibmasuk=jumlahhari-2-liburhariraya;
                    }else if(rs.getString("wajibmasuk").equals("-4")){
                        wajibmasuk=jumlahhari-liburakhad;
                    }else if(rs.getString("wajibmasuk").equals("-5")){
                        wajibmasuk=Sequel.cariInteger("select (if(h1='',0,1)+if(h2='',0,1)+if(h3='',0,1)+if(h4='',0,1)+if(h5='',0,1)+"
                                      +"if(h6='',0,1)+if(h7='',0,1)+if(h8='',0,1)+if(h9='',0,1)+if(h10='',0,1)+"
                                      +"if(h11='',0,1)+if(h12='',0,1)+if(h13='',0,1)+if(h14='',0,1)+if(h15='',0,1)+"
                                      +"if(h16='',0,1)+if(h17='',0,1)+if(h18='',0,1)+if(h19='',0,1)+if(h20='',0,1)+"
                                      +"if(h21='',0,1)+if(h22='',0,1)+if(h23='',0,1)+if(h24='',0,1)+if(h25='',0,1)+"
                                      +"if(h26='',0,1)+if(h27='',0,1)+if(h28='',0,1)+if(h29='',0,1)+if(h30='',0,1)+"
                                      +"if(h31='',0,1)) from jadwal_pegawai where id='"+rs.getString("id")+"' and "
                                      +"tahun='"+ThnCari.getSelectedItem().toString()+"' and bulan='"+BlnCari.getSelectedItem().toString()+"'");
                    }else if(!rs.getString("wajibmasuk").equals("0")){
                        wajibmasuk=rs.getInt("wajibmasuk");
                    }else if(!(rs.getString("wajibmasuk").equals("0"))){
                        wajibmasuk=jumlahhari-liburakhad-liburhariraya;
                    }

                    ps2=koneksi.prepareStatement(
                        "select count(rekap_presensi.id) from rekap_presensi where rekap_presensi.id=?  "+
                        "and rekap_presensi.jam_datang like ?");
                    try {
                        ps2.setString(1,rs.getString(4));
                        ps2.setString(2,"%"+ThnCari.getSelectedItem()+"-"+BlnCari.getSelectedItem()+"%");
                        rs2=ps2.executeQuery();
                        rs2.last();
                        if(rs2.getRow()>0){
                            hadir=rs2.getString(1);
                        } 
                    } catch (Exception e) {
                        System.out.println("Notif 2 : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }
                                       
                    ps2=koneksi.prepareStatement(
                        "select count(rekap_presensi.id) from rekap_presensi where rekap_presensi.id=? and rekap_presensi.shift like '%Siang%' "+
                        "and rekap_presensi.jam_datang like ?");
                    try {
                        ps2.setString(1,rs.getString(4));
                        ps2.setString(2,"%"+ThnCari.getSelectedItem()+"-"+BlnCari.getSelectedItem()+"%");
                        rs2=ps2.executeQuery();
                        rs2.last();
                        if(rs2.getRow()>0){
                            siang=rs2.getString(1);
                        }
                    } catch (Exception e) {
                        System.out.println("Notif 2 : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }

                    ps2=koneksi.prepareStatement(
                        "select count(rekap_presensi.id) from rekap_presensi where rekap_presensi.id=? and rekap_presensi.shift like '%Pagi%' "+
                        "and rekap_presensi.jam_datang like ?");
                    try {
                        ps2.setString(1,rs.getString(4));
                        ps2.setString(2,"%"+ThnCari.getSelectedItem()+"-"+BlnCari.getSelectedItem()+"%");
                        rs2=ps2.executeQuery();
                        rs2.last();
                        if(rs2.getRow()>0){
                            pagi=rs2.getString(1);
                        } 
                    } catch (Exception e) {
                        System.out.println("Notif 2 : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }    

                    ps2=koneksi.prepareStatement(
                        "select count(rekap_presensi.id) from rekap_presensi where rekap_presensi.id=? and rekap_presensi.shift like '%Malam%' "+
                        "and rekap_presensi.jam_datang like ?");
                    try {
                        ps2.setString(1,rs.getString(4));
                        ps2.setString(2,"%"+ThnCari.getSelectedItem()+"-"+BlnCari.getSelectedItem()+"%");
                        rs2=ps2.executeQuery();
                        rs2.last();
                        if(rs2.getRow()>0){
                            malam=rs2.getString(1);
                        } 
                    } catch (Exception e) {
                        System.out.println("Notif 2 : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }
                                       

                    ps2=koneksi.prepareStatement(
                        "select count(rekap_presensi.id) from rekap_presensi where rekap_presensi.id=? and rekap_presensi.status like '%Tepat Waktu%' "+
                        "and rekap_presensi.jam_datang like ?");
                    try {
                        ps2.setString(1,rs.getString(4));
                        ps2.setString(2,"%"+ThnCari.getSelectedItem()+"-"+BlnCari.getSelectedItem()+"%");                
                        rs2=ps2.executeQuery();
                        rs2.last();
                        if(rs2.getRow()>0){
                            tepatwaktu=rs2.getString(1);
                        }
                    } catch (Exception e) {
                        System.out.println("Notif 2 : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }
                        

                    ps2=koneksi.prepareStatement(
                        "select count(rekap_presensi.id) from rekap_presensi where rekap_presensi.id=? and rekap_presensi.status like '%Terlambat Toleransi%' "+
                        "and rekap_presensi.jam_datang like ?");
                    try {
                        ps2.setString(1,rs.getString(4));
                        ps2.setString(2,"%"+ThnCari.getSelectedItem()+"-"+BlnCari.getSelectedItem()+"%");                
                        rs2=ps2.executeQuery();
                        rs2.last();
                        if(rs2.getRow()>0){
                            toleransi=rs2.getString(1);
                        }
                    } catch (Exception e) {
                        System.out.println("Notif 2 : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }
                        
                    ps2=koneksi.prepareStatement(
                        "select count(rekap_presensi.id) from rekap_presensi where rekap_presensi.id=? and rekap_presensi.status like '%Terlambat I%' "+
                        "and rekap_presensi.jam_datang like ?");
                    try {
                        ps2.setString(1,rs.getString(4));
                        ps2.setString(2,"%"+ThnCari.getSelectedItem()+"-"+BlnCari.getSelectedItem()+"%");                
                        rs2=ps2.executeQuery();
                        rs2.last();
                        if(rs2.getRow()>0){
                            terlambat1=rs2.getString(1);
                        }
                    } catch (Exception e) {
                        System.out.println("Notif 2 : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }

                    ps2=koneksi.prepareStatement(
                        "select count(rekap_presensi.id) from rekap_presensi where rekap_presensi.id=? and rekap_presensi.status like '%Terlambat II%' "+
                        "and rekap_presensi.jam_datang like ?");
                    try {
                        ps2.setString(1,rs.getString(4));
                        ps2.setString(2,"%"+ThnCari.getSelectedItem()+"-"+BlnCari.getSelectedItem()+"%");                
                        rs2=ps2.executeQuery();
                        rs2.last();
                        if(rs2.getRow()>0){
                            terlambat2=rs2.getString(1);
                        }
                    } catch (Exception e) {
                        System.out.println("Notif 2 : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }   
                    
                    ps2=koneksi.prepareStatement(
                        "select concat(round((sum(TIME_TO_SEC(rekap_presensi.keterlambatan))-mod(sum(TIME_TO_SEC(rekap_presensi.keterlambatan)),3600))/3600),':',round((mod(sum(TIME_TO_SEC(rekap_presensi.keterlambatan)),3600)-mod(mod(sum(TIME_TO_SEC(rekap_presensi.keterlambatan)),3600),60))/60),':',round(mod(mod(sum(TIME_TO_SEC(rekap_presensi.keterlambatan)),3600),60))) from rekap_presensi where rekap_presensi.id=? and rekap_presensi.jam_datang like ?");
                    try {
                        ps2.setString(1,rs.getString(4));
                        ps2.setString(2,"%"+ThnCari.getSelectedItem()+"-"+BlnCari.getSelectedItem()+"%");                
                        rs2=ps2.executeQuery();
                        rs2.last();
                        if(rs2.getRow()>0){
                            keterlambatan=rs2.getString(1);
                        }
                        
                        if(keterlambatan==null){
                            keterlambatan="00:00:00";
                        }
                    } catch (Exception e) {
                        System.out.println("Notif 2 : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }

                    ps2=koneksi.prepareStatement(
                        "select concat(round((sum(TIME_TO_SEC(rekap_presensi.durasi))-mod(sum(TIME_TO_SEC(rekap_presensi.durasi)),3600))/3600),':',round((mod(sum(TIME_TO_SEC(rekap_presensi.durasi)),3600)-mod(mod(sum(TIME_TO_SEC(rekap_presensi.durasi)),3600),60))/60),':',round(mod(mod(sum(TIME_TO_SEC(rekap_presensi.durasi)),3600),60))) from rekap_presensi where rekap_presensi.id=? and rekap_presensi.jam_datang like ?");
                    try {
                        ps2.setString(1,rs.getString(4));
                        ps2.setString(2,"%"+ThnCari.getSelectedItem()+"-"+BlnCari.getSelectedItem()+"%");                
                        rs2=ps2.executeQuery();
                        rs2.last();
                        if(rs2.getRow()>0){
                            durasi=rs2.getString(1);
                        }
                        
                        if(durasi==null){
                            durasi="00:00:00";
                        }
                    } catch (Exception e) {
                        System.out.println("Notif 2 : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }
                    
                    terlambat3=Valid.SetAngka2(Double.parseDouble(terlambat1)-Double.parseDouble(terlambat2));

                    tabMode.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),hadir,pagi,siang,malam,tepatwaktu,toleransi,terlambat3,terlambat2,keterlambatan,durasi,wajibmasuk,Math.round((Double.parseDouble(hadir)/wajibmasuk)*100)+" %"
                    });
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
        }catch(SQLException e){
            System.out.println("Notifikasi : "+e);
        }
        LCount.setText(""+tabMode.getRowCount());
    }
    
    private  void loadTahun(){
        Valid.LoadTahun(ThnCari);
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
