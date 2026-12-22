package surat;

import fungsi.WarnaTable;
import fungsi.akses;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.validasi;
import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

/**
 * Daftar Bimbingan Rohani &amp; Mental : daftar pasien yang sudah mengisi form Persetujuan Bimbingan Rohani &amp; Mental
 * (tabel permintaan_binrohtal, diisi lewat SuratPermintaanBinrohtal). Dialog ini hanya menampilkan dan mencetak.
 * Tata letak ditulis langsung di kode (tidak ada file .form).
 */
public final class DaftarBimbinganRohani extends javax.swing.JDialog {
    private static final String[] KOLOM = {
        "No.Pernyataan", "No.Rawat", "No.R.M.", "Nama Pasien", "Umur", "J.K.", "Tgl.Lahir", "Tanggal", "Ruang",
        "Jns.Permintaan", "Agama", "Jenis Pelayanan", "Keterangan Pelayanan", "Respon", "Keterangan Respon",
        "Keterangan", "Pegawai", "Dokter Penanggung Jawab"
    };
    private static final int[] LEBAR = {100, 125, 70, 160, 60, 35, 75, 125, 140, 130, 70, 190, 150, 110, 130, 180, 140, 160};

    private final DefaultTableModel tabMode;
    private final Connection koneksi = koneksiDB.condb();
    private final validasi Valid = new validasi();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private final widget.InternalFrame internalFrame1 = new widget.InternalFrame();
    private final widget.ScrollPane Scroll = new widget.ScrollPane();
    private final widget.Table tbObat = new widget.Table();
    private final widget.panelisi panelGlass8 = new widget.panelisi();
    private final widget.panelisi panelGlass9 = new widget.panelisi();
    private final widget.Button BtnPrint = new widget.Button();
    private final widget.Button BtnAll = new widget.Button();
    private final widget.Button BtnKeluar = new widget.Button();
    private final widget.Button BtnCari = new widget.Button();
    private final widget.Label jLabel19 = new widget.Label();
    private final widget.Label jLabel21 = new widget.Label();
    private final widget.Label jLabel6 = new widget.Label();
    private final widget.Label jLabel7 = new widget.Label();
    private final widget.Label LCount = new widget.Label();
    private final widget.Tanggal DTPCari1 = new widget.Tanggal();
    private final widget.Tanggal DTPCari2 = new widget.Tanggal();
    private final widget.TextBox TCari = new widget.TextBox();
    private final javax.swing.JPanel jPanel3 = new javax.swing.JPanel();

