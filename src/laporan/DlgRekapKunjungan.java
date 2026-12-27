package laporan;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.validasi;
import fungsi.akses;
import fungsi.koneksiDB;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.event.KeyEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;

public class DlgRekapKunjungan extends javax.swing.JDialog {
    private final validasi Valid=new validasi();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private final Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0,kolom=0;
    private String tahun="";
    private boolean berhasil=true;
    private final Set<String> polijiwa=new HashSet<>();
    private final ObjectMapper mapper = new ObjectMapper();
    private JsonNode root,response;
    private FileReader myObj;
    private FileWriter fileWriter;
    private StringBuilder iyembuilder;
    private File file;
    private static final String[] NAMABULAN={"-01 Januari","-02 Februari","-03 Maret","-04 April","-05 Mei","-06 Juni","-07 Juli","-08 Agustus","-09 September","-10 Oktober","-11 November","-12 Desember"};
    private static final String JUDUL =
            "<tr class='isi'>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='3%' rowspan='4'>NO.</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='16%' rowspan='4'>BULAN</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='54%' colspan='8'>JUMLAH KUNJUNGAN</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='27%' colspan='4'>KUNJUNGAN GANGGUAN JIWA</td>"+
            "</tr>"+
            "<tr class='isi'>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='4'>RAWAT JALAN</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='4'>RAWAT INAP</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='4'>JUMLAH</td>"+
            "</tr>"+
            "<tr class='isi'>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='2'>Baru</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='2'>Lama</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='2'>Baru</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='2'>Lama</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='2'>Baru</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='2'>Lama</td>"+
            "</tr>"+
            "<tr class='isi'>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>L</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>P</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>L</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>P</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>L</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>P</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>L</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>P</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>L</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>P</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>L</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>P</td>"+
            "</tr>"+
            "<tr class='isi'>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>1</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>2</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>3</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>4</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>5</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>6</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>7</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>8</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>9</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>10</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>11</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>12</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>13</td>"+
                "<td valign='middle' bgcolor='#FFFAFA' align='center'>14</td>"+
            "</tr>";

    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public DlgRekapKunjungan(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();


        HTMLEditorKit kit = new HTMLEditorKit();
        LoadHTML.setEditable(true);
        LoadHTML.setEditorKit(kit);
        StyleSheet styleSheet = kit.getStyleSheet();
        styleSheet.addRule(
                ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi2 td{font: 8.5px tahoma;height:12px;background: #ffffff;color:#323232;}"+
                ".isi3 td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"
        );
        Document doc = kit.createDefaultDocument();
        LoadHTML.setDocument(doc);

        Valid.LoadTahun(ThnCari);
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Kd2 = new widget.TextBox();
        internalFrame1 = new widget.InternalFrame();
        panelisi1 = new widget.panelisi();
        label11 = new widget.Label();
        ThnCari = new widget.ComboBox();
        btnCari = new widget.Button();
        label9 = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        Scroll = new widget.ScrollPane();
        LoadHTML = new widget.editorpane();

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Rekap Kunjungan Per Bulan ( Non Batal ) ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tahun  :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(50, 23));
        panelisi1.add(label11);

        ThnCari.setName("ThnCari"); // NOI18N
        ThnCari.setPreferredSize(new java.awt.Dimension(85, 23));
        panelisi1.add(ThnCari);

        btnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        btnCari.setMnemonic('2');
        btnCari.setToolTipText("Alt+2");
        btnCari.setName("btnCari"); // NOI18N
        btnCari.setPreferredSize(new java.awt.Dimension(28, 23));
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });
        btnCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnCariKeyPressed(evt);
            }
        });
        panelisi1.add(btnCari);

        label9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label9.setName("label9"); // NOI18N
        label9.setPreferredSize(new java.awt.Dimension(100, 30));
        panelisi1.add(label9);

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

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N
        Scroll.setViewportView(LoadHTML);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents
