package permintaan;

import fungsi.akses;
import fungsi.koneksiDB;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/** Memilih, menyimpan, dan menghapus paket permintaan lab PK. */
public final class DlgPaketPermintaanLab extends JDialog {
    private final Connection koneksi=koneksiDB.condb();
    private final List<String[]> pilihanSaatIni;
    private final List<String[]> hasil=new ArrayList<>();
    private final DefaultTableModel model=new DefaultTableModel(new Object[]{"P","Nama Paket","Isi Paket","id"},0){
        @Override public boolean isCellEditable(int row,int col){ return col==0; }
        @Override public Class<?> getColumnClass(int col){ return col==0?Boolean.class:Object.class; }
    };
    private final JTable tabel=new JTable(model);

    /** @param pilihanSaatIni item tercentang di layar permintaan: {kd_jenis_prw, id_template} */
    public DlgPaketPermintaanLab(java.awt.Window parent,List<String[]> pilihanSaatIni){
        super(parent,"Paket Pemeriksaan Laboratorium",ModalityType.APPLICATION_MODAL);
        this.pilihanSaatIni=pilihanSaatIni;

        tabel.getColumnModel().getColumn(0).setMaxWidth(30);
        tabel.getColumnModel().getColumn(1).setPreferredWidth(180);
        tabel.getColumnModel().getColumn(2).setPreferredWidth(450);
        tabel.removeColumn(tabel.getColumnModel().getColumn(3));

        JButton terapkan=new JButton("Terapkan");
        JButton simpan=new JButton("Simpan Pilihan Jadi Paket");
        JButton hapus=new JButton("Hapus Paket");
        JButton tutup=new JButton("Tutup");
        simpan.setEnabled(akses.gettarif_lab());
        hapus.setEnabled(akses.gettarif_lab());
        terapkan.addActionListener(e -> terapkan());
        simpan.addActionListener(e -> simpan());
        hapus.addActionListener(e -> hapus());
        tutup.addActionListener(e -> dispose());

        JPanel panel=new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panel.add(simpan);
        panel.add(hapus);
        panel.add(terapkan);
        panel.add(tutup);
        add(new JScrollPane(tabel),BorderLayout.CENTER);
        add(panel,BorderLayout.PAGE_END);
        setSize(720,380);
        setLocationRelativeTo(parent);
        tampil();
    }

    /** Item dari paket yang diterapkan: {kd_jenis_prw, id_template, nama item}. */
    public List<String[]> getHasil(){
        return hasil;
    }

    private void tampil(){
        model.setRowCount(0);
        try(PreparedStatement ps=koneksi.prepareStatement(
                "select p.id_paket,p.nm_paket,ifnull(group_concat(t.Pemeriksaan order by t.kd_jenis_prw,t.urut separator ', '),'') "+
                "from paket_permintaan_lab p "+
                "left join paket_permintaan_lab_detail d on d.id_paket=p.id_paket "+
                "left join template_laboratorium t on t.id_template=d.id_template "+
                "group by p.id_paket,p.nm_paket order by p.nm_paket");
            ResultSet rs=ps.executeQuery()){
            while(rs.next()){
                model.addRow(new Object[]{false,rs.getString(2),rs.getString(3),rs.getInt(1)});
            }
        }catch(SQLException e){
            galat(e);
        }
    }

    private List<Integer> paketTercentang(){
        List<Integer> id=new ArrayList<>();
        for(int i=0;i<model.getRowCount();i++){
            if(Boolean.TRUE.equals(model.getValueAt(i,0))){
                id.add((Integer)model.getValueAt(i,3));
            }
        }
        return id;
    }