    public DaftarBimbinganRohani(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        tabMode = new DefaultTableModel(null, KOLOM) {
            @Override
            public boolean isCellEditable(int rowIndex, int colIndex) {
                return false;
            }
        };

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)),
                "::[ Daftar Bimbingan Rohani & Mental ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50)));
        internalFrame1.setName("internalFrame1");
        internalFrame1.setLayout(new BorderLayout(1, 1));

        Scroll.setName("Scroll");
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new Dimension(452, 200));
        tbObat.setModel(tabMode);
        tbObat.setAutoCreateRowSorter(true);
        tbObat.setName("tbObat");
        tbObat.setPreferredScrollableViewportSize(new Dimension(500, 500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        for (int i = 0; i < LEBAR.length; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            column.setPreferredWidth(LEBAR[i]);
        }
        Scroll.setViewportView(tbObat);
        internalFrame1.add(Scroll, BorderLayout.CENTER);

        jPanel3.setName("jPanel3");
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new Dimension(44, 100));
        jPanel3.setLayout(new BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8");
        panelGlass8.setPreferredSize(new Dimension(44, 44));
        panelGlass8.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 9));
        aturTombol(BtnPrint, "/picture/b_print.png", 'T', "Cetak", "Alt+T");
        aturTombol(BtnAll, "/picture/Search-16x16.png", 'M', "Semua", "Alt+M");
        aturTombol(BtnKeluar, "/picture/exit.png", 'K', "Keluar", "Alt+K");
        BtnPrint.setName("BtnPrint");
        BtnAll.setName("BtnAll");
        BtnKeluar.setName("BtnKeluar");
        BtnPrint.addActionListener(evt -> cetak());
        BtnAll.addActionListener(evt -> {
            TCari.setText("");
            muat();
        });
        BtnKeluar.addActionListener(evt -> dispose());
        panelGlass8.add(BtnPrint);
        panelGlass8.add(BtnAll);
        panelGlass8.add(BtnKeluar);
        jPanel3.add(panelGlass8, BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9");
        panelGlass9.setPreferredSize(new Dimension(44, 44));
        panelGlass9.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 9));
        jLabel19.setText("Tanggal :");
        jLabel19.setPreferredSize(new Dimension(57, 23));
        panelGlass9.add(jLabel19);
        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1");
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new Dimension(90, 23));
        panelGlass9.add(DTPCari1);
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setPreferredSize(new Dimension(23, 23));
        panelGlass9.add(jLabel21);
        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2");
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new Dimension(90, 23));
        panelGlass9.add(DTPCari2);
        jLabel6.setText("Key Word :");
        jLabel6.setPreferredSize(new Dimension(70, 23));
        panelGlass9.add(jLabel6);
        TCari.setName("TCari");
        TCari.setPreferredSize(new Dimension(205, 23));
        TCari.setDocument(new batasInput((int) 100).getKata(TCari));
        TCari.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent evt) {
                if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
                    muat();
                } else if (evt.getKeyCode() == KeyEvent.VK_PAGE_DOWN || evt.getKeyCode() == KeyEvent.VK_DOWN) {
                    BtnCari.requestFocus();
                } else if (evt.getKeyCode() == KeyEvent.VK_PAGE_UP) {
                    BtnKeluar.requestFocus();
                }
            }
        });
        panelGlass9.add(TCari);
        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png")));
        BtnCari.setMnemonic('3');
        BtnCari.setToolTipText("Alt+3");
        BtnCari.setName("BtnCari");
        BtnCari.setPreferredSize(new Dimension(28, 23));
        BtnCari.addActionListener(evt -> muat());
        panelGlass9.add(BtnCari);
        jLabel7.setText("Record :");
        jLabel7.setPreferredSize(new Dimension(65, 23));
        panelGlass9.add(jLabel7);
        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount");
        LCount.setPreferredSize(new Dimension(50, 23));
        panelGlass9.add(LCount);
        jPanel3.add(panelGlass9, BorderLayout.PAGE_START);
        internalFrame1.add(jPanel3, BorderLayout.PAGE_END);
        getContentPane().add(internalFrame1, BorderLayout.CENTER);

        Calendar awalBulan = Calendar.getInstance();
        awalBulan.set(Calendar.DAY_OF_MONTH, 1);
        DTPCari1.setDate(awalBulan.getTime());
        DTPCari2.setDate(new java.util.Date());

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent evt) {
                muat();
                if (koneksiDB.CARICEPAT().equals("aktif")) {
                    TCari.getDocument().addDocumentListener(new DocumentListener() {
                        @Override
                        public void insertUpdate(DocumentEvent e) {
                            cariCepat();
                        }

                        @Override
                        public void removeUpdate(DocumentEvent e) {
                            cariCepat();
                        }

                        @Override
                        public void changedUpdate(DocumentEvent e) {
                            cariCepat();
                        }
                    });
                }
            }
        });
    }

    private static void aturTombol(widget.Button b, String ikon, char mnemonic, String teks, String tip) {
        b.setIcon(new javax.swing.ImageIcon(DaftarBimbinganRohani.class.getResource(ikon)));
        b.setMnemonic(mnemonic);
        b.setText(teks);
        b.setToolTipText(tip);
        b.setPreferredSize(new Dimension(100, 30));
    }

    /** hak akses: mengikuti hak khusus menu Daftar Bimbingan Rohani */
    public void isCek() {
        BtnPrint.setEnabled(akses.getdaftar_bimbingan_rohani());
    }

    private void cariCepat() {
        if (TCari.getText().length() > 2) {
            muat();
        }
    }

    /** ambil data di thread latar, lalu isi tabel di thread Swing */
    public void muat() {
        final String tgl1 = Valid.SetTgl(DTPCari1.getSelectedItem() + "") + " 00:00:00";
        final String tgl2 = Valid.SetTgl(DTPCari2.getSelectedItem() + "") + " 23:59:59";
        final String kunci = TCari.getText().trim();
        try {
            executor.submit(() -> {
                final List<String[]> hasil = ambil(tgl1, tgl2, kunci);
                SwingUtilities.invokeLater(() -> {
                    Valid.tabelKosong(tabMode);
                    for (String[] baris : hasil) {
                        tabMode.addRow(baris);
                    }
                    LCount.setText("" + tabMode.getRowCount());
                });
            });
        } catch (RejectedExecutionException e) {
            System.out.println("Notif : " + e);
        }
    }

    private List<String[]> ambil(String tgl1, String tgl2, String kunci) {
        List<String[]> hasil = new ArrayList<String[]>();
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            String sql = "select permintaan_binrohtal.no_surat,permintaan_binrohtal.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,"
                    + "reg_periksa.umurdaftar,reg_periksa.sttsumur,pasien.jk,pasien.tgl_lahir,permintaan_binrohtal.tanggal,bangsal.nm_bangsal,"
                    + "permintaan_binrohtal.jns_permintaan,permintaan_binrohtal.agama,permintaan_binrohtal.jns_pelayanan,permintaan_binrohtal.ket_pelayanan,"
                    + "permintaan_binrohtal.respon,permintaan_binrohtal.ket_respon,permintaan_binrohtal.keterangan,petugas.nama,dokter.nm_dokter "
                    + "from permintaan_binrohtal "
                    + "inner join reg_periksa on permintaan_binrohtal.no_rawat=reg_periksa.no_rawat "
                    + "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                    + "left join bangsal on permintaan_binrohtal.kd_bangsal=bangsal.kd_bangsal "
                    + "left join petugas on permintaan_binrohtal.nip=petugas.nip "
                    + "left join dokter on permintaan_binrohtal.kd_dokter=dokter.kd_dokter "
                    + "where permintaan_binrohtal.tanggal between ? and ?";
            if (!kunci.equals("")) {
                sql += " and (permintaan_binrohtal.no_surat like ? or permintaan_binrohtal.no_rawat like ? or pasien.no_rkm_medis like ? "
                        + "or pasien.nm_pasien like ? or bangsal.nm_bangsal like ? or permintaan_binrohtal.agama like ? "
                        + "or permintaan_binrohtal.jns_permintaan like ? or permintaan_binrohtal.jns_pelayanan like ? "
                        + "or permintaan_binrohtal.ket_pelayanan like ? or permintaan_binrohtal.respon like ? "
                        + "or permintaan_binrohtal.keterangan like ? or petugas.nama like ? or dokter.nm_dokter like ?)";
            }
            sql += " order by permintaan_binrohtal.tanggal,permintaan_binrohtal.no_surat";
            ps = koneksi.prepareStatement(sql);
            ps.setString(1, tgl1);
            ps.setString(2, tgl2);
            if (!kunci.equals("")) {
                for (int k = 3; k <= 15; k++) {
                    ps.setString(k, "%" + kunci + "%");
                }
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                hasil.add(new String[]{
                    nn(rs.getString("no_surat")), nn(rs.getString("no_rawat")), nn(rs.getString("no_rkm_medis")), nn(rs.getString("nm_pasien")),
                    nn(rs.getString("umurdaftar")) + " " + nn(rs.getString("sttsumur")), nn(rs.getString("jk")), nn(rs.getString("tgl_lahir")),
                    waktu(rs.getString("tanggal")), nn(rs.getString("nm_bangsal")), nn(rs.getString("jns_permintaan")), nn(rs.getString("agama")),
                    nn(rs.getString("jns_pelayanan")), nn(rs.getString("ket_pelayanan")), nn(rs.getString("respon")), nn(rs.getString("ket_respon")),
                    nn(rs.getString("keterangan")), nn(rs.getString("nama")), nn(rs.getString("nm_dokter"))
                });
            }
        } catch (Exception e) {
            System.out.println("Notif : " + e);
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (Exception e) {
            }
            try {
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception e) {
            }
        }
        return hasil;
    }

    private static String nn(String s) {
        return s == null ? "" : s;
    }

    /** tanggal+jam tanpa pecahan detik (mis. 2026-12-21 10:30:00) */
    private static String waktu(String s) {
        s = nn(s);
        return s.length() > 19 ? s.substring(0, 19) : s;
    }

    private static String html(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private static String csv(String s) {
        return "\"" + s.replace("\"", "\"\"") + "\"";
    }

    private void cetak() {
        if (tabMode.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            return;
        }
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            String pilihan = (String) JOptionPane.showInputDialog(null, "Silahkan pilih laporan..!", "Pilihan Cetak", JOptionPane.QUESTION_MESSAGE, null,
                    new Object[]{"Laporan 1 (HTML)", "Laporan 2 (WPS)", "Laporan 3 (Excel)", "Laporan 4 (CSV)"}, "Laporan 1 (HTML)");
            if (pilihan == null) {
                pilihan = "";
            }
            String nama = "DaftarBimbinganRohani";
            switch (pilihan) {
                case "Laporan 1 (HTML)":
                    tulisFile(nama + ".html", buatHtml());
                    break;
                case "Laporan 2 (WPS)":
                    tulisFile(nama + ".wps", buatHtml());
                    break;
                case "Laporan 3 (Excel)":
                    tulisFile(nama + ".xls", buatHtml());
                    break;
                case "Laporan 4 (CSV)":
                    tulisFile(nama + ".csv", buatCsv());
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : " + e);
        }
        this.setCursor(Cursor.getDefaultCursor());
    }

    private String buatHtml() {
        int jml = tabMode.getColumnCount();
        StringBuilder sb = new StringBuilder();
        sb.append("<html><head><style>")
                .append(".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}")
                .append(".isi2 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#323232;}")
                .append("</style></head><body>")
                .append("<table width='").append(jml * 110).append("px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>")
                .append("<tr class='isi2'><td valign='top' colspan='").append(jml).append("' align='center'>")
                .append("<font size='4' face='Tahoma'>").append(html(akses.getnamars())).append("</font><br>")
                .append(html(akses.getalamatrs())).append(", ").append(html(akses.getkabupatenrs())).append(", ").append(html(akses.getpropinsirs())).append("<br>")
                .append(html(akses.getkontakrs())).append(", E-mail : ").append(html(akses.getemailrs())).append("<br><br>")
                .append("<font size='2' face='Tahoma'>DAFTAR BIMBINGAN ROHANI &amp; MENTAL<br>Periode ")
                .append(html(Valid.SetTgl(DTPCari1.getSelectedItem() + ""))).append(" s.d. ").append(html(Valid.SetTgl(DTPCari2.getSelectedItem() + "")))
                .append("<br><br></font></td></tr><tr class='isi'>");
        for (int c = 0; c < jml; c++) {
            sb.append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>").append(html(tabMode.getColumnName(c))).append("</b></td>");
        }
        sb.append("</tr>");
        for (int r = 0; r < tabMode.getRowCount(); r++) {
            sb.append("<tr class='isi'>");
            for (int c = 0; c < jml; c++) {
                sb.append("<td valign='top'>").append(html(nn((String) tabMode.getValueAt(r, c)))).append("</td>");
            }
            sb.append("</tr>");
        }
        sb.append("</table></body></html>");
        return sb.toString();
    }

    private String buatCsv() {
        int jml = tabMode.getColumnCount();
        StringBuilder sb = new StringBuilder();
        for (int c = 0; c < jml; c++) {
            sb.append(c > 0 ? ";" : "").append(csv(tabMode.getColumnName(c)));
        }
        sb.append("\r\n");
        for (int r = 0; r < tabMode.getRowCount(); r++) {
            for (int c = 0; c < jml; c++) {
                sb.append(c > 0 ? ";" : "").append(csv(nn((String) tabMode.getValueAt(r, c))));
            }
            sb.append("\r\n");
        }
        return sb.toString();
    }

    private void tulisFile(String nama, String isi) throws Exception {
        File f = new File(nama);
        BufferedWriter bw = new BufferedWriter(new FileWriter(f));
        try {
            bw.write(isi);
        } finally {
            bw.close();
        }
        Desktop.getDesktop().browse(f.toURI());
    }

    @Override
    public void dispose() {
        executor.shutdownNow();
        super.dispose();
    }
}