/*
private void KdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TKdKeyPressed
    Valid.pindah(evt,BtnCari,Nm);
}//GEN-LAST:event_TKdKeyPressed
*/

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        if(ceksukses==false){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try {

                File g = new File("file2.css");
                BufferedWriter bg = new BufferedWriter(new FileWriter(g));
                bg.write(
                        ".isi td{border-right: 1px solid #e2e7dd;font: 11px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                        ".isi2 td{font: 11px tahoma;height:12px;background: #ffffff;color:#323232;}"+
                        ".isi3 td{border-right: 1px solid #e2e7dd;font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                        ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"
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
                        f = new File("rekapkunjungan.html");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                    "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                        "<tr class='isi2'>"+
                                            "<td valign='top' align='center'>"+
                                                "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                                "<font size='2' face='Tahoma'>REKAP KUNJUNGAN TAHUN "+ThnCari.getSelectedItem()+" <br><br></font>"+
                                            "</td>"+
                                       "</tr>"+
                                    "</table>")
                        );
                        bw.close();
                        Desktop.getDesktop().browse(f.toURI());
                        break;
                    case "Laporan 2 (WPS)":
                        f = new File("rekapkunjungan.wps");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                    "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                        "<tr class='isi2'>"+
                                            "<td valign='top' align='center'>"+
                                                "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                                "<font size='2' face='Tahoma'>REKAP KUNJUNGAN TAHUN "+ThnCari.getSelectedItem()+" <br><br></font>"+
                                            "</td>"+
                                       "</tr>"+
                                    "</table>")
                        );
                        bw.close();
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 3 (Excel)":
                        f = new File("rekapkunjungan.xls");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                    "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                        "<tr class='isi2'>"+
                                            "<td valign='top' align='center'>"+
                                                "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                                "<font size='2' face='Tahoma'>REKAP KUNJUNGAN TAHUN "+ThnCari.getSelectedItem()+" <br><br></font>"+
                                            "</td>"+
                                       "</tr>"+
                                    "</table>")
                        );
                        bw.close();
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 4 (CSV)":
                        f = new File("rekapkunjungan.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(LoadHTML.getText().replaceAll("\\s+"," ").replaceAll("\\s*</td>\\s*<td[^>]*>\\s*","\";\"").replaceAll("\\s*<tr[^>]*>\\s*<td[^>]*>\\s*","\"").replaceAll("\\s*</td>\\s*</tr>","\"\n").replaceAll("<br>"," ").replaceAll("<[^>]*>","").replaceAll("&nbsp;|&#160;"," ").replaceAll("&lt;","<").replaceAll("&gt;",">").replaceAll("&quot;","\"\"").replaceAll("&amp;","&").trim());
                        bw.close();
                        Valid.panggilUrl2(f.toString());
                        break;
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }

            this.setCursor(Cursor.getDefaultCursor());
        }else{
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,ThnCari,BtnKeluar);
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

private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
    runBackground(() ->prosesCari());
}//GEN-LAST:event_btnCariActionPerformed