    private void terapkan(){
        List<Integer> id=paketTercentang();
        if(id.isEmpty()){
            JOptionPane.showMessageDialog(this,"Centang paket yang akan diterapkan.");
            return;
        }
        try(PreparedStatement ps=koneksi.prepareStatement(
                "select d.kd_jenis_prw,d.id_template,t.Pemeriksaan from paket_permintaan_lab_detail d "+
                "inner join template_laboratorium t on t.id_template=d.id_template where d.id_paket=?")){
            hasil.clear();
            for(Integer paket:id){
                ps.setInt(1,paket);
                try(ResultSet rs=ps.executeQuery()){
                    while(rs.next()){
                        hasil.add(new String[]{rs.getString(1),rs.getString(2),rs.getString(3)});
                    }
                }
            }
            dispose();
        }catch(SQLException e){
            hasil.clear();
            galat(e);
        }
    }

    private void simpan(){
        if(pilihanSaatIni.isEmpty()){
            JOptionPane.showMessageDialog(this,"Centang dulu item pemeriksaan di layar permintaan lab.");
            return;
        }
        String nama=JOptionPane.showInputDialog(this,"Nama paket (mis. Kimia Rutin):");
        if(nama==null||nama.trim().isEmpty()){
            return;
        }
        nama=nama.trim();
        if(nama.length()>80){
            JOptionPane.showMessageDialog(this,"Nama paket maksimal 80 karakter.");
            return;
        }
        try{
            int id=cariId(nama);
            if(id>0&&JOptionPane.showConfirmDialog(this,"Paket sudah ada. Ganti isinya?","Konfirmasi",
                    JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION){
                return;
            }
            boolean autoCommit=koneksi.getAutoCommit();
            koneksi.setAutoCommit(false);
            try{
                if(id==0){
                    try(PreparedStatement ps=koneksi.prepareStatement(
                            "insert into paket_permintaan_lab(nm_paket) values(?)",Statement.RETURN_GENERATED_KEYS)){
                        ps.setString(1,nama);
                        ps.executeUpdate();
                        try(ResultSet rs=ps.getGeneratedKeys()){
                            rs.next();
                            id=rs.getInt(1);
                        }
                    }
                }else{
                    jalankan("delete from paket_permintaan_lab_detail where id_paket=?",id);
                }
                try(PreparedStatement ps=koneksi.prepareStatement(
                        "insert ignore into paket_permintaan_lab_detail(id_paket,kd_jenis_prw,id_template) values(?,?,?)")){
                    for(String[] item:pilihanSaatIni){
                        ps.setInt(1,id);
                        ps.setString(2,item[0]);
                        ps.setString(3,item[1]);
                        ps.executeUpdate();
                    }
                }
                koneksi.commit();
            }catch(SQLException e){
                koneksi.rollback();
                throw e;
            }finally{
                koneksi.setAutoCommit(autoCommit);
            }
            tampil();
        }catch(SQLException e){
            galat(e);
        }
    }

    private int cariId(String nama) throws SQLException{
        try(PreparedStatement ps=koneksi.prepareStatement("select id_paket from paket_permintaan_lab where nm_paket=?")){
            ps.setString(1,nama);
            try(ResultSet rs=ps.executeQuery()){
                return rs.next()?rs.getInt(1):0;
            }
        }
    }

    private void hapus(){
        List<Integer> id=paketTercentang();
        if(id.isEmpty()||JOptionPane.showConfirmDialog(this,"Hapus paket yang dicentang?","Konfirmasi",
                JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION){
            return;
        }
        try{
            for(Integer paket:id){
                jalankan("delete from paket_permintaan_lab where id_paket=?",paket);
            }
        }catch(SQLException e){
            galat(e);
        }
        tampil();
    }

    private void jalankan(String sql,int id) throws SQLException{
        try(PreparedStatement ps=koneksi.prepareStatement(sql)){
            ps.setInt(1,id);
            ps.executeUpdate();
        }
    }

    private void galat(SQLException e){
        System.out.println("Notifikasi : "+e);
        JOptionPane.showMessageDialog(this,"Gagal mengakses data paket:\n"+e.getMessage());
    }
}
