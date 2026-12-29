/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package bridging;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import simrskhanza.DlgPenanggungJawab;

/**
 *
 * @author dosen
 */
public final class SatuSehatMapingPenjab extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private DlgPenanggungJawab penjab;

    /** Creates new form SatuSehatMapingPenjab
     * @param parent
     * @param modal */
    public SatuSehatMapingPenjab(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        tabMode=new DefaultTableModel(null,new Object[]{
            "Kode Penjab","Nama Penjab","ID Organization","Nama Organization","Tipe Code","Tipe System","Tipe Display"}){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbPj.setModel(tabMode);

        tbPj.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPj.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 7; i++) {
            TableColumn column = tbPj.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(110);
            }else if(i==3){
                column.setPreferredWidth(200);
            }else if(i==4){
                column.setPreferredWidth(110);
            }else if(i==5){
                column.setPreferredWidth(260);
            }else if(i==6){
                column.setPreferredWidth(200);
            }
        }
        tbPj.setDefaultRenderer(Object.class, new WarnaTable());

        KdPj.setDocument(new batasInput((byte)3).getKata(KdPj));
        IdOrg.setDocument(new batasInput((byte)40).getKata(IdOrg));
        NmOrg.setDocument(new batasInput((byte)100).getKata(NmOrg));
        TipeCode.setDocument(new batasInput((byte)30).getKata(TipeCode));
        TipeSystem.setDocument(new batasInput((byte)100).getKata(TipeSystem));
        TipeDisplay.setDocument(new batasInput((byte)100).getKata(TipeDisplay));
        TCari.setDocument(new batasInput((byte)100).getKata(TCari));

        ChkInput.setSelected(false);
        isForm();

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
        Scroll = new widget.ScrollPane();
        tbPj = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        FormInput = new widget.PanelBiasa();
        jLabel8 = new widget.Label();
        KdPj = new widget.TextBox();
        NmPj = new widget.TextBox();
        btnPj = new widget.Button();
        jLabel9 = new widget.Label();
        IdOrg = new widget.TextBox();
        jLabel5 = new widget.Label();
        TipeCode = new widget.TextBox();
        jLabel11 = new widget.Label();
        TipeSystem = new widget.TextBox();
        jLabel12 = new widget.Label();
        TipeDisplay = new widget.TextBox();
        jLabel10 = new widget.Label();
        NmOrg = new widget.TextBox();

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Mapping Jenis Bayar Satu Sehat ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbPj.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbPj.setName("tbPj"); // NOI18N
        tbPj.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPjMouseClicked(evt);
            }
        });
        tbPj.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbPjKeyReleased(evt);
            }
        });
        Scroll.setViewportView(tbPj);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 100));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Alt+S");
        BtnSimpan.setName("BtnSimpan"); // NOI18N
        BtnSimpan.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanActionPerformed(evt);
            }
        });
        BtnSimpan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpanKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnSimpan);

        BtnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png"))); // NOI18N
        BtnBatal.setMnemonic('B');
        BtnBatal.setText("Baru");
        BtnBatal.setToolTipText("Alt+B");
        BtnBatal.setName("BtnBatal"); // NOI18N
        BtnBatal.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatalActionPerformed(evt);
            }
        });
        BtnBatal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatalKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnBatal);

        BtnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnHapus.setMnemonic('H');
        BtnHapus.setText("Hapus");
        BtnHapus.setToolTipText("Alt+H");
        BtnHapus.setName("BtnHapus"); // NOI18N
        BtnHapus.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusActionPerformed(evt);
            }
        });
        BtnHapus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnHapusKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnHapus);

        BtnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/inventaris.png"))); // NOI18N
        BtnEdit.setMnemonic('G');
        BtnEdit.setText("Ganti");
        BtnEdit.setToolTipText("Alt+G");
        BtnEdit.setName("BtnEdit"); // NOI18N
        BtnEdit.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditActionPerformed(evt);
            }
        });
        BtnEdit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnEditKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnEdit);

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
        panelGlass8.add(BtnAll);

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
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(450, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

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
        panelGlass9.add(BtnCari);

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(75, 23));
        panelGlass9.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(LCount);

        jPanel3.add(panelGlass9, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(660, 125));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        ChkInput.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setMnemonic('I');
        ChkInput.setText(".: Input Data");
        ChkInput.setToolTipText("Alt+I");
        ChkInput.setBorderPainted(true);
        ChkInput.setBorderPaintedFlat(true);
        ChkInput.setFocusable(false);
        ChkInput.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInput.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInput.setName("ChkInput"); // NOI18N
        ChkInput.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInput.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputActionPerformed(evt);
            }
        });
        PanelInput.add(ChkInput, java.awt.BorderLayout.PAGE_END);

        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 104));
        FormInput.setLayout(null);

        jLabel8.setText("Jenis Bayar :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(0, 10, 115, 23);

        KdPj.setEditable(false);
        KdPj.setHighlighter(null);
        KdPj.setName("KdPj"); // NOI18N
        FormInput.add(KdPj);
        KdPj.setBounds(119, 10, 60, 23);

        NmPj.setEditable(false);
        NmPj.setHighlighter(null);
        NmPj.setName("NmPj"); // NOI18N
        FormInput.add(NmPj);
        NmPj.setBounds(181, 10, 170, 23);

        btnPj.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnPj.setMnemonic('1');
        btnPj.setToolTipText("Alt+1");
        btnPj.setName("btnPj"); // NOI18N
        btnPj.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPjActionPerformed(evt);
            }
        });
        btnPj.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnPjKeyPressed(evt);
            }
        });
        FormInput.add(btnPj);
        btnPj.setBounds(353, 10, 28, 23);

        jLabel9.setText("ID Organization :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(396, 10, 94, 23);

        IdOrg.setHighlighter(null);
        IdOrg.setName("IdOrg"); // NOI18N
        IdOrg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IdOrgKeyPressed(evt);
            }
        });
        FormInput.add(IdOrg);
        IdOrg.setBounds(494, 10, 236, 23);

        jLabel5.setText("Tipe Code :");
        jLabel5.setName("jLabel5"); // NOI18N
        FormInput.add(jLabel5);
        jLabel5.setBounds(396, 40, 94, 23);

        TipeCode.setHighlighter(null);
        TipeCode.setName("TipeCode"); // NOI18N
        TipeCode.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TipeCodeKeyPressed(evt);
            }
        });
        FormInput.add(TipeCode);
        TipeCode.setBounds(494, 40, 236, 23);

        jLabel11.setText("Tipe System :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(0, 70, 115, 23);

        TipeSystem.setHighlighter(null);
        TipeSystem.setName("TipeSystem"); // NOI18N
        TipeSystem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TipeSystemKeyPressed(evt);
            }
        });
        FormInput.add(TipeSystem);
        TipeSystem.setBounds(119, 70, 262, 23);

        jLabel12.setText("Tipe Display :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(396, 70, 94, 23);

        TipeDisplay.setHighlighter(null);
        TipeDisplay.setName("TipeDisplay"); // NOI18N
        TipeDisplay.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TipeDisplayKeyPressed(evt);
            }
        });
        FormInput.add(TipeDisplay);
        TipeDisplay.setBounds(494, 70, 236, 23);

        jLabel10.setText("Nama Organization :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 40, 115, 23);

        NmOrg.setHighlighter(null);
        NmOrg.setName("NmOrg"); // NOI18N
        NmOrg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NmOrgKeyPressed(evt);
            }
        });
        FormInput.add(NmOrg);
        NmOrg.setBounds(119, 40, 262, 23);

        PanelInput.add(FormInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPjActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPjActionPerformed
        if (penjab == null || !penjab.isDisplayable()) {
            penjab=new DlgPenanggungJawab(null,false);
            penjab.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            penjab.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(penjab.getTable().getSelectedRow()!= -1){
                        KdPj.setText(penjab.getTable().getValueAt(penjab.getTable().getSelectedRow(),1).toString());
                        NmPj.setText(penjab.getTable().getValueAt(penjab.getTable().getSelectedRow(),2).toString());
                    }
                    IdOrg.requestFocus();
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

        if (!penjab.isVisible()) {
            penjab.emptTeks();
            penjab.isCek();
        }

        if (penjab.isVisible()) {
            penjab.toFront();
        }else{
            penjab.setVisible(true);
        }
}//GEN-LAST:event_btnPjActionPerformed

    private void btnPjKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnPjKeyPressed
        Valid.pindah(evt,TCari,IdOrg);
}//GEN-LAST:event_btnPjKeyPressed

    private void IdOrgKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IdOrgKeyPressed
        Valid.pindah(evt,btnPj,NmOrg);
    }//GEN-LAST:event_IdOrgKeyPressed

    private void NmOrgKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NmOrgKeyPressed
        Valid.pindah(evt,IdOrg,TipeCode);
    }//GEN-LAST:event_NmOrgKeyPressed

    private void TipeCodeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TipeCodeKeyPressed
        Valid.pindah(evt,NmOrg,TipeSystem);
    }//GEN-LAST:event_TipeCodeKeyPressed

    private void TipeSystemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TipeSystemKeyPressed
        Valid.pindah(evt,TipeCode,TipeDisplay);
    }//GEN-LAST:event_TipeSystemKeyPressed

    private void TipeDisplayKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TipeDisplayKeyPressed
        Valid.pindah(evt,TipeSystem,BtnSimpan);
    }//GEN-LAST:event_TipeDisplayKeyPressed

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputActionPerformed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(KdPj.getText().trim().equals("")||NmPj.getText().trim().equals("")){
            Valid.textKosong(btnPj,"Jenis Bayar");
        }else if(IdOrg.getText().trim().equals("")){
            Valid.textKosong(IdOrg,"ID Organization");
        }else if(NmOrg.getText().trim().equals("")){
            Valid.textKosong(NmOrg,"Nama Organization");
        }else if(TipeCode.getText().trim().equals("")){
            Valid.textKosong(TipeCode,"Tipe Code");
        }else if(TipeSystem.getText().trim().equals("")){
            Valid.textKosong(TipeSystem,"Tipe System");
        }else if(TipeDisplay.getText().trim().equals("")){
            Valid.textKosong(TipeDisplay,"Tipe Display");
        }else{
            if(Sequel.menyimpantf("satu_sehat_mapping_penjab","?,?,?,?,?,?","Kode Penjab",6,new String[]{
                    KdPj.getText(),IdOrg.getText().trim(),TipeCode.getText().trim(),TipeSystem.getText().trim(),TipeDisplay.getText().trim(),NmOrg.getText().trim()
                })==true){
                tabMode.addRow(new Object[]{
                    KdPj.getText(),NmPj.getText(),IdOrg.getText().trim(),NmOrg.getText().trim(),TipeCode.getText().trim(),TipeSystem.getText().trim(),TipeDisplay.getText().trim()
                });
                emptTeks();
                LCount.setText(""+tabMode.getRowCount());
            }
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{Valid.pindah(evt,TipeDisplay, BtnBatal);}
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
}//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(KdPj.getText().trim().equals("")||NmPj.getText().trim().equals("")){
            Valid.textKosong(btnPj,"Jenis Bayar");
        }else{
            if(tbPj.getSelectedRow()>-1){
                if(Sequel.meghapustf("satu_sehat_mapping_penjab","kd_pj",tbPj.getValueAt(tbPj.getSelectedRow(),0).toString())==true){
                    tabMode.removeRow(tbPj.getSelectedRow());
                    emptTeks();
                    LCount.setText(""+tabMode.getRowCount());
                }
            }
        }
}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnBatal, BtnEdit);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(KdPj.getText().trim().equals("")||NmPj.getText().trim().equals("")){
            Valid.textKosong(btnPj,"Jenis Bayar");
        }else if(IdOrg.getText().trim().equals("")){
            Valid.textKosong(IdOrg,"ID Organization");
        }else if(NmOrg.getText().trim().equals("")){
            Valid.textKosong(NmOrg,"Nama Organization");
        }else if(TipeCode.getText().trim().equals("")){
            Valid.textKosong(TipeCode,"Tipe Code");
        }else if(TipeSystem.getText().trim().equals("")){
            Valid.textKosong(TipeSystem,"Tipe System");
        }else if(TipeDisplay.getText().trim().equals("")){
            Valid.textKosong(TipeDisplay,"Tipe Display");
        }else{
            if(tbPj.getSelectedRow()>-1){
                if(Sequel.mengedittf("satu_sehat_mapping_penjab","kd_pj=?","kd_pj=?,id_organization=?,nama_organization=?,code=?,system=?,display=?",7,new String[]{
                        KdPj.getText(),IdOrg.getText().trim(),NmOrg.getText().trim(),TipeCode.getText().trim(),TipeSystem.getText().trim(),TipeDisplay.getText().trim(),tbPj.getValueAt(tbPj.getSelectedRow(),0).toString()
                    })==true){
                    tabMode.setValueAt(KdPj.getText(),tbPj.getSelectedRow(),0);
                    tabMode.setValueAt(NmPj.getText(),tbPj.getSelectedRow(),1);
                    tabMode.setValueAt(IdOrg.getText().trim(),tbPj.getSelectedRow(),2);
                    tabMode.setValueAt(NmOrg.getText().trim(),tbPj.getSelectedRow(),3);
                    tabMode.setValueAt(TipeCode.getText().trim(),tbPj.getSelectedRow(),4);
                    tabMode.setValueAt(TipeSystem.getText().trim(),tbPj.getSelectedRow(),5);
                    tabMode.setValueAt(TipeDisplay.getText().trim(),tbPj.getSelectedRow(),6);
                    emptTeks();
                }
            }
        }
}//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnPrint);
        }
}//GEN-LAST:event_BtnEditKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnAll,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            BtnBatal.requestFocus();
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

                String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)"},"Laporan 1 (HTML)");
                if(pilihan==null){
                    pilihan="";
                }
                switch (pilihan) {
                    case "Laporan 1 (HTML)":
                        htmlContent = new StringBuilder();
                        htmlContent.append("<tr class='isi2'>").
                                        append("<td valign='top' colspan='7' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>MAPPING JENIS BAYAR SATU SEHAT KEMENKES<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Penjab</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Penjab</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Organization</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Organization</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tipe Code</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tipe System</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tipe Display</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,6).toString()).append("</td>").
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

                        f = new File("MappingPenjabSatuSehatKemenkes.html");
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
                                        append("<td valign='top' colspan='7' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>MAPPING JENIS BAYAR SATU SEHAT KEMENKES<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Penjab</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Penjab</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Organization</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Organization</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tipe Code</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tipe System</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tipe Display</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,6).toString()).append("</td>").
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

                        f = new File("MappingPenjabSatuSehatKemenkes.wps");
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
                                        append("<td valign='top' colspan='7' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>MAPPING JENIS BAYAR SATU SEHAT KEMENKES<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Penjab</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Penjab</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Organization</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Organization</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tipe Code</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tipe System</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tipe Display</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbPj.getValueAt(i,6).toString()).append("</td>").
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

                        f = new File("MappingPenjabSatuSehatKemenkes.xls");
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
                            "\"Kode Penjab\";\"Nama Penjab\";\"ID Organization\";\"Nama Organization\";\"Tipe Code\";\"Tipe System\";\"Tipe Display\"\n"
                        );
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("\"").append(tbPj.getValueAt(i,0).toString()).append("\";\"").append(tbPj.getValueAt(i,1).toString()).append("\";\"").append(tbPj.getValueAt(i,2).toString()).append("\";\"").append(tbPj.getValueAt(i,3).toString()).append("\";\"").append(tbPj.getValueAt(i,4).toString()).append("\";\"").append(tbPj.getValueAt(i,5).toString()).append("\";\"").append(tbPj.getValueAt(i,6).toString()).append("\"\n");
                        }
                        f = new File("MappingPenjabSatuSehatKemenkes.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(htmlContent.toString());
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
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
            Valid.pindah(evt, BtnEdit, BtnAll);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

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
        runBackground(() ->tampil());
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            TCari.setText("");
            runBackground(() ->tampil());
        }else{
            Valid.pindah(evt, BtnPrint, BtnKeluar);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void tbPjMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPjMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_tbPjMouseClicked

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

    private void tbPjKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbPjKeyReleased
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbPjKeyReleased

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            SatuSehatMapingPenjab dialog = new SatuSehatMapingPenjab(new javax.swing.JFrame(), true);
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
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkInput;
    private widget.PanelBiasa FormInput;
    private widget.TextBox IdOrg;
    private widget.TextBox KdPj;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.TextBox NmOrg;
    private widget.TextBox NmPj;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TipeCode;
    private widget.TextBox TipeDisplay;
    private widget.TextBox TipeSystem;
    private widget.Button btnPj;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private javax.swing.JPanel jPanel3;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.Table tbPj;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement(
                   "select penjab.kd_pj,penjab.png_jawab,satu_sehat_mapping_penjab.id_organization,satu_sehat_mapping_penjab.nama_organization,"+
                   "satu_sehat_mapping_penjab.code,satu_sehat_mapping_penjab.system,satu_sehat_mapping_penjab.display "+
                   "from satu_sehat_mapping_penjab inner join penjab on satu_sehat_mapping_penjab.kd_pj=penjab.kd_pj "+(TCari.getText().equals("")?"":
                   "where penjab.kd_pj like ? or penjab.png_jawab like ? or satu_sehat_mapping_penjab.id_organization like ? or "+
                   "satu_sehat_mapping_penjab.nama_organization like ? or satu_sehat_mapping_penjab.code like ? or "+
                   "satu_sehat_mapping_penjab.system like ? or satu_sehat_mapping_penjab.display like ? ")+"order by penjab.png_jawab");
            try {
                if(!TCari.getText().equals("")){
                    ps.setString(1,"%"+TCari.getText()+"%");
                    ps.setString(2,"%"+TCari.getText()+"%");
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("kd_pj"),rs.getString("png_jawab"),rs.getString("id_organization"),rs.getString("nama_organization"),rs.getString("code"),rs.getString("system"),rs.getString("display")
                    });
                }
            } catch (Exception e) {
                System.out.println("Notif Ketersediaan : "+e);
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

    private void emptTeks() {
        KdPj.setText("");
        NmPj.setText("");
        IdOrg.setText("");
        NmOrg.setText("");
        TipeCode.setText("");
        TipeSystem.setText("");
        TipeDisplay.setText("");
        ChkInput.setSelected(true);
        isForm();
        btnPj.requestFocus();
    }

    private void getData() {
       if(tbPj.getSelectedRow()!= -1){
           KdPj.setText(tbPj.getValueAt(tbPj.getSelectedRow(),0).toString());
           NmPj.setText(tbPj.getValueAt(tbPj.getSelectedRow(),1).toString());
           IdOrg.setText(tbPj.getValueAt(tbPj.getSelectedRow(),2).toString());
           NmOrg.setText(tbPj.getValueAt(tbPj.getSelectedRow(),3).toString());
           TipeCode.setText(tbPj.getValueAt(tbPj.getSelectedRow(),4).toString());
           TipeSystem.setText(tbPj.getValueAt(tbPj.getSelectedRow(),5).toString());
           TipeDisplay.setText(tbPj.getValueAt(tbPj.getSelectedRow(),6).toString());
        }
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getsatu_sehat_mapping_penjab());
        BtnHapus.setEnabled(akses.getsatu_sehat_mapping_penjab());
        BtnEdit.setEnabled(akses.getsatu_sehat_mapping_penjab());
        BtnPrint.setEnabled(akses.getsatu_sehat_mapping_penjab());
    }

    private void isForm() {
        if (ChkInput.isSelected() == true) {
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH, 125));
            FormInput.setVisible(true);
            ChkInput.setVisible(true);
        } else if (ChkInput.isSelected() == false) {
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH, 20));
            FormInput.setVisible(false);
            ChkInput.setVisible(true);
        }
    }

    public JTable getTable(){
        return tbPj;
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