private void btnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            btnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, ThnCari, BtnPrint);
        }
}//GEN-LAST:event_btnCariKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        runBackground(() ->prosesCari2());
    }//GEN-LAST:event_formWindowOpened

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgRekapKunjungan dialog = new DlgRekapKunjungan(new javax.swing.JFrame(), true);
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
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.TextBox Kd2;
    private widget.editorpane LoadHTML;
    private widget.ScrollPane Scroll;
    private widget.ComboBox ThnCari;
    private widget.Button btnCari;
    private widget.InternalFrame internalFrame1;
    private widget.Label label11;
    private widget.Label label9;
    private widget.panelisi panelisi1;
    // End of variables declaration//GEN-END:variables

    private void unduhData() {
        try{
            berhasil=true;
            file=new File("./cache/rekapkunjungan"+tahun+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            polijiwa.clear();
            ps=koneksi.prepareStatement("select poliklinik.kd_poli,poliklinik.nm_poli from poliklinik");
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    if(String.valueOf(rs.getString("nm_poli")).toLowerCase().contains("jiwa")){
                        polijiwa.add(rs.getString("kd_poli").toLowerCase());
                    }
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
                berhasil=false;
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement(
                "select straight_join month(reg_periksa.tgl_registrasi) as bulan,pasien.jk,reg_periksa.status_lanjut,reg_periksa.stts_daftar,reg_periksa.kd_poli,count(reg_periksa.no_rawat) as jumlah "+
                "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                "where reg_periksa.tgl_registrasi between ? and ? and reg_periksa.stts<>'Batal' "+
                "group by month(reg_periksa.tgl_registrasi),pasien.jk,reg_periksa.status_lanjut,reg_periksa.stts_daftar,reg_periksa.kd_poli"
            );
            try {
                ps.setString(1,tahun+"-01-01");
                ps.setString(2,tahun+"-12-31");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"Bulan\":\"").append(rs.getString("bulan")).append("\",\"JK\":\"").append(rs.getString("jk")).append("\",\"Status\":\"").append(rs.getString("status_lanjut")).append("\",\"Daftar\":\"").append(rs.getString("stts_daftar")).append("\",\"Jiwa\":\"").append((polijiwa.contains(String.valueOf(rs.getString("kd_poli")).toLowerCase())?"Ya":"Tidak")).append("\",\"Jumlah\":\"").append(rs.getString("jumlah")).append("\"},");
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
                berhasil=false;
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
            fileWriter.write("{\"rekapkunjungan\":["+iyembuilder+"]}");
            fileWriter.flush();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
            berhasil=false;
        }finally{
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
            if(berhasil==false){
                file.delete();
            }
        }
    }

    private void prosesCari() {
        try {
            berhasil=true;
            tahun=ThnCari.getSelectedItem().toString();
            if((new File("./cache/rekapkunjungan"+tahun+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapkunjungan"+tahun+".iyem")>60)){
                unduhData();
            }

            int[][] jumlah = new int[13][13];
            myObj = new FileReader("./cache/rekapkunjungan"+tahun+".iyem");
            root = mapper.readTree(myObj);
            myObj.close();
            response = root.path("rekapkunjungan");
            if(response.isArray()){
                for(JsonNode list:response){
                    i=list.path("Bulan").asInt();
                    kolom=(list.path("JK").asText().equals("L")?1:(list.path("JK").asText().equals("P")?2:0));
                    if((kolom>0)&&(list.path("Daftar").asText().equals("Baru")||list.path("Daftar").asText().equals("Lama"))){
                        if(list.path("Daftar").asText().equals("Lama")){
                            kolom=kolom+2;
                        }
                        if(list.path("Jiwa").asText().equals("Ya")){
                            jumlah[i][kolom+8]=jumlah[i][kolom+8]+list.path("Jumlah").asInt();
                        }
                        if(list.path("Status").asText().equals("Ranap")){
                            kolom=kolom+4;
                        }
                        jumlah[i][kolom]=jumlah[i][kolom]+list.path("Jumlah").asInt();
                    }
                }
            }else{
                berhasil=false;
            }

            StringBuilder htmlContent = new StringBuilder();
            htmlContent.append(JUDUL);
            for(i=1;i<=12;i++){
                htmlContent.append("<tr class='isi'>").
                                append("<td valign='middle' align='center'>").append(i).append("</td>").
                                append("<td valign='middle' align='left'>").append(tahun).append(NAMABULAN[i-1]).append("</td>");
                for(kolom=1;kolom<=12;kolom++){
                    htmlContent.append("<td valign='middle' align='center'>").append(jumlah[i][kolom]).append("</td>");
                }
                htmlContent.append("</tr>");
            }
            LoadHTML.setText(
                    "<html>"+
                      "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                       htmlContent.toString()+
                      "</table>"+
                    "</html>");
            htmlContent=null;
        } catch (Exception e) {
            System.out.println("Notif : "+e);
            berhasil=false;
        } finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            if(berhasil==false){
                new File("./cache/rekapkunjungan"+tahun+".iyem").delete();
            }
            response = null;
            root = null;
        }
    }

    private void prosesCari2() {
        try {
            StringBuilder htmlContent = new StringBuilder();
            htmlContent.append(JUDUL);
            LoadHTML.setText(
                    "<html>"+
                      "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                       htmlContent.toString()+
                      "</table>"+
                    "</html>");
            htmlContent=null;
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
    }

    public void isCek(){
        BtnPrint.setEnabled(akses.getrekap_kunjungan());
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
