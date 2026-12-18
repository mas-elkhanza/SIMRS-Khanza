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
public final class PCRAICRACariICRA extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private DefaultTableModel tabModeAreaData;
    private DefaultTableModel tabModePengendalianData;
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps;
    private ResultSet rs;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;

    /** Creates new form DlgPenyakit
     * @param parent
     * @param modal */
    public PCRAICRACariICRA(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(10,2);
        setSize(900,250);

        tabMode=new DefaultTableModel(null,new Object[]{
            "No.ICRA","No.PCRA","Nama Proyek","Lokasi Proyek","Pelaksana","Mulai","Selesai","Uraian Pekerjaan","Tgl.Pengkajian","Lokasi/Ruang Sekitar",
            "Rute Pekerja/Material","Jam Mulai","Jam Selesai","Waktu Kerja","Area Beroperasi","Keterangan Operasi","Kode Risiko","Risiko Pasien",
            "Kode Aktivitas","Tipe Pekerjaan","Kode Kewaspadaan","Kelas ICRA","Perlu Izin","Alasan Penetapan Kelas","Keputusan","Persyaratan/Catatan",
            "NIP Pemohon","Pemohon","NIP IPSRS","IPSRS","NIP K3RS","K3RS","NIP PPI","Tim PPI","NIP Manajemen","Manajemen"
            }){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbKamar.setModel(tabMode);
        tbKamar.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbKamar.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 36; i++) {
            TableColumn column = tbKamar.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(95);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(70);
            }else if(i==6){
                column.setPreferredWidth(70);
            }else if(i==7){
                column.setPreferredWidth(220);
            }else if(i==8){
                column.setPreferredWidth(125);
            }else if(i==9){
                column.setPreferredWidth(150);
            }else if(i==10){
                column.setPreferredWidth(150);
            }else if(i==11){
                column.setPreferredWidth(60);
            }else if(i==12){
                column.setPreferredWidth(60);
            }else if(i==13){
                column.setPreferredWidth(70);
            }else if(i==14){
                column.setPreferredWidth(85);
            }else if(i==15){
                column.setPreferredWidth(130);
            }else if(i==16){
                column.setPreferredWidth(70);
            }else if(i==17){
                column.setPreferredWidth(110);
            }else if(i==18){
                column.setPreferredWidth(78);
            }else if(i==19){
                column.setPreferredWidth(220);
            }else if(i==20){
                column.setPreferredWidth(100);
            }else if(i==21){
                column.setPreferredWidth(80);
            }else if(i==22){
                column.setPreferredWidth(60);
            }else if(i==23){
                column.setPreferredWidth(200);
            }else if(i==24){
                column.setPreferredWidth(170);
            }else if(i==25){
                column.setPreferredWidth(200);
            }else if(i==26){
                column.setPreferredWidth(90);
            }else if(i==27){
                column.setPreferredWidth(140);
            }else if(i==28){
                column.setPreferredWidth(90);
            }else if(i==29){
                column.setPreferredWidth(140);
            }else if(i==30){
                column.setPreferredWidth(90);
            }else if(i==31){
                column.setPreferredWidth(140);
            }else if(i==32){
                column.setPreferredWidth(90);
            }else if(i==33){
                column.setPreferredWidth(140);
            }else if(i==34){
                column.setPreferredWidth(90);
            }else if(i==35){
                column.setPreferredWidth(140);
            }
        }
        tbKamar.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeAreaData=new DefaultTableModel(null,new Object[]{"Kode","Lokasi/Kelompok Risiko Area","Keterangan"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbAreaData.setModel(tabModeAreaData);
        tbAreaData.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbAreaData.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (int i = 0; i < 3; i++) {
            TableColumn column = tbAreaData.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(215);
            }else if(i==2){
                column.setPreferredWidth(215);
            }
        }
        tbAreaData.setDefaultRenderer(Object.class, new WarnaTable());

        tabModePengendalianData=new DefaultTableModel(null,new Object[]{"Kode","Tindakan Pengendalian","Rencana","PIC"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbPengendalianData.setModel(tabModePengendalianData);
        tbPengendalianData.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPengendalianData.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (int i = 0; i < 4; i++) {
            TableColumn column = tbPengendalianData.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(160);
            }else if(i==2){
                column.setPreferredWidth(170);
            }else if(i==3){
                column.setPreferredWidth(100);
            }
        }
        tbPengendalianData.setDefaultRenderer(Object.class, new WarnaTable());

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
        jLabelICRAData = new widget.Label();
        TNoICRAData = new widget.TextBox();
        TNamaProyekData = new widget.TextBox();
        scrollRelasiData = new widget.ScrollPane();
        FormRelasiData = new widget.PanelBiasa();
        scrollAreaData = new widget.ScrollPane();
        tbAreaData = new widget.Table();
        scrollPengendalianData = new widget.ScrollPane();
        tbPengendalianData = new widget.Table();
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Pengkajian Risiko Pengendalian Infeksi/ICRA ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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

        jLabelICRAData.setText("No.ICRA :");
        jLabelICRAData.setName("jLabelICRAData"); // NOI18N
        jLabelICRAData.setPreferredSize(new java.awt.Dimension(60, 23));
        FormMenu.add(jLabelICRAData);

        TNoICRAData.setEditable(false);
        TNoICRAData.setHighlighter(null);
        TNoICRAData.setName("TNoICRAData"); // NOI18N
        TNoICRAData.setPreferredSize(new java.awt.Dimension(120, 23));
        FormMenu.add(TNoICRAData);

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
        FormRelasiData.setPreferredSize(new java.awt.Dimension(440, 420));
        FormRelasiData.setLayout(new java.awt.GridLayout(2, 1, 1, 1));

        scrollAreaData.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Area Berisiko : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        scrollAreaData.setName("scrollAreaData"); // NOI18N
        scrollAreaData.setOpaque(true);

        tbAreaData.setName("tbAreaData"); // NOI18N
        scrollAreaData.setViewportView(tbAreaData);

        FormRelasiData.add(scrollAreaData);

        scrollPengendalianData.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Rencana Pengendalian : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        scrollPengendalianData.setName("scrollPengendalianData"); // NOI18N
        scrollPengendalianData.setOpaque(true);

        tbPengendalianData.setName("tbPengendalianData"); // NOI18N
        scrollPengendalianData.setViewportView(tbPengendalianData);

        FormRelasiData.add(scrollPengendalianData);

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
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "01-12-2026" }));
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
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "01-12-2026" }));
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
        LCount.setPreferredSize(new java.awt.Dimension(50, 23));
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

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            PCRAICRACariICRA dialog = new PCRAICRACariICRA(new javax.swing.JFrame(), true);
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
    private widget.TextBox TNoICRAData;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabelICRAData;
    private widget.Label label10;
    private widget.Label label9;
    private widget.panelisi panelisi3;
    private widget.ScrollPane scrollAreaData;
    private widget.ScrollPane scrollPengendalianData;
    private widget.ScrollPane scrollRelasiData;
    private widget.Table tbAreaData;
    private widget.Table tbKamar;
    private widget.Table tbPengendalianData;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        Valid.tabelKosong(tabModeAreaData);
        Valid.tabelKosong(tabModePengendalianData);
        TNoICRAData.setText("");
        TNamaProyekData.setText("");
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                    "select pcra_icra_pengkajian_risiko_infeksi.no_icra,pcra_icra_pengkajian_risiko_infeksi.no_pcra,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_pengkajian_risiko_prakonstruksi.deskripsi_pekerjaan,pcra_icra_pengkajian_risiko_infeksi.tanggal_pengkajian,"+
                    "pcra_icra_pengkajian_risiko_infeksi.lokasi_sekitar,pcra_icra_pengkajian_risiko_infeksi.rute_pekerja,pcra_icra_pengkajian_risiko_infeksi.jam_mulai,"+
                    "pcra_icra_pengkajian_risiko_infeksi.jam_selesai,pcra_icra_pengkajian_risiko_infeksi.waktu_kerja,pcra_icra_pengkajian_risiko_infeksi.area_tetap_beroperasi,"+
                    "pcra_icra_pengkajian_risiko_infeksi.keterangan_operasi,pcra_icra_pengkajian_risiko_infeksi.kode_kelas_risiko,pcra_icra_kelas_risiko_pencegahan.nama_kelas,"+
                    "pcra_icra_pengkajian_risiko_infeksi.kode_aktivitas,pcra_icra_jenis_aktivitas_proyek.nama_aktivitas,pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan,"+
                    "pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_pengkajian_risiko_infeksi.alasan_kelas,pcra_icra_pengkajian_risiko_infeksi.keputusan,"+
                    "pcra_icra_pengkajian_risiko_infeksi.persyaratan,pcra_icra_pengkajian_risiko_infeksi.nik_pemohon,pemohon.nama as nama_pemohon,pcra_icra_pengkajian_risiko_infeksi.nik_ipsrs,"+
                    "ipsrs.nama as nama_ipsrs,pcra_icra_pengkajian_risiko_infeksi.nik_k3rs,k3rs.nama as nama_k3rs,pcra_icra_pengkajian_risiko_infeksi.nik_ppi,ppi.nama as nama_ppi,"+
                    "pcra_icra_pengkajian_risiko_infeksi.nik_manajemen,manajemen.nama as nama_manajemen from pcra_icra_pengkajian_risiko_infeksi "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                    "inner join pcra_icra_kelas_risiko_pencegahan on pcra_icra_kelas_risiko_pencegahan.kode_kelas=pcra_icra_pengkajian_risiko_infeksi.kode_kelas_risiko "+
                    "inner join pcra_icra_jenis_aktivitas_proyek on pcra_icra_jenis_aktivitas_proyek.kode_aktivitas=pcra_icra_pengkajian_risiko_infeksi.kode_aktivitas "+
                    "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan "+
                    "inner join pegawai as pemohon on pemohon.nik=pcra_icra_pengkajian_risiko_infeksi.nik_pemohon "+
                    "inner join pegawai as ipsrs on ipsrs.nik=pcra_icra_pengkajian_risiko_infeksi.nik_ipsrs inner join pegawai as k3rs on k3rs.nik=pcra_icra_pengkajian_risiko_infeksi.nik_k3rs "+
                    "inner join pegawai as ppi on ppi.nik=pcra_icra_pengkajian_risiko_infeksi.nik_ppi inner join pegawai as manajemen on manajemen.nik=pcra_icra_pengkajian_risiko_infeksi.nik_manajemen "+
                    "where pcra_icra_pengkajian_risiko_infeksi.keputusan<>'Ditunda' and pcra_icra_pengkajian_risiko_infeksi.tanggal_pengkajian between ? and ? "+
                    "order by pcra_icra_pengkajian_risiko_infeksi.tanggal_pengkajian desc"
                );
            }else{
                ps=koneksi.prepareStatement(
                    "select pcra_icra_pengkajian_risiko_infeksi.no_icra,pcra_icra_pengkajian_risiko_infeksi.no_pcra,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_pengkajian_risiko_prakonstruksi.deskripsi_pekerjaan,pcra_icra_pengkajian_risiko_infeksi.tanggal_pengkajian,"+
                    "pcra_icra_pengkajian_risiko_infeksi.lokasi_sekitar,pcra_icra_pengkajian_risiko_infeksi.rute_pekerja,pcra_icra_pengkajian_risiko_infeksi.jam_mulai,"+
                    "pcra_icra_pengkajian_risiko_infeksi.jam_selesai,pcra_icra_pengkajian_risiko_infeksi.waktu_kerja,pcra_icra_pengkajian_risiko_infeksi.area_tetap_beroperasi,"+
                    "pcra_icra_pengkajian_risiko_infeksi.keterangan_operasi,pcra_icra_pengkajian_risiko_infeksi.kode_kelas_risiko,pcra_icra_kelas_risiko_pencegahan.nama_kelas,"+
                    "pcra_icra_pengkajian_risiko_infeksi.kode_aktivitas,pcra_icra_jenis_aktivitas_proyek.nama_aktivitas,pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan,"+
                    "pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_pengkajian_risiko_infeksi.alasan_kelas,pcra_icra_pengkajian_risiko_infeksi.keputusan,"+
                    "pcra_icra_pengkajian_risiko_infeksi.persyaratan,pcra_icra_pengkajian_risiko_infeksi.nik_pemohon,pemohon.nama as nama_pemohon,pcra_icra_pengkajian_risiko_infeksi.nik_ipsrs,"+
                    "ipsrs.nama as nama_ipsrs,pcra_icra_pengkajian_risiko_infeksi.nik_k3rs,k3rs.nama as nama_k3rs,pcra_icra_pengkajian_risiko_infeksi.nik_ppi,ppi.nama as nama_ppi,"+
                    "pcra_icra_pengkajian_risiko_infeksi.nik_manajemen,manajemen.nama as nama_manajemen from pcra_icra_pengkajian_risiko_infeksi "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                    "inner join pcra_icra_kelas_risiko_pencegahan on pcra_icra_kelas_risiko_pencegahan.kode_kelas=pcra_icra_pengkajian_risiko_infeksi.kode_kelas_risiko "+
                    "inner join pcra_icra_jenis_aktivitas_proyek on pcra_icra_jenis_aktivitas_proyek.kode_aktivitas=pcra_icra_pengkajian_risiko_infeksi.kode_aktivitas "+
                    "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan "+
                    "inner join pegawai as pemohon on pemohon.nik=pcra_icra_pengkajian_risiko_infeksi.nik_pemohon "+
                    "inner join pegawai as ipsrs on ipsrs.nik=pcra_icra_pengkajian_risiko_infeksi.nik_ipsrs inner join pegawai as k3rs on k3rs.nik=pcra_icra_pengkajian_risiko_infeksi.nik_k3rs "+
                    "inner join pegawai as ppi on ppi.nik=pcra_icra_pengkajian_risiko_infeksi.nik_ppi inner join pegawai as manajemen on manajemen.nik=pcra_icra_pengkajian_risiko_infeksi.nik_manajemen "+
                    "where pcra_icra_pengkajian_risiko_infeksi.keputusan<>'Ditunda' and pcra_icra_pengkajian_risiko_infeksi.tanggal_pengkajian between ? and ? "+
                    "and (pcra_icra_pengkajian_risiko_infeksi.no_icra like ? or pcra_icra_pengkajian_risiko_infeksi.no_pcra like ? or pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ? or pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek like ? or pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek like ?) "+
                    "order by pcra_icra_pengkajian_risiko_infeksi.tanggal_pengkajian desc"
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
                        rs.getString("no_icra"),rs.getString("no_pcra"),rs.getString("nama_proyek"),rs.getString("lokasi_proyek"),rs.getString("pelaksana_proyek"),
                        rs.getString("mulai_proyek"),rs.getString("perkiraan_selesai"),rs.getString("deskripsi_pekerjaan"),rs.getString("tanggal_pengkajian"),
                        rs.getString("lokasi_sekitar"),rs.getString("rute_pekerja"),rs.getString("jam_mulai"),rs.getString("jam_selesai"),rs.getString("waktu_kerja"),
                        rs.getString("area_tetap_beroperasi"),rs.getString("keterangan_operasi"),rs.getString("kode_kelas_risiko"),rs.getString("nama_kelas"),
                        rs.getString("kode_aktivitas"),rs.getString("nama_aktivitas"),rs.getString("kode_kewaspadaan"),rs.getString("nama_kewaspadaan"),
                        rs.getString("perlu_izin"),rs.getString("alasan_kelas"),rs.getString("keputusan"),rs.getString("persyaratan"),rs.getString("nik_pemohon"),
                        rs.getString("nama_pemohon"),rs.getString("nik_ipsrs"),rs.getString("nama_ipsrs"),rs.getString("nik_k3rs"),rs.getString("nama_k3rs"),
                        rs.getString("nik_ppi"),rs.getString("nama_ppi"),rs.getString("nik_manajemen"),rs.getString("nama_manajemen")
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
            TNoICRAData.setText(tbKamar.getValueAt(tbKamar.getSelectedRow(),0).toString());
            TNamaProyekData.setText(tbKamar.getValueAt(tbKamar.getSelectedRow(),2).toString());
            try {
                Valid.tabelKosong(tabModeAreaData);
                ps=koneksi.prepareStatement(
                    "select pcra_icra_lokasi_kelompok_risiko_area.kode_area,pcra_icra_lokasi_kelompok_risiko_area.nama_area,pcra_icra_pengkajian_risiko_infeksi_area.keterangan "+
                    "from pcra_icra_lokasi_kelompok_risiko_area inner join pcra_icra_pengkajian_risiko_infeksi_area on pcra_icra_pengkajian_risiko_infeksi_area.kode_area=pcra_icra_lokasi_kelompok_risiko_area.kode_area "+
                    "where pcra_icra_pengkajian_risiko_infeksi_area.no_icra=?"
                );
                try {
                    ps.setString(1,tbKamar.getValueAt(tbKamar.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        tabModeAreaData.addRow(new Object[]{rs.getString("kode_area"),rs.getString("nama_area"),rs.getString("keterangan")});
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
                Valid.tabelKosong(tabModePengendalianData);
                ps=koneksi.prepareStatement(
                    "select pcra_icra_tindakan_pengendalian.kode_pengendalian,pcra_icra_tindakan_pengendalian.nama_pengendalian,pcra_icra_pengkajian_risiko_infeksi_pengendalian.rencana,pcra_icra_pengkajian_risiko_infeksi_pengendalian.pic "+
                    "from pcra_icra_tindakan_pengendalian inner join pcra_icra_pengkajian_risiko_infeksi_pengendalian on pcra_icra_pengkajian_risiko_infeksi_pengendalian.kode_pengendalian=pcra_icra_tindakan_pengendalian.kode_pengendalian "+
                    "where pcra_icra_pengkajian_risiko_infeksi_pengendalian.no_icra=?"
                );
                try {
                    ps.setString(1,tbKamar.getValueAt(tbKamar.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        tabModePengendalianData.addRow(new Object[]{rs.getString("kode_pengendalian"),rs.getString("nama_pengendalian"),rs.getString("rencana"),rs.getString("pic")});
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

    public void isCek(){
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
