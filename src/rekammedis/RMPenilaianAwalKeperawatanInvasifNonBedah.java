/*
  Dilarang keras memperjualbelikan/mengambil keuntungan dari Software 
  ini dalam bentuk apapun tanpa seijin pembuat software
  (Khanza.Soft Media). Bagi yang sengaja membajak softaware ini ta
  npa ijin, kami sumpahi sial 1000 turunan, miskin sampai 500 turu
  nan. Selalu mendapat kecelakaan sampai 400 turunan. Anak pertama
  nya cacat tidak punya kaki sampai 300 turunan. Susah cari jodoh
  sampai umur 50 tahun sampai 200 turunan. Ya Alloh maafkan kami 
  karena telah berdoa buruk, semua ini kami lakukan karena kami ti
  dak pernah rela karya kami dibajak tanpa ijin.
 */


package rekammedis;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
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
import kepegawaian.DlgCariPetugas;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.net.URI;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.Base64;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.entity.mime.MultipartEntityBuilder;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.StringEntity;


/**
 *
 * @author perpustakaan
 */
public final class RMPenilaianAwalKeperawatanInvasifNonBedah extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private DlgCariPetugas petugas;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private StringBuilder htmlContent;
    private String finger="",json="";
    private ObjectMapper mapper= new ObjectMapper();
    private JsonNode root;
    private String TANGGALMUNDUR="yes";
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMPenilaianAwalKeperawatanInvasifNonBedah(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        WindowURLSertisign.setSize(570,100);
        WindowPhrase.setSize(320,100);
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","NIP","Nama Petugas","Tanggal","Informasi","Diagnosis Medis","Angiografi","Phlebectomy","DSE/TEE/Endoskopi","PTCA/Cath Standby PCI","Endovenous Laser",
            "Tujuan Tindakan Lainnya","Status Fungsional","Keluhan Utama","Status Psikologis","Keterangan Status Psikologis","Riwayat Hipertensi","Riwayat Asma","Riwayat Diabetes Melitus","Riwayat Penyakit Jantung Bawaan",
            "Riwayat Penyakit Ginjal","Riwayat Kanker","Riwayat Operasi","Riwayat Tuberkulosis","Warna Sputum","Konsistensi Sputum","Jumlah Sputum (cc)","Pernafasan Lainnya","Muntah Darah","BAB","Urin/24 Jam (cc)",
            "Double Antiplatelet","Lama Penggunaan Double Antiplatelet","Beta Bloker","Lama Penggunaan Beta Bloker","Pengobatan BAB","Lama Penggunaan Pengobatan BAB","Riwayat Alergi","TD (mmHg)","Nadi (x/menit)",
            "Saturasi (%)","RR (x/menit)","Suhu (°C)","Tes Allen Radialis Kanan","Tes Allen Radialis Kiri","Arteri Dorsalis Pedis Kanan","Arteri Dorsalis Pedis Kiri","BB (Kg)","TB (cm)","Keluhan Nyeri","Lokasi Nyeri",
            "Pencetus Nyeri (P)","Skala Nyeri (S)","Kualitas Nyeri (Q)","Lama Nyeri (T) Menit","Penjalaran Nyeri (R)","Penjalaran Nyeri Ke","Edukasi Obat-obatan","Edukasi Diet Dan Nutrisi","Edukasi Diagnosa Dan Manajemen",
            "Edukasi Perawatan Luka","Edukasi Rehabilitasi","Edukasi Manajemen Nyeri","Edukasi Diagnostik Non Invasif","Edukasi Intervensi Non Bedah","Edukasi Lainnya","Hb","Ht","Leukosit","Na","Ur","Cr","HBsAg","K",
            "Anti HCV","PT/INR","PT/APTT","GDS","Skor Risiko Jatuh","Risiko Jatuh","Hasil Echo","Kesan Echo","Masalah Penurunan Curah Jantung","Masalah Penurunan Perfusi Jantung","Masalah Nyeri","Masalah Risiko Tinggi Infeksi",
            "Masalah Risiko Perdarahan","Masalah Risiko Jatuh","Rencana Manajemen Nyeri","Rencana Monitoring Perdarahan","Rencana Monitoring Tanda-tanda Vital","Rencana Monitoring Perubahan Kesadaran","Rencana Keperawatan Lainnya"
        }){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 97; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(90);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(115);
            }else if(i==8){
                column.setPreferredWidth(84);
            }else if(i==9){
                column.setPreferredWidth(200);
            }else if(i==10){
                column.setPreferredWidth(59);
            }else if(i==11){
                column.setPreferredWidth(72);
            }else if(i==12){
                column.setPreferredWidth(106);
            }else if(i==13){
                column.setPreferredWidth(125);
            }else if(i==14){
                column.setPreferredWidth(98);
            }else if(i==15){
                column.setPreferredWidth(200);
            }else if(i==16){
                column.setPreferredWidth(134);
            }else if(i==17){
                column.setPreferredWidth(250);
            }else if(i==18){
                column.setPreferredWidth(91);
            }else if(i==19){
                column.setPreferredWidth(200);
            }else if(i==20){
                column.setPreferredWidth(100);
            }else if(i==21){
                column.setPreferredWidth(78);
            }else if(i==22){
                column.setPreferredWidth(131);
            }else if(i==23){
                column.setPreferredWidth(176);
            }else if(i==24){
                column.setPreferredWidth(123);
            }else if(i==25){
                column.setPreferredWidth(85);
            }else if(i==26){
                column.setPreferredWidth(88);
            }else if(i==27){
                column.setPreferredWidth(112);
            }else if(i==28){
                column.setPreferredWidth(120);
            }else if(i==29){
                column.setPreferredWidth(105);
            }else if(i==30){
                column.setPreferredWidth(107);
            }else if(i==31){
                column.setPreferredWidth(180);
            }else if(i==32){
                column.setPreferredWidth(79);
            }else if(i==33){
                column.setPreferredWidth(70);
            }else if(i==34){
                column.setPreferredWidth(91);
            }else if(i==35){
                column.setPreferredWidth(102);
            }else if(i==36){
                column.setPreferredWidth(195);
            }else if(i==37){
                column.setPreferredWidth(65);
            }else if(i==38){
                column.setPreferredWidth(159);
            }else if(i==39){
                column.setPreferredWidth(90);
            }else if(i==40){
                column.setPreferredWidth(184);
            }else if(i==41){
                column.setPreferredWidth(200);
            }else if(i==42){
                column.setPreferredWidth(70);
            }else if(i==43){
                column.setPreferredWidth(81);
            }else if(i==44){
                column.setPreferredWidth(71);
            }else if(i==45){
                column.setPreferredWidth(73);
            }else if(i==46){
                column.setPreferredWidth(58);
            }else if(i==47){
                column.setPreferredWidth(128);
            }else if(i==48){
                column.setPreferredWidth(113);
            }else if(i==49){
                column.setPreferredWidth(140);
            }else if(i==50){
                column.setPreferredWidth(126);
            }else if(i==51){
                column.setPreferredWidth(47);
            }else if(i==52){
                column.setPreferredWidth(49);
            }else if(i==53){
                column.setPreferredWidth(77);
            }else if(i==54){
                column.setPreferredWidth(170);
            }else if(i==55){
                column.setPreferredWidth(170);
            }else if(i==56){
                column.setPreferredWidth(82);
            }else if(i==57){
                column.setPreferredWidth(125);
            }else if(i==58){
                column.setPreferredWidth(113);
            }else if(i==59){
                column.setPreferredWidth(108);
            }else if(i==60){
                column.setPreferredWidth(125);
            }else if(i==61){
                column.setPreferredWidth(111);
            }else if(i==62){
                column.setPreferredWidth(127);
            }else if(i==63){
                column.setPreferredWidth(178);
            }else if(i==64){
                column.setPreferredWidth(128);
            }else if(i==65){
                column.setPreferredWidth(106);
            }else if(i==66){
                column.setPreferredWidth(135);
            }else if(i==67){
                column.setPreferredWidth(160);
            }else if(i==68){
                column.setPreferredWidth(156);
            }else if(i==69){
                column.setPreferredWidth(200);
            }else if(i==70){
                column.setPreferredWidth(55);
            }else if(i==71){
                column.setPreferredWidth(55);
            }else if(i==72){
                column.setPreferredWidth(55);
            }else if(i==73){
                column.setPreferredWidth(55);
            }else if(i==74){
                column.setPreferredWidth(55);
            }else if(i==75){
                column.setPreferredWidth(55);
            }else if(i==76){
                column.setPreferredWidth(55);
            }else if(i==77){
                column.setPreferredWidth(55);
            }else if(i==78){
                column.setPreferredWidth(55);
            }else if(i==79){
                column.setPreferredWidth(55);
            }else if(i==80){
                column.setPreferredWidth(55);
            }else if(i==81){
                column.setPreferredWidth(55);
            }else if(i==82){
                column.setPreferredWidth(93);
            }else if(i==83){
                column.setPreferredWidth(78);
            }else if(i==84){
                column.setPreferredWidth(60);
            }else if(i==85){
                column.setPreferredWidth(163);
            }else if(i==86){
                column.setPreferredWidth(179);
            }else if(i==87){
                column.setPreferredWidth(183);
            }else if(i==88){
                column.setPreferredWidth(78);
            }else if(i==89){
                column.setPreferredWidth(150);
            }else if(i==90){
                column.setPreferredWidth(140);
            }else if(i==91){
                column.setPreferredWidth(111);
            }else if(i==92){
                column.setPreferredWidth(140);
            }else if(i==93){
                column.setPreferredWidth(165);
            }else if(i==94){
                column.setPreferredWidth(196);
            }else if(i==95){
                column.setPreferredWidth(216);
            }else if(i==96){
                column.setPreferredWidth(200);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        
        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        DiagnosisMedis.setDocument(new batasInput((byte)100).getKata(DiagnosisMedis));
        TujuanLainnya.setDocument(new batasInput((byte)50).getKata(TujuanLainnya));
        KeluhanUtama.setDocument(new batasInput((int)500).getKata(KeluhanUtama));
        KetStatusPsikologis.setDocument(new batasInput((byte)50).getKata(KetStatusPsikologis));
        WarnaSputum.setDocument(new batasInput((byte)30).getKata(WarnaSputum));
        JumlahSputum.setDocument(new batasInput((byte)10).getKata(JumlahSputum));
        PernafasanLainnya.setDocument(new batasInput((byte)50).getKata(PernafasanLainnya));
        Urin24Jam.setDocument(new batasInput((byte)10).getKata(Urin24Jam));
        LamaDoubleAntiplatelet.setDocument(new batasInput((byte)30).getKata(LamaDoubleAntiplatelet));
        LamaBetaBloker.setDocument(new batasInput((byte)30).getKata(LamaBetaBloker));
        LamaPengobatanBAB.setDocument(new batasInput((byte)30).getKata(LamaPengobatanBAB));
        Alergi.setDocument(new batasInput((byte)80).getKata(Alergi));
        TD.setDocument(new batasInput((byte)8).getKata(TD));
        Nadi.setDocument(new batasInput((byte)5).getKata(Nadi));
        Saturasi.setDocument(new batasInput((byte)5).getKata(Saturasi));
        RR.setDocument(new batasInput((byte)5).getKata(RR));
        Suhu.setDocument(new batasInput((byte)5).getKata(Suhu));
        BB.setDocument(new batasInput((byte)5).getKata(BB));
        TB.setDocument(new batasInput((byte)5).getKata(TB));
        LokasiNyeri.setDocument(new batasInput((byte)50).getKata(LokasiNyeri));
        PencetusNyeri.setDocument(new batasInput((byte)50).getKata(PencetusNyeri));
        SkalaNyeri.setDocument(new batasInput((byte)10).getKata(SkalaNyeri));
        KualitasNyeri.setDocument(new batasInput((byte)50).getKata(KualitasNyeri));
        LamaNyeri.setDocument(new batasInput((byte)10).getKata(LamaNyeri));
        PenjalaranNyeriKe.setDocument(new batasInput((byte)50).getKata(PenjalaranNyeriKe));
        EdukasiLainnya.setDocument(new batasInput((byte)50).getKata(EdukasiLainnya));
        LabHb.setDocument(new batasInput((byte)15).getKata(LabHb));
        LabHt.setDocument(new batasInput((byte)15).getKata(LabHt));
        LabLeukosit.setDocument(new batasInput((byte)15).getKata(LabLeukosit));
        LabNatrium.setDocument(new batasInput((byte)15).getKata(LabNatrium));
        LabUreum.setDocument(new batasInput((byte)15).getKata(LabUreum));
        LabKreatinin.setDocument(new batasInput((byte)15).getKata(LabKreatinin));
        LabHBsAg.setDocument(new batasInput((byte)15).getKata(LabHBsAg));
        LabKalium.setDocument(new batasInput((byte)15).getKata(LabKalium));
        LabAntiHCV.setDocument(new batasInput((byte)15).getKata(LabAntiHCV));
        LabPTINR.setDocument(new batasInput((byte)15).getKata(LabPTINR));
        LabPTAPTT.setDocument(new batasInput((byte)15).getKata(LabPTAPTT));
        LabGDS.setDocument(new batasInput((byte)15).getKata(LabGDS));
        SkorJatuh.setDocument(new batasInput((byte)5).getKata(SkorJatuh));
        KesanEcho.setDocument(new batasInput((int)200).getKata(KesanEcho));
        RencanaLainnya.setDocument(new batasInput((byte)100).getKata(RencanaLainnya));
        TCari.setDocument(new batasInput((int)100).getKata(TCari));
        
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

        try {
            TANGGALMUNDUR=koneksiDB.TANGGALMUNDUR();
        } catch (Exception e) {
            TANGGALMUNDUR="yes";
        }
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
        TanggalRegistrasi = new widget.TextBox();
        jPopupMenu1 = new widget.PopupMenu();
        MnPenilaianKeperawatan = new widget.MenuItem();
        MnPenilaianKeperawatanESign = new widget.MenuItem();
        MnPenilaianKeperawatanSertisign = new widget.MenuItem();
        WindowURLSertisign = new javax.swing.JDialog();
        internalFrame9 = new widget.InternalFrame();
        jLabel47 = new widget.Label();
        panelisi6 = new widget.panelisi();
        BtnCloseUrl = new widget.Button();
        BtnBukaURL = new widget.Button();
        jLabel48 = new widget.Label();
        URLSertisign = new widget.TextBox();
        BtnDownloadFile = new widget.Button();
        BtnDownloadBukaFile = new widget.Button();
        WindowPhrase = new javax.swing.JDialog();
        internalFrame8 = new widget.InternalFrame();
        jLabel50 = new widget.Label();
        panelisi5 = new widget.panelisi();
        BtnClosePhrase = new widget.Button();
        BtnSimpanTandaTangan = new widget.Button();
        jLabel51 = new widget.Label();
        Phrase = new widget.PasswordBox();
        internalFrame1 = new widget.InternalFrame();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();
        TabRawat = new widget.TabPane();
        internalFrame2 = new widget.InternalFrame();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        label14 = new widget.Label();
        KdPetugas = new widget.TextBox();
        NmPetugas = new widget.TextBox();
        BtnPetugas = new widget.Button();
        jLabel8 = new widget.Label();
        TglLahir = new widget.TextBox();
        Jk = new widget.TextBox();
        jLabel10 = new widget.Label();
        jLabel11 = new widget.Label();
        label11 = new widget.Label();
        TglAsuhan = new widget.Tanggal();
        jLabel36 = new widget.Label();
        Informasi = new widget.ComboBox();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel100 = new widget.Label();
        jLabel102 = new widget.Label();
        DiagnosisMedis = new widget.TextBox();
        jLabel101 = new widget.Label();
        jLabel103 = new widget.Label();
        jLabel105 = new widget.Label();
        TujuanAngiografi = new widget.ComboBox();
        jLabel106 = new widget.Label();
        TujuanPhlebectomy = new widget.ComboBox();
        TujuanDSETEEEndoskopi = new widget.ComboBox();
        jLabel107 = new widget.Label();
        TujuanPTCACathStandby = new widget.ComboBox();
        jLabel108 = new widget.Label();
        jLabel109 = new widget.Label();
        TujuanEndovenousLaser = new widget.ComboBox();
        jLabel110 = new widget.Label();
        TujuanLainnya = new widget.TextBox();
        jLabel111 = new widget.Label();
        StatusFungsional = new widget.ComboBox();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel113 = new widget.Label();
        jLabel114 = new widget.Label();
        jLabel115 = new widget.Label();
        scrollPane1 = new widget.ScrollPane();
        KeluhanUtama = new widget.TextArea();
        jLabel116 = new widget.Label();
        jLabel117 = new widget.Label();
        StatusPsikologis = new widget.ComboBox();
        KetStatusPsikologis = new widget.TextBox();
        jLabel119 = new widget.Label();
        jLabel121 = new widget.Label();
        RiwayatHipertensi = new widget.ComboBox();
        jLabel122 = new widget.Label();
        RiwayatAsma = new widget.ComboBox();
        jLabel123 = new widget.Label();
        RiwayatDiabetesMelitus = new widget.ComboBox();
        jLabel124 = new widget.Label();
        RiwayatJantungBawaan = new widget.ComboBox();
        jLabel125 = new widget.Label();
        RiwayatPenyakitGinjal = new widget.ComboBox();
        jLabel126 = new widget.Label();
        RiwayatKanker = new widget.ComboBox();
        jLabel127 = new widget.Label();
        RiwayatOperasi = new widget.ComboBox();
        jLabel128 = new widget.Label();
        RiwayatTuberkulosis = new widget.ComboBox();
        jLabel129 = new widget.Label();
        WarnaSputum = new widget.TextBox();
        jLabel131 = new widget.Label();
        jLabel132 = new widget.Label();
        KonsistensiSputum = new widget.ComboBox();
        jLabel133 = new widget.Label();
        JumlahSputum = new widget.TextBox();
        jLabel134 = new widget.Label();
        PernafasanLainnya = new widget.TextBox();
        jLabel135 = new widget.Label();
        jLabel136 = new widget.Label();
        MuntahDarah = new widget.ComboBox();
        jLabel137 = new widget.Label();
        jLabel138 = new widget.Label();
        BAB = new widget.ComboBox();
        jLabel139 = new widget.Label();
        jLabel141 = new widget.Label();
        Urin24Jam = new widget.TextBox();
        jLabel142 = new widget.Label();
        DoubleAntiplatelet = new widget.ComboBox();
        jLabel144 = new widget.Label();
        jLabel145 = new widget.Label();
        LamaDoubleAntiplatelet = new widget.TextBox();
        BetaBloker = new widget.ComboBox();
        jLabel146 = new widget.Label();
        jLabel147 = new widget.Label();
        LamaBetaBloker = new widget.TextBox();
        jLabel148 = new widget.Label();
        PengobatanBAB = new widget.ComboBox();
        jLabel149 = new widget.Label();
        LamaPengobatanBAB = new widget.TextBox();
        jLabel150 = new widget.Label();
        Alergi = new widget.TextBox();
        jLabel152 = new widget.Label();
        jLabel153 = new widget.Label();
        TD = new widget.TextBox();
        jLabel154 = new widget.Label();
        jLabel155 = new widget.Label();
        Nadi = new widget.TextBox();
        jLabel156 = new widget.Label();
        jLabel157 = new widget.Label();
        Saturasi = new widget.TextBox();
        jLabel158 = new widget.Label();
        jLabel159 = new widget.Label();
        RR = new widget.TextBox();
        jLabel160 = new widget.Label();
        jLabel161 = new widget.Label();
        Suhu = new widget.TextBox();
        jLabel162 = new widget.Label();
        jLabel163 = new widget.Label();
        jLabel165 = new widget.Label();
        AllenRadialisKanan = new widget.ComboBox();
        jLabel166 = new widget.Label();
        AllenRadialisKiri = new widget.ComboBox();
        jLabel167 = new widget.Label();
        jLabel169 = new widget.Label();
        DorsalisPedisKanan = new widget.ComboBox();
        jLabel170 = new widget.Label();
        DorsalisPedisKiri = new widget.ComboBox();
        jLabel171 = new widget.Label();
        BB = new widget.TextBox();
        jLabel173 = new widget.Label();
        jLabel174 = new widget.Label();
        TB = new widget.TextBox();
        jLabel175 = new widget.Label();
        jLabel176 = new widget.Label();
        Nyeri = new widget.ComboBox();
        jLabel178 = new widget.Label();
        LokasiNyeri = new widget.TextBox();
        jLabel179 = new widget.Label();
        PencetusNyeri = new widget.TextBox();
        jLabel180 = new widget.Label();
        SkalaNyeri = new widget.TextBox();
        jLabel181 = new widget.Label();
        KualitasNyeri = new widget.TextBox();
        jLabel182 = new widget.Label();
        LamaNyeri = new widget.TextBox();
        jLabel183 = new widget.Label();
        PenjalaranNyeri = new widget.ComboBox();
        jLabel184 = new widget.Label();
        PenjalaranNyeriKe = new widget.TextBox();
        jLabel185 = new widget.Label();
        jLabel187 = new widget.Label();
        EdukasiObat = new widget.ComboBox();
        jLabel188 = new widget.Label();
        EdukasiDietNutrisi = new widget.ComboBox();
        jLabel189 = new widget.Label();
        EdukasiDiagnosaManajemen = new widget.ComboBox();
        jLabel190 = new widget.Label();
        EdukasiPerawatanLuka = new widget.ComboBox();
        jLabel191 = new widget.Label();
        EdukasiRehabilitasi = new widget.ComboBox();
        jLabel192 = new widget.Label();
        EdukasiManajemenNyeri = new widget.ComboBox();
        jLabel193 = new widget.Label();
        EdukasiDiagnostikNonInvasif = new widget.ComboBox();
        jLabel194 = new widget.Label();
        EdukasiIntervensiNonBedah = new widget.ComboBox();
        jLabel195 = new widget.Label();
        EdukasiLainnya = new widget.TextBox();
        jLabel196 = new widget.Label();
        jLabel198 = new widget.Label();
        LabHb = new widget.TextBox();
        jLabel199 = new widget.Label();
        LabHt = new widget.TextBox();
        jLabel200 = new widget.Label();
        LabLeukosit = new widget.TextBox();
        jLabel201 = new widget.Label();
        LabNatrium = new widget.TextBox();
        jLabel202 = new widget.Label();
        LabUreum = new widget.TextBox();
        jLabel203 = new widget.Label();
        LabKreatinin = new widget.TextBox();
        LabHBsAg = new widget.TextBox();
        jLabel204 = new widget.Label();
        jLabel205 = new widget.Label();
        LabKalium = new widget.TextBox();
        jLabel206 = new widget.Label();
        LabAntiHCV = new widget.TextBox();
        LabPTINR = new widget.TextBox();
        jLabel207 = new widget.Label();
        jLabel208 = new widget.Label();
        LabPTAPTT = new widget.TextBox();
        jLabel209 = new widget.Label();
        LabGDS = new widget.TextBox();
        jLabel210 = new widget.Label();
        SkorJatuh = new widget.TextBox();
        jLabel212 = new widget.Label();
        RisikoJatuh = new widget.ComboBox();
        jLabel213 = new widget.Label();
        HasilEcho = new widget.ComboBox();
        jLabel215 = new widget.Label();
        KesanEcho = new widget.TextBox();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel216 = new widget.Label();
        jLabel217 = new widget.Label();
        MasalahCurahJantung = new widget.ComboBox();
        MasalahPerfusiJantung = new widget.ComboBox();
        jLabel218 = new widget.Label();
        jLabel219 = new widget.Label();
        MasalahNyeri = new widget.ComboBox();
        jLabel220 = new widget.Label();
        MasalahRisikoInfeksi = new widget.ComboBox();
        jLabel221 = new widget.Label();
        MasalahRisikoPerdarahan = new widget.ComboBox();
        jLabel222 = new widget.Label();
        MasalahRisikoJatuh = new widget.ComboBox();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel223 = new widget.Label();
        RencanaManajemenNyeri = new widget.ComboBox();
        jLabel224 = new widget.Label();
        jLabel225 = new widget.Label();
        RencanaMonitoringPerdarahan = new widget.ComboBox();
        jLabel226 = new widget.Label();
        RencanaMonitoringTTV = new widget.ComboBox();
        jLabel227 = new widget.Label();
        RencanaMonitoringKesadaran = new widget.ComboBox();
        jLabel228 = new widget.Label();
        RencanaLainnya = new widget.TextBox();
        jLabel104 = new widget.Label();
        jLabel112 = new widget.Label();
        jLabel118 = new widget.Label();
        jLabel120 = new widget.Label();
        jLabel130 = new widget.Label();
        jLabel140 = new widget.Label();
        jLabel143 = new widget.Label();
        jLabel151 = new widget.Label();
        jLabel164 = new widget.Label();
        jLabel168 = new widget.Label();
        jLabel172 = new widget.Label();
        jLabel177 = new widget.Label();
        jLabel186 = new widget.Label();
        jLabel229 = new widget.Label();
        jLabel230 = new widget.Label();
        jLabel231 = new widget.Label();
        jLabel232 = new widget.Label();
        jLabel233 = new widget.Label();
        jLabel234 = new widget.Label();
        jLabel235 = new widget.Label();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        TanggalRegistrasi.setHighlighter(null);
        TanggalRegistrasi.setName("TanggalRegistrasi"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnPenilaianKeperawatan.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianKeperawatan.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianKeperawatan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianKeperawatan.setText("Formulir Pengkajian Awal Keperawatan Tindakan Invasif Non Bedah");
        MnPenilaianKeperawatan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianKeperawatan.setName("MnPenilaianKeperawatan"); // NOI18N
        MnPenilaianKeperawatan.setPreferredSize(new java.awt.Dimension(360, 26));
        MnPenilaianKeperawatan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPenilaianKeperawatanActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnPenilaianKeperawatan);

        MnPenilaianKeperawatanESign.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianKeperawatanESign.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianKeperawatanESign.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianKeperawatanESign.setText("Formulir Pengkajian Awal Keperawatan Tindakan Invasif Non Bedah PDF E-Sign");
        MnPenilaianKeperawatanESign.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianKeperawatanESign.setName("MnPenilaianKeperawatanESign"); // NOI18N
        MnPenilaianKeperawatanESign.setPreferredSize(new java.awt.Dimension(420, 26));
        MnPenilaianKeperawatanESign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPenilaianKeperawatanESignActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnPenilaianKeperawatanESign);

        MnPenilaianKeperawatanSertisign.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianKeperawatanSertisign.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianKeperawatanSertisign.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianKeperawatanSertisign.setText("Formulir Pengkajian Awal Keperawatan Tindakan Invasif Non Bedah PDF Sertisign");
        MnPenilaianKeperawatanSertisign.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianKeperawatanSertisign.setName("MnPenilaianKeperawatanSertisign"); // NOI18N
        MnPenilaianKeperawatanSertisign.setPreferredSize(new java.awt.Dimension(450, 26));
        MnPenilaianKeperawatanSertisign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPenilaianKeperawatanSertisignActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnPenilaianKeperawatanSertisign);

        WindowURLSertisign.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowURLSertisign.setModal(true);
        WindowURLSertisign.setName("WindowURLSertisign"); // NOI18N
        WindowURLSertisign.setUndecorated(true);
        WindowURLSertisign.setResizable(false);

        internalFrame9.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ URL File Hasil Tanda Tangan Sertisign ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame9.setName("internalFrame9"); // NOI18N
        internalFrame9.setLayout(new java.awt.BorderLayout());

        jLabel47.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel47.setText("%");
        jLabel47.setName("jLabel47"); // NOI18N
        internalFrame9.add(jLabel47, java.awt.BorderLayout.CENTER);

        panelisi6.setName("panelisi6"); // NOI18N
        panelisi6.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi6.setLayout(null);

        BtnCloseUrl.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnCloseUrl.setMnemonic('T');
        BtnCloseUrl.setText("Tutup");
        BtnCloseUrl.setToolTipText("Alt+T");
        BtnCloseUrl.setName("BtnCloseUrl"); // NOI18N
        BtnCloseUrl.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCloseUrlActionPerformed(evt);
            }
        });
        panelisi6.add(BtnCloseUrl);
        BtnCloseUrl.setBounds(450, 40, 100, 30);

        BtnBukaURL.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnBukaURL.setMnemonic('B');
        BtnBukaURL.setText("Buka URL");
        BtnBukaURL.setToolTipText("Alt+B");
        BtnBukaURL.setName("BtnBukaURL"); // NOI18N
        BtnBukaURL.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBukaURLActionPerformed(evt);
            }
        });
        panelisi6.add(BtnBukaURL);
        BtnBukaURL.setBounds(10, 40, 105, 30);

        jLabel48.setText("URL :");
        jLabel48.setName("jLabel48"); // NOI18N
        panelisi6.add(jLabel48);
        jLabel48.setBounds(0, 10, 40, 23);

        URLSertisign.setEditable(false);
        URLSertisign.setHighlighter(null);
        URLSertisign.setName("URLSertisign"); // NOI18N
        panelisi6.add(URLSertisign);
        URLSertisign.setBounds(44, 10, 505, 23);

        BtnDownloadFile.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnDownloadFile.setMnemonic('D');
        BtnDownloadFile.setText("Download File");
        BtnDownloadFile.setToolTipText("Alt+D");
        BtnDownloadFile.setName("BtnDownloadFile"); // NOI18N
        BtnDownloadFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDownloadFileActionPerformed(evt);
            }
        });
        panelisi6.add(BtnDownloadFile);
        BtnDownloadFile.setBounds(125, 40, 130, 30);

        BtnDownloadBukaFile.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/preview-16x16.png"))); // NOI18N
        BtnDownloadBukaFile.setMnemonic('F');
        BtnDownloadBukaFile.setText("Download & Buka File");
        BtnDownloadBukaFile.setToolTipText("Alt+F");
        BtnDownloadBukaFile.setName("BtnDownloadBukaFile"); // NOI18N
        BtnDownloadBukaFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDownloadBukaFileActionPerformed(evt);
            }
        });
        panelisi6.add(BtnDownloadBukaFile);
        BtnDownloadBukaFile.setBounds(265, 40, 175, 30);

        internalFrame9.add(panelisi6, java.awt.BorderLayout.CENTER);

        WindowURLSertisign.getContentPane().add(internalFrame9, java.awt.BorderLayout.CENTER);

        WindowPhrase.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowPhrase.setModal(true);
        WindowPhrase.setName("WindowPhrase"); // NOI18N
        WindowPhrase.setUndecorated(true);
        WindowPhrase.setResizable(false);

        internalFrame8.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ E-Sign / Tanda Tangan Elektronik ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame8.setName("internalFrame8"); // NOI18N
        internalFrame8.setLayout(new java.awt.BorderLayout());

        jLabel50.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel50.setText("%");
        jLabel50.setName("jLabel50"); // NOI18N
        internalFrame8.add(jLabel50, java.awt.BorderLayout.CENTER);

        panelisi5.setName("panelisi5"); // NOI18N
        panelisi5.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi5.setLayout(null);

        BtnClosePhrase.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnClosePhrase.setMnemonic('U');
        BtnClosePhrase.setText("Batal");
        BtnClosePhrase.setToolTipText("Alt+U");
        BtnClosePhrase.setName("BtnClosePhrase"); // NOI18N
        BtnClosePhrase.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnClosePhraseActionPerformed(evt);
            }
        });
        panelisi5.add(BtnClosePhrase);
        BtnClosePhrase.setBounds(200, 40, 100, 30);

        BtnSimpanTandaTangan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpanTandaTangan.setMnemonic('S');
        BtnSimpanTandaTangan.setText("Simpan");
        BtnSimpanTandaTangan.setToolTipText("Alt+S");
        BtnSimpanTandaTangan.setName("BtnSimpanTandaTangan"); // NOI18N
        BtnSimpanTandaTangan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanTandaTanganActionPerformed(evt);
            }
        });
        panelisi5.add(BtnSimpanTandaTangan);
        BtnSimpanTandaTangan.setBounds(10, 40, 100, 30);

        jLabel51.setText("Masukkan Passphrase :");
        jLabel51.setName("jLabel51"); // NOI18N
        panelisi5.add(jLabel51);
        jLabel51.setBounds(0, 10, 130, 23);

        Phrase.setForeground(new java.awt.Color(0, 0, 0));
        Phrase.setName("Phrase"); // NOI18N
        Phrase.setOpaque(true);
        panelisi5.add(Phrase);
        Phrase.setBounds(134, 10, 160, 23);

        internalFrame8.add(panelisi5, java.awt.BorderLayout.CENTER);

        WindowPhrase.getContentPane().add(internalFrame8, java.awt.BorderLayout.CENTER);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Pengkajian Awal Keperawatan Tindakan Invasif Non Bedah ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setPreferredSize(new java.awt.Dimension(467, 500));
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 54));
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

        internalFrame1.add(panelGlass8, java.awt.BorderLayout.PAGE_END);

        TabRawat.setBackground(new java.awt.Color(254, 255, 254));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N
        TabRawat.setPreferredSize(new java.awt.Dimension(457, 480));

        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setPreferredSize(new java.awt.Dimension(102, 480));
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput.setBackground(new java.awt.Color(255, 255, 255));
        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(870, 1123));
        FormInput.setLayout(null);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(74, 10, 131, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(309, 10, 260, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        FormInput.add(TNoRM);
        TNoRM.setBounds(207, 10, 100, 23);

        label14.setText("Petugas :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label14);
        label14.setBounds(0, 40, 70, 23);

        KdPetugas.setEditable(false);
        KdPetugas.setName("KdPetugas"); // NOI18N
        KdPetugas.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugas);
        KdPetugas.setBounds(74, 40, 100, 23);

        NmPetugas.setEditable(false);
        NmPetugas.setName("NmPetugas"); // NOI18N
        NmPetugas.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugas);
        NmPetugas.setBounds(176, 40, 180, 23);

        BtnPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugas.setMnemonic('2');
        BtnPetugas.setToolTipText("Alt+2");
        BtnPetugas.setName("BtnPetugas"); // NOI18N
        BtnPetugas.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasActionPerformed(evt);
            }
        });
        BtnPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasKeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugas);
        BtnPetugas.setBounds(358, 40, 28, 23);

        jLabel8.setText("Tgl.Lahir :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(580, 10, 60, 23);

        TglLahir.setEditable(false);
        TglLahir.setHighlighter(null);
        TglLahir.setName("TglLahir"); // NOI18N
        FormInput.add(TglLahir);
        TglLahir.setBounds(644, 10, 80, 23);

        Jk.setEditable(false);
        Jk.setHighlighter(null);
        Jk.setName("Jk"); // NOI18N
        FormInput.add(Jk);
        Jk.setBounds(774, 10, 80, 23);

        jLabel10.setText("No.Rawat :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 10, 70, 23);

        jLabel11.setText("J.K. :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(740, 10, 30, 23);

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label11);
        label11.setBounds(394, 40, 52, 23);

        TglAsuhan.setForeground(new java.awt.Color(50, 70, 50));
        TglAsuhan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "21-12-2026 08:56:03" }));
        TglAsuhan.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglAsuhan.setName("TglAsuhan"); // NOI18N
        TglAsuhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglAsuhanKeyPressed(evt);
            }
        });
        FormInput.add(TglAsuhan);
        TglAsuhan.setBounds(450, 40, 140, 23);

        jLabel36.setText("Informasi didapat dari :");
        jLabel36.setName("jLabel36"); // NOI18N
        FormInput.add(jLabel36);
        jLabel36.setBounds(592, 40, 130, 23);

        Informasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Autoanamnesis", "Alloanamnesis" }));
        Informasi.setName("Informasi"); // NOI18N
        Informasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InformasiKeyPressed(evt);
            }
        });
        FormInput.add(Informasi);
        Informasi.setBounds(726, 40, 128, 23);

        jSeparator1.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator1.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator1.setName("jSeparator1"); // NOI18N
        FormInput.add(jSeparator1);
        jSeparator1.setBounds(0, 70, 880, 1);

        jLabel100.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel100.setText("I. DATA IDENTITAS");
        jLabel100.setName("jLabel100"); // NOI18N
        FormInput.add(jLabel100);
        jLabel100.setBounds(10, 70, 180, 23);

        jLabel102.setText(":");
        jLabel102.setName("jLabel102"); // NOI18N
        FormInput.add(jLabel102);
        jLabel102.setBounds(0, 90, 130, 23);

        DiagnosisMedis.setFocusTraversalPolicyProvider(true);
        DiagnosisMedis.setName("DiagnosisMedis"); // NOI18N
        DiagnosisMedis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosisMedisKeyPressed(evt);
            }
        });
        FormInput.add(DiagnosisMedis);
        DiagnosisMedis.setBounds(134, 90, 430, 23);

        jLabel101.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel101.setText("Diagnosis Medis");
        jLabel101.setName("jLabel101"); // NOI18N
        FormInput.add(jLabel101);
        jLabel101.setBounds(44, 90, 142, 23);

        jLabel103.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel103.setText("Tujuan Tindakan :");
        jLabel103.setName("jLabel103"); // NOI18N
        FormInput.add(jLabel103);
        jLabel103.setBounds(44, 120, 142, 23);

        jLabel105.setText("Angiografi :");
        jLabel105.setName("jLabel105"); // NOI18N
        FormInput.add(jLabel105);
        jLabel105.setBounds(480, 140, 90, 23);

        TujuanAngiografi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        TujuanAngiografi.setName("TujuanAngiografi"); // NOI18N
        TujuanAngiografi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TujuanAngiografiKeyPressed(evt);
            }
        });
        FormInput.add(TujuanAngiografi);
        TujuanAngiografi.setBounds(574, 140, 70, 23);

        jLabel106.setText("Phlebectomy :");
        jLabel106.setName("jLabel106"); // NOI18N
        FormInput.add(jLabel106);
        jLabel106.setBounds(301, 140, 90, 23);

        TujuanPhlebectomy.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        TujuanPhlebectomy.setName("TujuanPhlebectomy"); // NOI18N
        TujuanPhlebectomy.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TujuanPhlebectomyKeyPressed(evt);
            }
        });
        FormInput.add(TujuanPhlebectomy);
        TujuanPhlebectomy.setBounds(395, 140, 70, 23);

        TujuanDSETEEEndoskopi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        TujuanDSETEEEndoskopi.setName("TujuanDSETEEEndoskopi"); // NOI18N
        TujuanDSETEEEndoskopi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TujuanDSETEEEndoskopiKeyPressed(evt);
            }
        });
        FormInput.add(TujuanDSETEEEndoskopi);
        TujuanDSETEEEndoskopi.setBounds(204, 140, 70, 23);

        jLabel107.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel107.setText("DSE/TEE/Endoskopi");
        jLabel107.setName("jLabel107"); // NOI18N
        FormInput.add(jLabel107);
        jLabel107.setBounds(99, 140, 150, 23);

        TujuanPTCACathStandby.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        TujuanPTCACathStandby.setName("TujuanPTCACathStandby"); // NOI18N
        TujuanPTCACathStandby.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TujuanPTCACathStandbyKeyPressed(evt);
            }
        });
        FormInput.add(TujuanPTCACathStandby);
        TujuanPTCACathStandby.setBounds(225, 170, 70, 23);

        jLabel108.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel108.setText("PTCA/Cath Standby PCI");
        jLabel108.setName("jLabel108"); // NOI18N
        FormInput.add(jLabel108);
        jLabel108.setBounds(99, 170, 150, 23);

        jLabel109.setText("Endovenous Laser :");
        jLabel109.setName("jLabel109"); // NOI18N
        FormInput.add(jLabel109);
        jLabel109.setBounds(660, 140, 120, 23);

        TujuanEndovenousLaser.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        TujuanEndovenousLaser.setName("TujuanEndovenousLaser"); // NOI18N
        TujuanEndovenousLaser.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TujuanEndovenousLaserKeyPressed(evt);
            }
        });
        FormInput.add(TujuanEndovenousLaser);
        TujuanEndovenousLaser.setBounds(784, 140, 70, 23);

        jLabel110.setText("Lain-lain :");
        jLabel110.setName("jLabel110"); // NOI18N
        FormInput.add(jLabel110);
        jLabel110.setBounds(301, 170, 90, 23);

        TujuanLainnya.setFocusTraversalPolicyProvider(true);
        TujuanLainnya.setName("TujuanLainnya"); // NOI18N
        TujuanLainnya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TujuanLainnyaKeyPressed(evt);
            }
        });
        FormInput.add(TujuanLainnya);
        TujuanLainnya.setBounds(395, 170, 459, 23);

        jLabel111.setText("Status Fungsional :");
        jLabel111.setName("jLabel111"); // NOI18N
        FormInput.add(jLabel111);
        jLabel111.setBounds(570, 90, 120, 23);

        StatusFungsional.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Mandiri", "Jalan Dengan Bantuan", "Menggunakan Kursi Roda", "Menggunakan Brankar" }));
        StatusFungsional.setName("StatusFungsional"); // NOI18N
        StatusFungsional.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                StatusFungsionalKeyPressed(evt);
            }
        });
        FormInput.add(StatusFungsional);
        StatusFungsional.setBounds(694, 90, 160, 23);

        jSeparator2.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator2.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator2.setName("jSeparator2"); // NOI18N
        FormInput.add(jSeparator2);
        jSeparator2.setBounds(0, 200, 880, 1);

        jLabel113.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel113.setText("II. PENGKAJIAN PRA TINDAKAN");
        jLabel113.setName("jLabel113"); // NOI18N
        FormInput.add(jLabel113);
        jLabel113.setBounds(10, 200, 250, 23);

        jLabel114.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel114.setText("Keluhan Utama");
        jLabel114.setName("jLabel114"); // NOI18N
        FormInput.add(jLabel114);
        jLabel114.setBounds(44, 220, 100, 23);

        jLabel115.setText(":");
        jLabel115.setName("jLabel115"); // NOI18N
        FormInput.add(jLabel115);
        jLabel115.setBounds(0, 220, 125, 23);

        scrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane1.setName("scrollPane1"); // NOI18N

        KeluhanUtama.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        KeluhanUtama.setColumns(20);
        KeluhanUtama.setRows(5);
        KeluhanUtama.setName("KeluhanUtama"); // NOI18N
        KeluhanUtama.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanUtamaKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(KeluhanUtama);

        FormInput.add(scrollPane1);
        scrollPane1.setBounds(129, 220, 725, 43);

        jLabel116.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel116.setText("Status Psikologis");
        jLabel116.setName("jLabel116"); // NOI18N
        FormInput.add(jLabel116);
        jLabel116.setBounds(44, 270, 142, 23);

        jLabel117.setText(":");
        jLabel117.setName("jLabel117"); // NOI18N
        FormInput.add(jLabel117);
        jLabel117.setBounds(0, 270, 134, 23);

        StatusPsikologis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tenang", "Takut", "Gelisah", "Marah", "Lain-lain" }));
        StatusPsikologis.setName("StatusPsikologis"); // NOI18N
        StatusPsikologis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                StatusPsikologisKeyPressed(evt);
            }
        });
        FormInput.add(StatusPsikologis);
        StatusPsikologis.setBounds(138, 270, 85, 23);

        KetStatusPsikologis.setFocusTraversalPolicyProvider(true);
        KetStatusPsikologis.setName("KetStatusPsikologis"); // NOI18N
        KetStatusPsikologis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetStatusPsikologisKeyPressed(evt);
            }
        });
        FormInput.add(KetStatusPsikologis);
        KetStatusPsikologis.setBounds(226, 270, 210, 23);

        jLabel119.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel119.setText("Riwayat Penyakit Dahulu :");
        jLabel119.setName("jLabel119"); // NOI18N
        FormInput.add(jLabel119);
        jLabel119.setBounds(44, 300, 142, 23);

        jLabel121.setText("Hipertensi :");
        jLabel121.setName("jLabel121"); // NOI18N
        FormInput.add(jLabel121);
        jLabel121.setBounds(516, 320, 90, 23);

        RiwayatHipertensi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RiwayatHipertensi.setName("RiwayatHipertensi"); // NOI18N
        RiwayatHipertensi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RiwayatHipertensiKeyPressed(evt);
            }
        });
        FormInput.add(RiwayatHipertensi);
        RiwayatHipertensi.setBounds(610, 320, 70, 23);

        jLabel122.setText("Asma :");
        jLabel122.setName("jLabel122"); // NOI18N
        FormInput.add(jLabel122);
        jLabel122.setBounds(720, 350, 60, 23);

        RiwayatAsma.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RiwayatAsma.setName("RiwayatAsma"); // NOI18N
        RiwayatAsma.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RiwayatAsmaKeyPressed(evt);
            }
        });
        FormInput.add(RiwayatAsma);
        RiwayatAsma.setBounds(784, 350, 70, 23);

        jLabel123.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel123.setText("Diabetes Melitus");
        jLabel123.setName("jLabel123"); // NOI18N
        FormInput.add(jLabel123);
        jLabel123.setBounds(99, 320, 110, 23);

        RiwayatDiabetesMelitus.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RiwayatDiabetesMelitus.setName("RiwayatDiabetesMelitus"); // NOI18N
        RiwayatDiabetesMelitus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RiwayatDiabetesMelitusKeyPressed(evt);
            }
        });
        FormInput.add(RiwayatDiabetesMelitus);
        RiwayatDiabetesMelitus.setBounds(192, 320, 70, 23);

        jLabel124.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel124.setText("Jantung Bawaan");
        jLabel124.setName("jLabel124"); // NOI18N
        FormInput.add(jLabel124);
        jLabel124.setBounds(99, 350, 110, 23);

        RiwayatJantungBawaan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RiwayatJantungBawaan.setName("RiwayatJantungBawaan"); // NOI18N
        RiwayatJantungBawaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RiwayatJantungBawaanKeyPressed(evt);
            }
        });
        FormInput.add(RiwayatJantungBawaan);
        RiwayatJantungBawaan.setBounds(191, 350, 70, 23);

        jLabel125.setText("Penyakit Ginjal :");
        jLabel125.setName("jLabel125"); // NOI18N
        FormInput.add(jLabel125);
        jLabel125.setBounds(296, 350, 110, 23);

        RiwayatPenyakitGinjal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RiwayatPenyakitGinjal.setName("RiwayatPenyakitGinjal"); // NOI18N
        RiwayatPenyakitGinjal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RiwayatPenyakitGinjalKeyPressed(evt);
            }
        });
        FormInput.add(RiwayatPenyakitGinjal);
        RiwayatPenyakitGinjal.setBounds(410, 350, 70, 23);

        jLabel126.setText("Kanker :");
        jLabel126.setName("jLabel126"); // NOI18N
        FormInput.add(jLabel126);
        jLabel126.setBounds(720, 320, 60, 23);

        RiwayatKanker.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RiwayatKanker.setName("RiwayatKanker"); // NOI18N
        RiwayatKanker.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RiwayatKankerKeyPressed(evt);
            }
        });
        FormInput.add(RiwayatKanker);
        RiwayatKanker.setBounds(784, 320, 70, 23);

        jLabel127.setText("Operasi :");
        jLabel127.setName("jLabel127"); // NOI18N
        FormInput.add(jLabel127);
        jLabel127.setBounds(516, 350, 90, 23);

        RiwayatOperasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RiwayatOperasi.setName("RiwayatOperasi"); // NOI18N
        RiwayatOperasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RiwayatOperasiKeyPressed(evt);
            }
        });
        FormInput.add(RiwayatOperasi);
        RiwayatOperasi.setBounds(610, 350, 70, 23);

        jLabel128.setText("Tuberkulosis :");
        jLabel128.setName("jLabel128"); // NOI18N
        FormInput.add(jLabel128);
        jLabel128.setBounds(296, 320, 110, 23);

        RiwayatTuberkulosis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RiwayatTuberkulosis.setName("RiwayatTuberkulosis"); // NOI18N
        RiwayatTuberkulosis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RiwayatTuberkulosisKeyPressed(evt);
            }
        });
        FormInput.add(RiwayatTuberkulosis);
        RiwayatTuberkulosis.setBounds(410, 320, 70, 23);

        jLabel129.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel129.setText("Sistem Pernafasan/Sputum :");
        jLabel129.setName("jLabel129"); // NOI18N
        FormInput.add(jLabel129);
        jLabel129.setBounds(44, 380, 142, 23);

        WarnaSputum.setFocusTraversalPolicyProvider(true);
        WarnaSputum.setName("WarnaSputum"); // NOI18N
        WarnaSputum.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                WarnaSputumKeyPressed(evt);
            }
        });
        FormInput.add(WarnaSputum);
        WarnaSputum.setBounds(142, 400, 120, 23);

        jLabel131.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel131.setText("Warna");
        jLabel131.setName("jLabel131"); // NOI18N
        FormInput.add(jLabel131);
        jLabel131.setBounds(99, 400, 60, 23);

        jLabel132.setText("Sputum :");
        jLabel132.setName("jLabel132"); // NOI18N
        FormInput.add(jLabel132);
        jLabel132.setBounds(427, 400, 80, 23);

        KonsistensiSputum.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Kental", "Encer" }));
        KonsistensiSputum.setName("KonsistensiSputum"); // NOI18N
        KonsistensiSputum.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KonsistensiSputumKeyPressed(evt);
            }
        });
        FormInput.add(KonsistensiSputum);
        KonsistensiSputum.setBounds(511, 400, 71, 23);

        jLabel133.setText("Jumlah (cc) :");
        jLabel133.setName("jLabel133"); // NOI18N
        FormInput.add(jLabel133);
        jLabel133.setBounds(276, 400, 90, 23);

        JumlahSputum.setFocusTraversalPolicyProvider(true);
        JumlahSputum.setName("JumlahSputum"); // NOI18N
        JumlahSputum.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JumlahSputumKeyPressed(evt);
            }
        });
        FormInput.add(JumlahSputum);
        JumlahSputum.setBounds(370, 400, 50, 23);

        jLabel134.setText("Lain-lain :");
        jLabel134.setName("jLabel134"); // NOI18N
        FormInput.add(jLabel134);
        jLabel134.setBounds(600, 400, 70, 23);

        PernafasanLainnya.setFocusTraversalPolicyProvider(true);
        PernafasanLainnya.setName("PernafasanLainnya"); // NOI18N
        PernafasanLainnya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PernafasanLainnyaKeyPressed(evt);
            }
        });
        FormInput.add(PernafasanLainnya);
        PernafasanLainnya.setBounds(674, 400, 180, 23);

        jLabel135.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel135.setText("Sistem Pencernaan :");
        jLabel135.setName("jLabel135"); // NOI18N
        FormInput.add(jLabel135);
        jLabel135.setBounds(44, 430, 142, 23);

        jLabel136.setText(":");
        jLabel136.setName("jLabel136"); // NOI18N
        FormInput.add(jLabel136);
        jLabel136.setBounds(0, 450, 175, 23);

        MuntahDarah.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        MuntahDarah.setName("MuntahDarah"); // NOI18N
        MuntahDarah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MuntahDarahKeyPressed(evt);
            }
        });
        FormInput.add(MuntahDarah);
        MuntahDarah.setBounds(179, 450, 70, 23);

        jLabel137.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel137.setText("Muntah Darah");
        jLabel137.setName("jLabel137"); // NOI18N
        FormInput.add(jLabel137);
        jLabel137.setBounds(99, 450, 100, 23);

        jLabel138.setText("BAB :");
        jLabel138.setName("jLabel138"); // NOI18N
        FormInput.add(jLabel138);
        jLabel138.setBounds(253, 450, 40, 23);

        BAB.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Hitam", "Darah Segar" }));
        BAB.setName("BAB"); // NOI18N
        BAB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BABKeyPressed(evt);
            }
        });
        FormInput.add(BAB);
        BAB.setBounds(297, 450, 101, 23);

        jLabel139.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel139.setText("Sistem Perkemihan :");
        jLabel139.setName("jLabel139"); // NOI18N
        FormInput.add(jLabel139);
        jLabel139.setBounds(430, 430, 142, 23);

        jLabel141.setText("Urin/24 Jam (cc) :");
        jLabel141.setName("jLabel141"); // NOI18N
        FormInput.add(jLabel141);
        jLabel141.setBounds(460, 450, 110, 23);

        Urin24Jam.setFocusTraversalPolicyProvider(true);
        Urin24Jam.setName("Urin24Jam"); // NOI18N
        Urin24Jam.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Urin24JamKeyPressed(evt);
            }
        });
        FormInput.add(Urin24Jam);
        Urin24Jam.setBounds(574, 450, 45, 23);

        jLabel142.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel142.setText("Riwayat Pengobatan :");
        jLabel142.setName("jLabel142"); // NOI18N
        FormInput.add(jLabel142);
        jLabel142.setBounds(44, 480, 142, 23);

        DoubleAntiplatelet.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        DoubleAntiplatelet.setName("DoubleAntiplatelet"); // NOI18N
        DoubleAntiplatelet.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DoubleAntiplateletKeyPressed(evt);
            }
        });
        FormInput.add(DoubleAntiplatelet);
        DoubleAntiplatelet.setBounds(206, 530, 70, 23);

        jLabel144.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel144.setText("Double Antiplatelet");
        jLabel144.setName("jLabel144"); // NOI18N
        FormInput.add(jLabel144);
        jLabel144.setBounds(99, 530, 140, 23);

        jLabel145.setText("Lama Penggunaan :");
        jLabel145.setName("jLabel145"); // NOI18N
        FormInput.add(jLabel145);
        jLabel145.setBounds(280, 530, 110, 23);

        LamaDoubleAntiplatelet.setFocusTraversalPolicyProvider(true);
        LamaDoubleAntiplatelet.setName("LamaDoubleAntiplatelet"); // NOI18N
        LamaDoubleAntiplatelet.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LamaDoubleAntiplateletKeyPressed(evt);
            }
        });
        FormInput.add(LamaDoubleAntiplatelet);
        LamaDoubleAntiplatelet.setBounds(394, 530, 125, 23);

        BetaBloker.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BetaBloker.setName("BetaBloker"); // NOI18N
        BetaBloker.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BetaBlokerKeyPressed(evt);
            }
        });
        FormInput.add(BetaBloker);
        BetaBloker.setBounds(166, 500, 70, 23);

        jLabel146.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel146.setText("Beta Bloker");
        jLabel146.setName("jLabel146"); // NOI18N
        FormInput.add(jLabel146);
        jLabel146.setBounds(99, 500, 110, 23);

        jLabel147.setText("Lama Penggunaan :");
        jLabel147.setName("jLabel147"); // NOI18N
        FormInput.add(jLabel147);
        jLabel147.setBounds(240, 500, 110, 23);

        LamaBetaBloker.setFocusTraversalPolicyProvider(true);
        LamaBetaBloker.setName("LamaBetaBloker"); // NOI18N
        LamaBetaBloker.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LamaBetaBlokerKeyPressed(evt);
            }
        });
        FormInput.add(LamaBetaBloker);
        LamaBetaBloker.setBounds(354, 500, 125, 23);

        jLabel148.setText("BAB :");
        jLabel148.setName("jLabel148"); // NOI18N
        FormInput.add(jLabel148);
        jLabel148.setBounds(498, 500, 40, 23);

        PengobatanBAB.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PengobatanBAB.setName("PengobatanBAB"); // NOI18N
        PengobatanBAB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PengobatanBABKeyPressed(evt);
            }
        });
        FormInput.add(PengobatanBAB);
        PengobatanBAB.setBounds(542, 500, 70, 23);

        jLabel149.setText("Lama Penggunaan :");
        jLabel149.setName("jLabel149"); // NOI18N
        FormInput.add(jLabel149);
        jLabel149.setBounds(615, 500, 110, 23);

        LamaPengobatanBAB.setFocusTraversalPolicyProvider(true);
        LamaPengobatanBAB.setName("LamaPengobatanBAB"); // NOI18N
        LamaPengobatanBAB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LamaPengobatanBABKeyPressed(evt);
            }
        });
        FormInput.add(LamaPengobatanBAB);
        LamaPengobatanBAB.setBounds(729, 500, 125, 23);

        jLabel150.setText("Riwayat Alergi :");
        jLabel150.setName("jLabel150"); // NOI18N
        FormInput.add(jLabel150);
        jLabel150.setBounds(460, 270, 100, 23);

        Alergi.setFocusTraversalPolicyProvider(true);
        Alergi.setName("Alergi"); // NOI18N
        Alergi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlergiKeyPressed(evt);
            }
        });
        FormInput.add(Alergi);
        Alergi.setBounds(564, 270, 290, 23);

        jLabel152.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel152.setText("Tanda Vital :");
        jLabel152.setName("jLabel152"); // NOI18N
        FormInput.add(jLabel152);
        jLabel152.setBounds(44, 560, 100, 23);

        jLabel153.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel153.setText("TD");
        jLabel153.setName("jLabel153"); // NOI18N
        FormInput.add(jLabel153);
        jLabel153.setBounds(99, 580, 42, 23);

        TD.setFocusTraversalPolicyProvider(true);
        TD.setName("TD"); // NOI18N
        TD.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TDKeyPressed(evt);
            }
        });
        FormInput.add(TD);
        TD.setBounds(124, 580, 70, 23);

        jLabel154.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel154.setText("mmHg");
        jLabel154.setName("jLabel154"); // NOI18N
        FormInput.add(jLabel154);
        jLabel154.setBounds(197, 580, 35, 23);

        jLabel155.setText("Nadi :");
        jLabel155.setName("jLabel155"); // NOI18N
        FormInput.add(jLabel155);
        jLabel155.setBounds(255, 580, 46, 23);

        Nadi.setFocusTraversalPolicyProvider(true);
        Nadi.setName("Nadi"); // NOI18N
        Nadi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NadiKeyPressed(evt);
            }
        });
        FormInput.add(Nadi);
        Nadi.setBounds(305, 580, 50, 23);

        jLabel156.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel156.setText("x/menit");
        jLabel156.setName("jLabel156"); // NOI18N
        FormInput.add(jLabel156);
        jLabel156.setBounds(358, 580, 42, 23);

        jLabel157.setText("Saturasi :");
        jLabel157.setName("jLabel157"); // NOI18N
        FormInput.add(jLabel157);
        jLabel157.setBounds(432, 580, 56, 23);

        Saturasi.setFocusTraversalPolicyProvider(true);
        Saturasi.setName("Saturasi"); // NOI18N
        Saturasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SaturasiKeyPressed(evt);
            }
        });
        FormInput.add(Saturasi);
        Saturasi.setBounds(492, 580, 50, 23);

        jLabel158.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel158.setText("%");
        jLabel158.setName("jLabel158"); // NOI18N
        FormInput.add(jLabel158);
        jLabel158.setBounds(545, 580, 15, 23);

        jLabel159.setText("RR :");
        jLabel159.setName("jLabel159"); // NOI18N
        FormInput.add(jLabel159);
        jLabel159.setBounds(580, 580, 36, 23);

        RR.setFocusTraversalPolicyProvider(true);
        RR.setName("RR"); // NOI18N
        RR.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RRKeyPressed(evt);
            }
        });
        FormInput.add(RR);
        RR.setBounds(620, 580, 50, 23);

        jLabel160.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel160.setText("x/menit");
        jLabel160.setName("jLabel160"); // NOI18N
        FormInput.add(jLabel160);
        jLabel160.setBounds(673, 580, 42, 23);

        jLabel161.setText("Suhu :");
        jLabel161.setName("jLabel161"); // NOI18N
        FormInput.add(jLabel161);
        jLabel161.setBounds(734, 580, 46, 23);

        Suhu.setFocusTraversalPolicyProvider(true);
        Suhu.setName("Suhu"); // NOI18N
        Suhu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SuhuKeyPressed(evt);
            }
        });
        FormInput.add(Suhu);
        Suhu.setBounds(784, 580, 50, 23);

        jLabel162.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel162.setText("°C");
        jLabel162.setName("jLabel162"); // NOI18N
        FormInput.add(jLabel162);
        jLabel162.setBounds(837, 580, 20, 23);

        jLabel163.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel163.setText("Tes Allen/Radialis :");
        jLabel163.setName("jLabel163"); // NOI18N
        FormInput.add(jLabel163);
        jLabel163.setBounds(44, 610, 142, 23);

        jLabel165.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel165.setText("Kanan");
        jLabel165.setName("jLabel165"); // NOI18N
        FormInput.add(jLabel165);
        jLabel165.setBounds(99, 630, 60, 23);

        AllenRadialisKanan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Adekuat", "Tidak Adekuat" }));
        AllenRadialisKanan.setName("AllenRadialisKanan"); // NOI18N
        AllenRadialisKanan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AllenRadialisKananKeyPressed(evt);
            }
        });
        FormInput.add(AllenRadialisKanan);
        AllenRadialisKanan.setBounds(140, 630, 110, 23);

        jLabel166.setText("Kiri :");
        jLabel166.setName("jLabel166"); // NOI18N
        FormInput.add(jLabel166);
        jLabel166.setBounds(250, 630, 60, 23);

        AllenRadialisKiri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Adekuat", "Tidak Adekuat" }));
        AllenRadialisKiri.setName("AllenRadialisKiri"); // NOI18N
        AllenRadialisKiri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AllenRadialisKiriKeyPressed(evt);
            }
        });
        FormInput.add(AllenRadialisKiri);
        AllenRadialisKiri.setBounds(314, 630, 110, 23);

        jLabel167.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel167.setText("Arteri Dorsalis Pedis :");
        jLabel167.setName("jLabel167"); // NOI18N
        FormInput.add(jLabel167);
        jLabel167.setBounds(493, 610, 142, 23);

        jLabel169.setText("Kanan :");
        jLabel169.setName("jLabel169"); // NOI18N
        FormInput.add(jLabel169);
        jLabel169.setBounds(470, 630, 100, 23);

        DorsalisPedisKanan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Adekuat", "Tidak Adekuat" }));
        DorsalisPedisKanan.setName("DorsalisPedisKanan"); // NOI18N
        DorsalisPedisKanan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DorsalisPedisKananKeyPressed(evt);
            }
        });
        FormInput.add(DorsalisPedisKanan);
        DorsalisPedisKanan.setBounds(573, 630, 110, 23);

        jLabel170.setText("Kiri :");
        jLabel170.setName("jLabel170"); // NOI18N
        FormInput.add(jLabel170);
        jLabel170.setBounds(700, 630, 40, 23);

        DorsalisPedisKiri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Adekuat", "Tidak Adekuat" }));
        DorsalisPedisKiri.setName("DorsalisPedisKiri"); // NOI18N
        DorsalisPedisKiri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DorsalisPedisKiriKeyPressed(evt);
            }
        });
        FormInput.add(DorsalisPedisKiri);
        DorsalisPedisKiri.setBounds(744, 630, 110, 23);

        jLabel171.setText("BB :");
        jLabel171.setName("jLabel171"); // NOI18N
        FormInput.add(jLabel171);
        jLabel171.setBounds(640, 430, 30, 23);

        BB.setFocusTraversalPolicyProvider(true);
        BB.setName("BB"); // NOI18N
        BB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BBKeyPressed(evt);
            }
        });
        FormInput.add(BB);
        BB.setBounds(674, 430, 45, 23);

        jLabel173.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel173.setText("Kg");
        jLabel173.setName("jLabel173"); // NOI18N
        FormInput.add(jLabel173);
        jLabel173.setBounds(722, 430, 20, 23);

        jLabel174.setText("TB :");
        jLabel174.setName("jLabel174"); // NOI18N
        FormInput.add(jLabel174);
        jLabel174.setBounds(745, 430, 40, 23);

        TB.setFocusTraversalPolicyProvider(true);
        TB.setName("TB"); // NOI18N
        TB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TBKeyPressed(evt);
            }
        });
        FormInput.add(TB);
        TB.setBounds(789, 430, 45, 23);

        jLabel175.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel175.setText("cm");
        jLabel175.setName("jLabel175"); // NOI18N
        FormInput.add(jLabel175);
        jLabel175.setBounds(837, 430, 20, 23);

        jLabel176.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel176.setText("Keluhan Nyeri :");
        jLabel176.setName("jLabel176"); // NOI18N
        FormInput.add(jLabel176);
        jLabel176.setBounds(44, 660, 142, 23);

        Nyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        Nyeri.setName("Nyeri"); // NOI18N
        Nyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NyeriKeyPressed(evt);
            }
        });
        FormInput.add(Nyeri);
        Nyeri.setBounds(99, 680, 70, 23);

        jLabel178.setText("Lokasi :");
        jLabel178.setName("jLabel178"); // NOI18N
        FormInput.add(jLabel178);
        jLabel178.setBounds(193, 680, 48, 23);

        LokasiNyeri.setFocusTraversalPolicyProvider(true);
        LokasiNyeri.setName("LokasiNyeri"); // NOI18N
        LokasiNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LokasiNyeriKeyPressed(evt);
            }
        });
        FormInput.add(LokasiNyeri);
        LokasiNyeri.setBounds(245, 680, 170, 23);

        jLabel179.setText("Pencetus Nyeri (P) :");
        jLabel179.setName("jLabel179"); // NOI18N
        FormInput.add(jLabel179);
        jLabel179.setBounds(438, 680, 110, 23);

        PencetusNyeri.setFocusTraversalPolicyProvider(true);
        PencetusNyeri.setName("PencetusNyeri"); // NOI18N
        PencetusNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PencetusNyeriKeyPressed(evt);
            }
        });
        FormInput.add(PencetusNyeri);
        PencetusNyeri.setBounds(552, 680, 170, 23);

        jLabel180.setText("Skala (S) :");
        jLabel180.setName("jLabel180"); // NOI18N
        FormInput.add(jLabel180);
        jLabel180.setBounds(735, 680, 70, 23);

        SkalaNyeri.setFocusTraversalPolicyProvider(true);
        SkalaNyeri.setName("SkalaNyeri"); // NOI18N
        SkalaNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaNyeriKeyPressed(evt);
            }
        });
        FormInput.add(SkalaNyeri);
        SkalaNyeri.setBounds(809, 680, 45, 23);

        jLabel181.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel181.setText("Kualitas (Q)");
        jLabel181.setName("jLabel181"); // NOI18N
        FormInput.add(jLabel181);
        jLabel181.setBounds(99, 710, 70, 23);

        KualitasNyeri.setFocusTraversalPolicyProvider(true);
        KualitasNyeri.setName("KualitasNyeri"); // NOI18N
        KualitasNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KualitasNyeriKeyPressed(evt);
            }
        });
        FormInput.add(KualitasNyeri);
        KualitasNyeri.setBounds(168, 710, 125, 23);

        jLabel182.setText("Lama (T) Menit :");
        jLabel182.setName("jLabel182"); // NOI18N
        FormInput.add(jLabel182);
        jLabel182.setBounds(300, 710, 100, 23);

        LamaNyeri.setFocusTraversalPolicyProvider(true);
        LamaNyeri.setName("LamaNyeri"); // NOI18N
        LamaNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LamaNyeriKeyPressed(evt);
            }
        });
        FormInput.add(LamaNyeri);
        LamaNyeri.setBounds(404, 710, 45, 23);

        jLabel183.setText("Penjalaran (R) :");
        jLabel183.setName("jLabel183"); // NOI18N
        FormInput.add(jLabel183);
        jLabel183.setBounds(452, 710, 100, 23);

        PenjalaranNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PenjalaranNyeri.setName("PenjalaranNyeri"); // NOI18N
        PenjalaranNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenjalaranNyeriKeyPressed(evt);
            }
        });
        FormInput.add(PenjalaranNyeri);
        PenjalaranNyeri.setBounds(556, 710, 70, 23);

        jLabel184.setText("Penjalaran Ke :");
        jLabel184.setName("jLabel184"); // NOI18N
        FormInput.add(jLabel184);
        jLabel184.setBounds(635, 710, 90, 23);

        PenjalaranNyeriKe.setFocusTraversalPolicyProvider(true);
        PenjalaranNyeriKe.setName("PenjalaranNyeriKe"); // NOI18N
        PenjalaranNyeriKe.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenjalaranNyeriKeKeyPressed(evt);
            }
        });
        FormInput.add(PenjalaranNyeriKe);
        PenjalaranNyeriKe.setBounds(729, 710, 125, 23);

        jLabel185.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel185.setText("Kebutuhan Edukasi :");
        jLabel185.setName("jLabel185"); // NOI18N
        FormInput.add(jLabel185);
        jLabel185.setBounds(44, 740, 142, 23);

        jLabel187.setText("Obat-obatan :");
        jLabel187.setName("jLabel187"); // NOI18N
        FormInput.add(jLabel187);
        jLabel187.setBounds(512, 760, 90, 23);

        EdukasiObat.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        EdukasiObat.setName("EdukasiObat"); // NOI18N
        EdukasiObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                EdukasiObatKeyPressed(evt);
            }
        });
        FormInput.add(EdukasiObat);
        EdukasiObat.setBounds(606, 760, 70, 23);

        jLabel188.setText("Diet Dan Nutrisi :");
        jLabel188.setName("jLabel188"); // NOI18N
        FormInput.add(jLabel188);
        jLabel188.setBounds(308, 790, 110, 23);

        EdukasiDietNutrisi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        EdukasiDietNutrisi.setName("EdukasiDietNutrisi"); // NOI18N
        EdukasiDietNutrisi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                EdukasiDietNutrisiKeyPressed(evt);
            }
        });
        FormInput.add(EdukasiDietNutrisi);
        EdukasiDietNutrisi.setBounds(422, 790, 70, 23);

        jLabel189.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel189.setText("Diagnosa & Manajemen");
        jLabel189.setName("jLabel189"); // NOI18N
        FormInput.add(jLabel189);
        jLabel189.setBounds(99, 790, 150, 23);

        EdukasiDiagnosaManajemen.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        EdukasiDiagnosaManajemen.setName("EdukasiDiagnosaManajemen"); // NOI18N
        EdukasiDiagnosaManajemen.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                EdukasiDiagnosaManajemenKeyPressed(evt);
            }
        });
        FormInput.add(EdukasiDiagnosaManajemen);
        EdukasiDiagnosaManajemen.setBounds(224, 790, 70, 23);

        jLabel190.setText("Perawatan Luka :");
        jLabel190.setName("jLabel190"); // NOI18N
        FormInput.add(jLabel190);
        jLabel190.setBounds(515, 790, 100, 23);

        EdukasiPerawatanLuka.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        EdukasiPerawatanLuka.setName("EdukasiPerawatanLuka"); // NOI18N
        EdukasiPerawatanLuka.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                EdukasiPerawatanLukaKeyPressed(evt);
            }
        });
        FormInput.add(EdukasiPerawatanLuka);
        EdukasiPerawatanLuka.setBounds(619, 790, 70, 23);

        jLabel191.setText("Rehabilitasi :");
        jLabel191.setName("jLabel191"); // NOI18N
        FormInput.add(jLabel191);
        jLabel191.setBounds(700, 760, 80, 23);

        EdukasiRehabilitasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        EdukasiRehabilitasi.setName("EdukasiRehabilitasi"); // NOI18N
        EdukasiRehabilitasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                EdukasiRehabilitasiKeyPressed(evt);
            }
        });
        FormInput.add(EdukasiRehabilitasi);
        EdukasiRehabilitasi.setBounds(784, 760, 70, 23);

        jLabel192.setText("Manajemen Nyeri :");
        jLabel192.setName("jLabel192"); // NOI18N
        FormInput.add(jLabel192);
        jLabel192.setBounds(320, 760, 100, 23);

        EdukasiManajemenNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        EdukasiManajemenNyeri.setName("EdukasiManajemenNyeri"); // NOI18N
        EdukasiManajemenNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                EdukasiManajemenNyeriKeyPressed(evt);
            }
        });
        FormInput.add(EdukasiManajemenNyeri);
        EdukasiManajemenNyeri.setBounds(424, 760, 70, 23);

        jLabel193.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel193.setText("Diagnostik Non Invasif");
        jLabel193.setName("jLabel193"); // NOI18N
        FormInput.add(jLabel193);
        jLabel193.setBounds(99, 760, 150, 23);

        EdukasiDiagnostikNonInvasif.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        EdukasiDiagnostikNonInvasif.setName("EdukasiDiagnostikNonInvasif"); // NOI18N
        EdukasiDiagnostikNonInvasif.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                EdukasiDiagnostikNonInvasifKeyPressed(evt);
            }
        });
        FormInput.add(EdukasiDiagnostikNonInvasif);
        EdukasiDiagnostikNonInvasif.setBounds(219, 760, 70, 23);

        jLabel194.setText("Intervensi :");
        jLabel194.setName("jLabel194"); // NOI18N
        FormInput.add(jLabel194);
        jLabel194.setBounds(700, 790, 80, 23);

        EdukasiIntervensiNonBedah.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        EdukasiIntervensiNonBedah.setName("EdukasiIntervensiNonBedah"); // NOI18N
        EdukasiIntervensiNonBedah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                EdukasiIntervensiNonBedahKeyPressed(evt);
            }
        });
        FormInput.add(EdukasiIntervensiNonBedah);
        EdukasiIntervensiNonBedah.setBounds(784, 790, 70, 23);

        jLabel195.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel195.setText("Lain-lain");
        jLabel195.setName("jLabel195"); // NOI18N
        FormInput.add(jLabel195);
        jLabel195.setBounds(99, 820, 60, 23);

        EdukasiLainnya.setFocusTraversalPolicyProvider(true);
        EdukasiLainnya.setName("EdukasiLainnya"); // NOI18N
        EdukasiLainnya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                EdukasiLainnyaKeyPressed(evt);
            }
        });
        FormInput.add(EdukasiLainnya);
        EdukasiLainnya.setBounds(152, 820, 340, 23);

        jLabel196.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel196.setText("Laboratorium :");
        jLabel196.setName("jLabel196"); // NOI18N
        FormInput.add(jLabel196);
        jLabel196.setBounds(44, 850, 142, 23);

        jLabel198.setText("Hb :");
        jLabel198.setName("jLabel198"); // NOI18N
        FormInput.add(jLabel198);
        jLabel198.setBounds(480, 900, 50, 23);

        LabHb.setFocusTraversalPolicyProvider(true);
        LabHb.setName("LabHb"); // NOI18N
        LabHb.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LabHbKeyPressed(evt);
            }
        });
        FormInput.add(LabHb);
        LabHb.setBounds(534, 900, 55, 23);

        jLabel199.setText("Ht :");
        jLabel199.setName("jLabel199"); // NOI18N
        FormInput.add(jLabel199);
        jLabel199.setBounds(230, 870, 30, 23);

        LabHt.setFocusTraversalPolicyProvider(true);
        LabHt.setName("LabHt"); // NOI18N
        LabHt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LabHtKeyPressed(evt);
            }
        });
        FormInput.add(LabHt);
        LabHt.setBounds(264, 870, 55, 23);

        jLabel200.setText("Leukosit :");
        jLabel200.setName("jLabel200"); // NOI18N
        FormInput.add(jLabel200);
        jLabel200.setBounds(325, 870, 90, 23);

        LabLeukosit.setFocusTraversalPolicyProvider(true);
        LabLeukosit.setName("LabLeukosit"); // NOI18N
        LabLeukosit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LabLeukositKeyPressed(evt);
            }
        });
        FormInput.add(LabLeukosit);
        LabLeukosit.setBounds(419, 870, 55, 23);

        jLabel201.setText("Na :");
        jLabel201.setName("jLabel201"); // NOI18N
        FormInput.add(jLabel201);
        jLabel201.setBounds(490, 870, 50, 23);

        LabNatrium.setFocusTraversalPolicyProvider(true);
        LabNatrium.setName("LabNatrium"); // NOI18N
        LabNatrium.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LabNatriumKeyPressed(evt);
            }
        });
        FormInput.add(LabNatrium);
        LabNatrium.setBounds(544, 870, 55, 23);

        jLabel202.setText("Ur :");
        jLabel202.setName("jLabel202"); // NOI18N
        FormInput.add(jLabel202);
        jLabel202.setBounds(755, 900, 40, 23);

        LabUreum.setFocusTraversalPolicyProvider(true);
        LabUreum.setName("LabUreum"); // NOI18N
        LabUreum.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LabUreumKeyPressed(evt);
            }
        });
        FormInput.add(LabUreum);
        LabUreum.setBounds(799, 900, 55, 23);

        jLabel203.setText("Cr :");
        jLabel203.setName("jLabel203"); // NOI18N
        FormInput.add(jLabel203);
        jLabel203.setBounds(755, 870, 40, 23);

        LabKreatinin.setFocusTraversalPolicyProvider(true);
        LabKreatinin.setName("LabKreatinin"); // NOI18N
        LabKreatinin.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LabKreatininKeyPressed(evt);
            }
        });
        FormInput.add(LabKreatinin);
        LabKreatinin.setBounds(799, 870, 55, 23);

        LabHBsAg.setFocusTraversalPolicyProvider(true);
        LabHBsAg.setName("LabHBsAg"); // NOI18N
        LabHBsAg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LabHBsAgKeyPressed(evt);
            }
        });
        FormInput.add(LabHBsAg);
        LabHBsAg.setBounds(141, 900, 55, 23);

        jLabel204.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel204.setText("HBsAg");
        jLabel204.setName("jLabel204"); // NOI18N
        FormInput.add(jLabel204);
        jLabel204.setBounds(99, 900, 50, 23);

        jLabel205.setText("K :");
        jLabel205.setName("jLabel205"); // NOI18N
        FormInput.add(jLabel205);
        jLabel205.setBounds(205, 900, 50, 23);

        LabKalium.setFocusTraversalPolicyProvider(true);
        LabKalium.setName("LabKalium"); // NOI18N
        LabKalium.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LabKaliumKeyPressed(evt);
            }
        });
        FormInput.add(LabKalium);
        LabKalium.setBounds(259, 900, 55, 23);

        jLabel206.setText("Anti HCV :");
        jLabel206.setName("jLabel206"); // NOI18N
        FormInput.add(jLabel206);
        jLabel206.setBounds(320, 900, 90, 23);

        LabAntiHCV.setFocusTraversalPolicyProvider(true);
        LabAntiHCV.setName("LabAntiHCV"); // NOI18N
        LabAntiHCV.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LabAntiHCVKeyPressed(evt);
            }
        });
        FormInput.add(LabAntiHCV);
        LabAntiHCV.setBounds(414, 900, 55, 23);

        LabPTINR.setFocusTraversalPolicyProvider(true);
        LabPTINR.setName("LabPTINR"); // NOI18N
        LabPTINR.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LabPTINRKeyPressed(evt);
            }
        });
        FormInput.add(LabPTINR);
        LabPTINR.setBounds(144, 870, 55, 23);

        jLabel207.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel207.setText("PT/INR");
        jLabel207.setName("jLabel207"); // NOI18N
        FormInput.add(jLabel207);
        jLabel207.setBounds(99, 870, 50, 23);

        jLabel208.setText("PT/APTT :");
        jLabel208.setName("jLabel208"); // NOI18N
        FormInput.add(jLabel208);
        jLabel208.setBounds(608, 900, 70, 23);

        LabPTAPTT.setFocusTraversalPolicyProvider(true);
        LabPTAPTT.setName("LabPTAPTT"); // NOI18N
        LabPTAPTT.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LabPTAPTTKeyPressed(evt);
            }
        });
        FormInput.add(LabPTAPTT);
        LabPTAPTT.setBounds(682, 900, 55, 23);

        jLabel209.setText("GDS :");
        jLabel209.setName("jLabel209"); // NOI18N
        FormInput.add(jLabel209);
        jLabel209.setBounds(621, 870, 50, 23);

        LabGDS.setFocusTraversalPolicyProvider(true);
        LabGDS.setName("LabGDS"); // NOI18N
        LabGDS.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LabGDSKeyPressed(evt);
            }
        });
        FormInput.add(LabGDS);
        LabGDS.setBounds(675, 870, 55, 23);

        jLabel210.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel210.setText("Skor Skrining Jatuh");
        jLabel210.setName("jLabel210"); // NOI18N
        FormInput.add(jLabel210);
        jLabel210.setBounds(44, 930, 110, 23);

        SkorJatuh.setFocusTraversalPolicyProvider(true);
        SkorJatuh.setName("SkorJatuh"); // NOI18N
        SkorJatuh.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkorJatuhKeyPressed(evt);
            }
        });
        FormInput.add(SkorJatuh);
        SkorJatuh.setBounds(148, 930, 40, 23);

        jLabel212.setText("Kategori Risiko Jatuh :");
        jLabel212.setName("jLabel212"); // NOI18N
        FormInput.add(jLabel212);
        jLabel212.setBounds(200, 930, 120, 23);

        RisikoJatuh.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Risiko Rendah", "Risiko Sedang", "Risiko Tinggi" }));
        RisikoJatuh.setName("RisikoJatuh"); // NOI18N
        RisikoJatuh.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RisikoJatuhKeyPressed(evt);
            }
        });
        FormInput.add(RisikoJatuh);
        RisikoJatuh.setBounds(324, 930, 110, 23);

        jLabel213.setText("Hasil Echo :");
        jLabel213.setName("jLabel213"); // NOI18N
        FormInput.add(jLabel213);
        jLabel213.setBounds(441, 930, 70, 23);

        HasilEcho.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        HasilEcho.setName("HasilEcho"); // NOI18N
        HasilEcho.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HasilEchoKeyPressed(evt);
            }
        });
        FormInput.add(HasilEcho);
        HasilEcho.setBounds(515, 930, 90, 23);

        jLabel215.setText("Kesan Echo :");
        jLabel215.setName("jLabel215"); // NOI18N
        FormInput.add(jLabel215);
        jLabel215.setBounds(607, 930, 80, 23);

        KesanEcho.setFocusTraversalPolicyProvider(true);
        KesanEcho.setName("KesanEcho"); // NOI18N
        KesanEcho.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KesanEchoKeyPressed(evt);
            }
        });
        FormInput.add(KesanEcho);
        KesanEcho.setBounds(691, 930, 163, 23);

        jSeparator3.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator3.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator3.setName("jSeparator3"); // NOI18N
        FormInput.add(jSeparator3);
        jSeparator3.setBounds(0, 960, 880, 1);

        jLabel216.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel216.setText("III. MASALAH KEPERAWATAN");
        jLabel216.setName("jLabel216"); // NOI18N
        FormInput.add(jLabel216);
        jLabel216.setBounds(10, 960, 250, 23);

        jLabel217.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel217.setText("Penurunan Curah Jantung");
        jLabel217.setName("jLabel217"); // NOI18N
        FormInput.add(jLabel217);
        jLabel217.setBounds(44, 980, 150, 23);

        MasalahCurahJantung.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        MasalahCurahJantung.setName("MasalahCurahJantung"); // NOI18N
        MasalahCurahJantung.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MasalahCurahJantungKeyPressed(evt);
            }
        });
        FormInput.add(MasalahCurahJantung);
        MasalahCurahJantung.setBounds(181, 980, 70, 23);

        MasalahPerfusiJantung.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        MasalahPerfusiJantung.setName("MasalahPerfusiJantung"); // NOI18N
        MasalahPerfusiJantung.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MasalahPerfusiJantungKeyPressed(evt);
            }
        });
        FormInput.add(MasalahPerfusiJantung);
        MasalahPerfusiJantung.setBounds(186, 1010, 70, 23);

        jLabel218.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel218.setText("Penurunan Perfusi Jantung");
        jLabel218.setName("jLabel218"); // NOI18N
        FormInput.add(jLabel218);
        jLabel218.setBounds(44, 1010, 170, 23);

        jLabel219.setText("Nyeri :");
        jLabel219.setName("jLabel219"); // NOI18N
        FormInput.add(jLabel219);
        jLabel219.setBounds(720, 980, 60, 23);

        MasalahNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        MasalahNyeri.setName("MasalahNyeri"); // NOI18N
        MasalahNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MasalahNyeriKeyPressed(evt);
            }
        });
        FormInput.add(MasalahNyeri);
        MasalahNyeri.setBounds(784, 980, 70, 23);

        jLabel220.setText("Risiko Tinggi Infeksi :");
        jLabel220.setName("jLabel220"); // NOI18N
        FormInput.add(jLabel220);
        jLabel220.setBounds(270, 980, 136, 23);

        MasalahRisikoInfeksi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        MasalahRisikoInfeksi.setName("MasalahRisikoInfeksi"); // NOI18N
        MasalahRisikoInfeksi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MasalahRisikoInfeksiKeyPressed(evt);
            }
        });
        FormInput.add(MasalahRisikoInfeksi);
        MasalahRisikoInfeksi.setBounds(410, 980, 70, 23);

        jLabel221.setText("Risiko Perdarahan :");
        jLabel221.setName("jLabel221"); // NOI18N
        FormInput.add(jLabel221);
        jLabel221.setBounds(500, 980, 126, 23);

        MasalahRisikoPerdarahan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        MasalahRisikoPerdarahan.setName("MasalahRisikoPerdarahan"); // NOI18N
        MasalahRisikoPerdarahan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MasalahRisikoPerdarahanKeyPressed(evt);
            }
        });
        FormInput.add(MasalahRisikoPerdarahan);
        MasalahRisikoPerdarahan.setBounds(630, 980, 70, 23);

        jLabel222.setText("Risiko Jatuh :");
        jLabel222.setName("jLabel222"); // NOI18N
        FormInput.add(jLabel222);
        jLabel222.setBounds(286, 1010, 90, 23);

        MasalahRisikoJatuh.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        MasalahRisikoJatuh.setName("MasalahRisikoJatuh"); // NOI18N
        MasalahRisikoJatuh.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MasalahRisikoJatuhKeyPressed(evt);
            }
        });
        FormInput.add(MasalahRisikoJatuh);
        MasalahRisikoJatuh.setBounds(380, 1010, 70, 23);

        jSeparator4.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator4.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator4.setName("jSeparator4"); // NOI18N
        FormInput.add(jSeparator4);
        jSeparator4.setBounds(0, 1040, 880, 1);

        jLabel223.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel223.setText("IV. RENCANA TINDAKAN KEPERAWATAN (MANDIRI)");
        jLabel223.setName("jLabel223"); // NOI18N
        FormInput.add(jLabel223);
        jLabel223.setBounds(10, 1040, 300, 23);

        RencanaManajemenNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RencanaManajemenNyeri.setName("RencanaManajemenNyeri"); // NOI18N
        RencanaManajemenNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RencanaManajemenNyeriKeyPressed(evt);
            }
        });
        FormInput.add(RencanaManajemenNyeri);
        RencanaManajemenNyeri.setBounds(139, 1060, 70, 23);

        jLabel224.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel224.setText("Manajemen Nyeri");
        jLabel224.setName("jLabel224"); // NOI18N
        FormInput.add(jLabel224);
        jLabel224.setBounds(44, 1060, 100, 23);

        jLabel225.setText("Monitoring Perdarahan :");
        jLabel225.setName("jLabel225"); // NOI18N
        FormInput.add(jLabel225);
        jLabel225.setBounds(435, 1060, 130, 23);

        RencanaMonitoringPerdarahan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RencanaMonitoringPerdarahan.setName("RencanaMonitoringPerdarahan"); // NOI18N
        RencanaMonitoringPerdarahan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RencanaMonitoringPerdarahanKeyPressed(evt);
            }
        });
        FormInput.add(RencanaMonitoringPerdarahan);
        RencanaMonitoringPerdarahan.setBounds(569, 1060, 70, 23);

        jLabel226.setText("Monitoring Tanda Vital :");
        jLabel226.setName("jLabel226"); // NOI18N
        FormInput.add(jLabel226);
        jLabel226.setBounds(644, 1060, 136, 23);

        RencanaMonitoringTTV.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RencanaMonitoringTTV.setName("RencanaMonitoringTTV"); // NOI18N
        RencanaMonitoringTTV.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RencanaMonitoringTTVKeyPressed(evt);
            }
        });
        FormInput.add(RencanaMonitoringTTV);
        RencanaMonitoringTTV.setBounds(784, 1060, 70, 23);

        jLabel227.setText("Monitoring Kesadaran :");
        jLabel227.setName("jLabel227"); // NOI18N
        FormInput.add(jLabel227);
        jLabel227.setBounds(220, 1060, 128, 23);

        RencanaMonitoringKesadaran.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RencanaMonitoringKesadaran.setName("RencanaMonitoringKesadaran"); // NOI18N
        RencanaMonitoringKesadaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RencanaMonitoringKesadaranKeyPressed(evt);
            }
        });
        FormInput.add(RencanaMonitoringKesadaran);
        RencanaMonitoringKesadaran.setBounds(352, 1060, 70, 23);

        jLabel228.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel228.setText("Lain-lain");
        jLabel228.setName("jLabel228"); // NOI18N
        FormInput.add(jLabel228);
        jLabel228.setBounds(44, 1090, 80, 23);

        RencanaLainnya.setFocusTraversalPolicyProvider(true);
        RencanaLainnya.setName("RencanaLainnya"); // NOI18N
        RencanaLainnya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RencanaLainnyaKeyPressed(evt);
            }
        });
        FormInput.add(RencanaLainnya);
        RencanaLainnya.setBounds(97, 1090, 757, 23);

        jLabel104.setText(":");
        jLabel104.setName("jLabel104"); // NOI18N
        FormInput.add(jLabel104);
        jLabel104.setBounds(0, 140, 200, 23);

        jLabel112.setText(":");
        jLabel112.setName("jLabel112"); // NOI18N
        FormInput.add(jLabel112);
        jLabel112.setBounds(0, 170, 221, 23);

        jLabel118.setText(":");
        jLabel118.setName("jLabel118"); // NOI18N
        FormInput.add(jLabel118);
        jLabel118.setBounds(0, 320, 188, 23);

        jLabel120.setText(":");
        jLabel120.setName("jLabel120"); // NOI18N
        FormInput.add(jLabel120);
        jLabel120.setBounds(0, 350, 187, 23);

        jLabel130.setText(":");
        jLabel130.setName("jLabel130"); // NOI18N
        FormInput.add(jLabel130);
        jLabel130.setBounds(0, 400, 138, 23);

        jLabel140.setText(":");
        jLabel140.setName("jLabel140"); // NOI18N
        FormInput.add(jLabel140);
        jLabel140.setBounds(0, 530, 202, 23);

        jLabel143.setText(":");
        jLabel143.setName("jLabel143"); // NOI18N
        FormInput.add(jLabel143);
        jLabel143.setBounds(0, 500, 162, 23);

        jLabel151.setText(":");
        jLabel151.setName("jLabel151"); // NOI18N
        FormInput.add(jLabel151);
        jLabel151.setBounds(0, 580, 120, 23);

        jLabel164.setText(":");
        jLabel164.setName("jLabel164"); // NOI18N
        FormInput.add(jLabel164);
        jLabel164.setBounds(0, 630, 136, 23);

        jLabel168.setText(":");
        jLabel168.setName("jLabel168"); // NOI18N
        FormInput.add(jLabel168);
        jLabel168.setBounds(0, 710, 164, 23);

        jLabel172.setText(":");
        jLabel172.setName("jLabel172"); // NOI18N
        FormInput.add(jLabel172);
        jLabel172.setBounds(0, 760, 215, 23);

        jLabel177.setText(":");
        jLabel177.setName("jLabel177"); // NOI18N
        FormInput.add(jLabel177);
        jLabel177.setBounds(0, 790, 220, 23);

        jLabel186.setText(":");
        jLabel186.setName("jLabel186"); // NOI18N
        FormInput.add(jLabel186);
        jLabel186.setBounds(0, 820, 148, 23);

        jLabel229.setText(":");
        jLabel229.setName("jLabel229"); // NOI18N
        FormInput.add(jLabel229);
        jLabel229.setBounds(0, 870, 140, 23);

        jLabel230.setText(":");
        jLabel230.setName("jLabel230"); // NOI18N
        FormInput.add(jLabel230);
        jLabel230.setBounds(0, 900, 137, 23);

        jLabel231.setText(":");
        jLabel231.setName("jLabel231"); // NOI18N
        FormInput.add(jLabel231);
        jLabel231.setBounds(0, 930, 144, 23);

        jLabel232.setText(":");
        jLabel232.setName("jLabel232"); // NOI18N
        FormInput.add(jLabel232);
        jLabel232.setBounds(0, 980, 177, 23);

        jLabel233.setText(":");
        jLabel233.setName("jLabel233"); // NOI18N
        FormInput.add(jLabel233);
        jLabel233.setBounds(0, 1010, 182, 23);

        jLabel234.setText(":");
        jLabel234.setName("jLabel234"); // NOI18N
        FormInput.add(jLabel234);
        jLabel234.setBounds(0, 1060, 135, 23);

        jLabel235.setText(":");
        jLabel235.setName("jLabel235"); // NOI18N
        FormInput.add(jLabel235);
        jLabel235.setBounds(0, 1090, 93, 23);

        scrollInput.setViewportView(FormInput);

        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Input Pengkajian", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setComponentPopupMenu(jPopupMenu1);
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObatKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbObat);

        internalFrame3.add(Scroll, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tgl.Asuhan :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "21-12-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "21-12-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(195, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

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
        panelGlass9.add(BtnCari);

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(LCount);

        internalFrame3.add(panelGlass9, java.awt.BorderLayout.PAGE_END);

        TabRawat.addTab("Data Pengkajian", internalFrame3);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
        }else{
            Valid.pindah(evt,TCari,BtnPetugas);
        }
    }//GEN-LAST:event_TNoRwKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(NmPetugas.getText().trim().equals("")){
            Valid.textKosong(BtnPetugas,"Petugas");
        }else if(DiagnosisMedis.getText().trim().equals("")){
            Valid.textKosong(DiagnosisMedis,"Diagnosis Medis");
        }else if(KeluhanUtama.getText().trim().equals("")){
            Valid.textKosong(KeluhanUtama,"Keluhan Utama");
        }else{
            if(akses.getkode().equals("Admin Utama")){
                simpan();
            }else{
                if(TanggalRegistrasi.getText().equals("")){
                    TanggalRegistrasi.setText(Sequel.cariIsi("select concat(reg_periksa.tgl_registrasi,' ',reg_periksa.jam_reg) from reg_periksa where reg_periksa.no_rawat=?",TNoRw.getText()));
                }
                if(Sequel.cekTanggalRegistrasi(TanggalRegistrasi.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19))==true){
                    simpan();
                }
            }
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,RencanaLainnya,BtnBatal);
        }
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
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals("Admin Utama")){
                hapus();
            }else{
                if(KdPetugas.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())){
                    if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString(),Sequel.ambiltanggalsekarang())==true){
                        hapus();
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh petugas yang bersangkutan..!!");
                }
            }
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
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
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(NmPetugas.getText().trim().equals("")){
            Valid.textKosong(BtnPetugas,"Petugas");
        }else if(DiagnosisMedis.getText().trim().equals("")){
            Valid.textKosong(DiagnosisMedis,"Diagnosis Medis");
        }else if(KeluhanUtama.getText().trim().equals("")){
            Valid.textKosong(KeluhanUtama,"Keluhan Utama");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())){
                        if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString(),Sequel.ambiltanggalsekarang())==true){
                            if(TanggalRegistrasi.getText().equals("")){
                                TanggalRegistrasi.setText(Sequel.cariIsi("select concat(reg_periksa.tgl_registrasi,' ',reg_periksa.jam_reg) from reg_periksa where reg_periksa.no_rawat=?",TNoRw.getText()));
                            }
                            if(Sequel.cekTanggalRegistrasi(TanggalRegistrasi.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19))==true){
                                ganti();
                            }
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }else{
                JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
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
            BtnKeluarActionPerformed(null);
        }else{Valid.pindah(evt,BtnEdit,TCari);}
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

                String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)"},"Laporan 1 (HTML)");
                if(pilihan==null){
                    pilihan="";
                }
                switch (pilihan) {
                    case "Laporan 1 (HTML)":
                        htmlContent = new StringBuilder();
                        htmlContent.append("<tr class='isi2'>").
                                        append("<td valign='top' colspan='97' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA PENGKAJIAN AWAL KEPERAWATAN TINDAKAN INVASIF NON BEDAH<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='105px'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='70px'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>Tgl.Lahir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>J.K.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='90px'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Petugas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='115px'><b>Tanggal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Informasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Diagnosis Medis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='76px'><b>Angiografi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='82px'><b>Phlebectomy</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='119px'><b>DSE/TEE/Endoskopi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='144px'><b>PTCA/Cath Standby PCI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='113px'><b>Endovenous Laser</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Tujuan Tindakan Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='119px'><b>Status Fungsional</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Keluhan Utama</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='119px'><b>Status Psikologis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='187px'><b>Keterangan Status Psikologis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Riwayat Hipertensi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Riwayat Asma</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='162px'><b>Riwayat Diabetes Melitus</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='206px'><b>Riwayat Penyakit Jantung Bawaan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Riwayat Penyakit Ginjal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Riwayat Kanker</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='107px'><b>Riwayat Operasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Riwayat Tuberkulosis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Warna Sputum</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Konsistensi Sputum</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Jumlah Sputum (cc)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Pernafasan Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Muntah Darah</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>BAB</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='113px'><b>Urin/24 Jam (cc)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='131px'><b>Double Antiplatelet</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='231px'><b>Lama Penggunaan Double Antiplatelet</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='82px'><b>Beta Bloker</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='181px'><b>Lama Penggunaan Beta Bloker</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Pengobatan BAB</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Lama Penggunaan Pengobatan BAB</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Riwayat Alergi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='69px'><b>TD (mmHg)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Nadi (x/menit)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Saturasi (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>RR (x/menit)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='69px'><b>Suhu (°C)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='162px'><b>Tes Allen Radialis Kanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Tes Allen Radialis Kiri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='181px'><b>Arteri Dorsalis Pedis Kanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='175px'><b>Arteri Dorsalis Pedis Kiri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>BB (Kg)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>TB (cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='94px'><b>Keluhan Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Lokasi Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Pencetus Nyeri (P)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='107px'><b>Skala Nyeri (S)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Kualitas Nyeri (Q)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Lama Nyeri (T) Menit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Penjalaran Nyeri (R)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='131px'><b>Penjalaran Nyeri Ke</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='131px'><b>Edukasi Obat-obatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='162px'><b>Edukasi Diet Dan Nutrisi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Edukasi Diagnosa Dan Manajemen</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Edukasi Perawatan Luka</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Edukasi Rehabilitasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Edukasi Manajemen Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Edukasi Diagnostik Non Invasif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='187px'><b>Edukasi Intervensi Non Bedah</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='107px'><b>Edukasi Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Hb</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Ht</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='63px'><b>Leukosit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Na</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Ur</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Cr</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>HBsAg</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>K</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='63px'><b>Anti HCV</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>PT/INR</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>PT/APTT</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>GDS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='119px'><b>Skor Risiko Jatuh</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Risiko Jatuh</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='76px'><b>Hasil Echo</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Kesan Echo</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='206px'><b>Masalah Penurunan Curah Jantung</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='218px'><b>Masalah Penurunan Perfusi Jantung</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='94px'><b>Masalah Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='193px'><b>Masalah Risiko Tinggi Infeksi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='169px'><b>Masalah Risiko Perdarahan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Masalah Risiko Jatuh</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Rencana Manajemen Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='193px'><b>Rencana Monitoring Perdarahan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='237px'><b>Rencana Monitoring Tanda-tanda Vital</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='249px'><b>Rencana Monitoring Perubahan Kesadaran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Rencana Keperawatan Lainnya</b></td>").
                                    append("</tr>");
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,13).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,14).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,15).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,16).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,17).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,18).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,19).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,20).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,21).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,22).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,23).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,24).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,25).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,26).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,27).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,28).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,29).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,30).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,31).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,32).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,33).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,34).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,35).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,36).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,37).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,38).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,39).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,40).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,41).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,42).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,43).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,44).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,45).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,46).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,47).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,48).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,49).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,50).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,51).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,52).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,53).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,54).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,55).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,56).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,57).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,58).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,59).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,60).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,61).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,62).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,63).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,64).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,65).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,66).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,67).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,68).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,69).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,70).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,71).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,72).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,73).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,74).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,75).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,76).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,77).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,78).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,79).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,80).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,81).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,82).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,83).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,84).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,85).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,86).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,87).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,88).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,89).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,90).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,91).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,92).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,93).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,94).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,95).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,96).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='12153px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPenilaianAwalKeperawatanInvasifNonBedah.html");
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
                                        append("<td valign='top' colspan='97' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA PENGKAJIAN AWAL KEPERAWATAN TINDAKAN INVASIF NON BEDAH<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='105px'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='70px'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>Tgl.Lahir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>J.K.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='90px'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Petugas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='115px'><b>Tanggal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Informasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Diagnosis Medis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='76px'><b>Angiografi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='82px'><b>Phlebectomy</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='119px'><b>DSE/TEE/Endoskopi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='144px'><b>PTCA/Cath Standby PCI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='113px'><b>Endovenous Laser</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Tujuan Tindakan Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='119px'><b>Status Fungsional</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Keluhan Utama</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='119px'><b>Status Psikologis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='187px'><b>Keterangan Status Psikologis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Riwayat Hipertensi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Riwayat Asma</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='162px'><b>Riwayat Diabetes Melitus</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='206px'><b>Riwayat Penyakit Jantung Bawaan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Riwayat Penyakit Ginjal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Riwayat Kanker</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='107px'><b>Riwayat Operasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Riwayat Tuberkulosis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Warna Sputum</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Konsistensi Sputum</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Jumlah Sputum (cc)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Pernafasan Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Muntah Darah</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>BAB</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='113px'><b>Urin/24 Jam (cc)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='131px'><b>Double Antiplatelet</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='231px'><b>Lama Penggunaan Double Antiplatelet</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='82px'><b>Beta Bloker</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='181px'><b>Lama Penggunaan Beta Bloker</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Pengobatan BAB</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Lama Penggunaan Pengobatan BAB</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Riwayat Alergi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='69px'><b>TD (mmHg)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Nadi (x/menit)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Saturasi (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>RR (x/menit)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='69px'><b>Suhu (°C)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='162px'><b>Tes Allen Radialis Kanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Tes Allen Radialis Kiri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='181px'><b>Arteri Dorsalis Pedis Kanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='175px'><b>Arteri Dorsalis Pedis Kiri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>BB (Kg)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>TB (cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='94px'><b>Keluhan Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Lokasi Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Pencetus Nyeri (P)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='107px'><b>Skala Nyeri (S)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Kualitas Nyeri (Q)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Lama Nyeri (T) Menit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Penjalaran Nyeri (R)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='131px'><b>Penjalaran Nyeri Ke</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='131px'><b>Edukasi Obat-obatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='162px'><b>Edukasi Diet Dan Nutrisi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Edukasi Diagnosa Dan Manajemen</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Edukasi Perawatan Luka</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Edukasi Rehabilitasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Edukasi Manajemen Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Edukasi Diagnostik Non Invasif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='187px'><b>Edukasi Intervensi Non Bedah</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='107px'><b>Edukasi Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Hb</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Ht</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='63px'><b>Leukosit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Na</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Ur</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Cr</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>HBsAg</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>K</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='63px'><b>Anti HCV</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>PT/INR</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>PT/APTT</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>GDS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='119px'><b>Skor Risiko Jatuh</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Risiko Jatuh</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='76px'><b>Hasil Echo</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Kesan Echo</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='206px'><b>Masalah Penurunan Curah Jantung</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='218px'><b>Masalah Penurunan Perfusi Jantung</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='94px'><b>Masalah Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='193px'><b>Masalah Risiko Tinggi Infeksi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='169px'><b>Masalah Risiko Perdarahan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Masalah Risiko Jatuh</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Rencana Manajemen Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='193px'><b>Rencana Monitoring Perdarahan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='237px'><b>Rencana Monitoring Tanda-tanda Vital</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='249px'><b>Rencana Monitoring Perubahan Kesadaran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Rencana Keperawatan Lainnya</b></td>").
                                    append("</tr>");
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,13).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,14).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,15).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,16).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,17).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,18).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,19).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,20).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,21).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,22).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,23).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,24).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,25).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,26).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,27).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,28).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,29).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,30).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,31).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,32).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,33).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,34).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,35).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,36).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,37).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,38).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,39).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,40).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,41).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,42).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,43).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,44).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,45).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,46).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,47).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,48).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,49).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,50).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,51).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,52).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,53).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,54).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,55).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,56).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,57).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,58).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,59).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,60).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,61).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,62).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,63).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,64).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,65).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,66).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,67).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,68).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,69).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,70).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,71).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,72).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,73).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,74).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,75).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,76).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,77).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,78).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,79).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,80).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,81).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,82).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,83).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,84).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,85).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,86).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,87).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,88).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,89).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,90).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,91).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,92).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,93).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,94).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,95).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,96).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='12153px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPenilaianAwalKeperawatanInvasifNonBedah.wps");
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
                                        append("<td valign='top' colspan='97' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA PENGKAJIAN AWAL KEPERAWATAN TINDAKAN INVASIF NON BEDAH<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='105px'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='70px'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>Tgl.Lahir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>J.K.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='90px'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Petugas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='115px'><b>Tanggal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Informasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Diagnosis Medis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='76px'><b>Angiografi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='82px'><b>Phlebectomy</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='119px'><b>DSE/TEE/Endoskopi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='144px'><b>PTCA/Cath Standby PCI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='113px'><b>Endovenous Laser</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Tujuan Tindakan Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='119px'><b>Status Fungsional</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Keluhan Utama</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='119px'><b>Status Psikologis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='187px'><b>Keterangan Status Psikologis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Riwayat Hipertensi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Riwayat Asma</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='162px'><b>Riwayat Diabetes Melitus</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='206px'><b>Riwayat Penyakit Jantung Bawaan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Riwayat Penyakit Ginjal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Riwayat Kanker</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='107px'><b>Riwayat Operasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Riwayat Tuberkulosis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Warna Sputum</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Konsistensi Sputum</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Jumlah Sputum (cc)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Pernafasan Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Muntah Darah</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>BAB</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='113px'><b>Urin/24 Jam (cc)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='131px'><b>Double Antiplatelet</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='231px'><b>Lama Penggunaan Double Antiplatelet</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='82px'><b>Beta Bloker</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='181px'><b>Lama Penggunaan Beta Bloker</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Pengobatan BAB</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Lama Penggunaan Pengobatan BAB</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Riwayat Alergi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='69px'><b>TD (mmHg)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Nadi (x/menit)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Saturasi (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>RR (x/menit)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='69px'><b>Suhu (°C)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='162px'><b>Tes Allen Radialis Kanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Tes Allen Radialis Kiri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='181px'><b>Arteri Dorsalis Pedis Kanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='175px'><b>Arteri Dorsalis Pedis Kiri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>BB (Kg)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>TB (cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='94px'><b>Keluhan Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Lokasi Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Pencetus Nyeri (P)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='107px'><b>Skala Nyeri (S)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='125px'><b>Kualitas Nyeri (Q)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Lama Nyeri (T) Menit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Penjalaran Nyeri (R)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='131px'><b>Penjalaran Nyeri Ke</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='131px'><b>Edukasi Obat-obatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='162px'><b>Edukasi Diet Dan Nutrisi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Edukasi Diagnosa Dan Manajemen</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Edukasi Perawatan Luka</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Edukasi Rehabilitasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Edukasi Manajemen Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Edukasi Diagnostik Non Invasif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='187px'><b>Edukasi Intervensi Non Bedah</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='107px'><b>Edukasi Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Hb</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Ht</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='63px'><b>Leukosit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Na</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Ur</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Cr</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>HBsAg</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>K</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='63px'><b>Anti HCV</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>PT/INR</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>PT/APTT</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>GDS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='119px'><b>Skor Risiko Jatuh</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='88px'><b>Risiko Jatuh</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='76px'><b>Hasil Echo</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Kesan Echo</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='206px'><b>Masalah Penurunan Curah Jantung</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='218px'><b>Masalah Penurunan Perfusi Jantung</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='94px'><b>Masalah Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='193px'><b>Masalah Risiko Tinggi Infeksi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='169px'><b>Masalah Risiko Perdarahan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Masalah Risiko Jatuh</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='156px'><b>Rencana Manajemen Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='193px'><b>Rencana Monitoring Perdarahan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='237px'><b>Rencana Monitoring Tanda-tanda Vital</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='249px'><b>Rencana Monitoring Perubahan Kesadaran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Rencana Keperawatan Lainnya</b></td>").
                                    append("</tr>");
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,13).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,14).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,15).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,16).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,17).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,18).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,19).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,20).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,21).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,22).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,23).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,24).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,25).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,26).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,27).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,28).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,29).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,30).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,31).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,32).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,33).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,34).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,35).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,36).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,37).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,38).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,39).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,40).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,41).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,42).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,43).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,44).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,45).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,46).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,47).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,48).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,49).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,50).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,51).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,52).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,53).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,54).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,55).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,56).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,57).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,58).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,59).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,60).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,61).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,62).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,63).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,64).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,65).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,66).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,67).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,68).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,69).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,70).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,71).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,72).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,73).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,74).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,75).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,76).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,77).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,78).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,79).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,80).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,81).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,82).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,83).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,84).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,85).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,86).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,87).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,88).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,89).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,90).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,91).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,92).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,93).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,94).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,95).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,96).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='12153px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPenilaianAwalKeperawatanInvasifNonBedah.xls");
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
                            "\"No.Rawat\";\"No.RM\";\"Nama Pasien\";\"Tgl.Lahir\";\"J.K.\";\"NIP\";\"Nama Petugas\";\"Tanggal\";\"Informasi\";\"Diagnosis Medis\";\"Angiografi\";\"Phlebectomy\";\"DSE/TEE/Endoskopi\";\"PTCA/Cath Standby PCI\";\"Endovenous Laser\";\"Tujuan Tindakan Lainnya\";\"Status Fungsional\";\"Keluhan Utama\";\"Status Psikologis\";\"Keterangan Status Psikologis\";\"Riwayat Hipertensi\";\"Riwayat Asma\";\"Riwayat Diabetes Melitus\";\"Riwayat Penyakit Jantung Bawaan\";\"Riwayat Penyakit Ginjal\";\"Riwayat Kanker\";\"Riwayat Operasi\";\"Riwayat Tuberkulosis\";\"Warna Sputum\";\"Konsistensi Sputum\";\"Jumlah Sputum (cc)\";\"Pernafasan Lainnya\";\"Muntah Darah\";\"BAB\";\"Urin/24 Jam (cc)\";\"Double Antiplatelet\";\"Lama Penggunaan Double Antiplatelet\";\"Beta Bloker\";\"Lama Penggunaan Beta Bloker\";\"Pengobatan BAB\";\"Lama Penggunaan Pengobatan BAB\";\"Riwayat Alergi\";\"TD (mmHg)\";\"Nadi (x/menit)\";\"Saturasi (%)\";\"RR (x/menit)\";\"Suhu (°C)\";\"Tes Allen Radialis Kanan\";\"Tes Allen Radialis Kiri\";\"Arteri Dorsalis Pedis Kanan\";\"Arteri Dorsalis Pedis Kiri\";\"BB (Kg)\";\"TB (cm)\";\"Keluhan Nyeri\";\"Lokasi Nyeri\";\"Pencetus Nyeri (P)\";\"Skala Nyeri (S)\";\"Kualitas Nyeri (Q)\";\"Lama Nyeri (T) Menit\";\"Penjalaran Nyeri (R)\";\"Penjalaran Nyeri Ke\";\"Edukasi Obat-obatan\";\"Edukasi Diet Dan Nutrisi\";\"Edukasi Diagnosa Dan Manajemen\";\"Edukasi Perawatan Luka\";\"Edukasi Rehabilitasi\";\"Edukasi Manajemen Nyeri\";\"Edukasi Diagnostik Non Invasif\";\"Edukasi Intervensi Non Bedah\";\"Edukasi Lainnya\";\"Hb\";\"Ht\";\"Leukosit\";\"Na\";\"Ur\";\"Cr\";\"HBsAg\";\"K\";\"Anti HCV\";\"PT/INR\";\"PT/APTT\";\"GDS\";\"Skor Risiko Jatuh\";\"Risiko Jatuh\";\"Hasil Echo\";\"Kesan Echo\";\"Masalah Penurunan Curah Jantung\";\"Masalah Penurunan Perfusi Jantung\";\"Masalah Nyeri\";\"Masalah Risiko Tinggi Infeksi\";\"Masalah Risiko Perdarahan\";\"Masalah Risiko Jatuh\";\"Rencana Manajemen Nyeri\";\"Rencana Monitoring Perdarahan\";\"Rencana Monitoring Tanda-tanda Vital\";\"Rencana Monitoring Perubahan Kesadaran\";\"Rencana Keperawatan Lainnya\"\n"
                        );
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbObat.getValueAt(i,0).toString()).append("\";\"").append(tbObat.getValueAt(i,1).toString()).append("\";\"").append(tbObat.getValueAt(i,2).toString()).append("\";\"").append(tbObat.getValueAt(i,3).toString()).append("\";\"").append(tbObat.getValueAt(i,4).toString()).append("\";\"").append(tbObat.getValueAt(i,5).toString()).append("\";\"").append(tbObat.getValueAt(i,6).toString()).append("\";\"").append(tbObat.getValueAt(i,7).toString()).append("\";\"").append(tbObat.getValueAt(i,8).toString()).append("\";\"").append(tbObat.getValueAt(i,9).toString()).append("\";\"").append(tbObat.getValueAt(i,10).toString()).append("\";\"").append(tbObat.getValueAt(i,11).toString()).append("\";\"").append(tbObat.getValueAt(i,12).toString()).append("\";\"").append(tbObat.getValueAt(i,13).toString()).append("\";\"").append(tbObat.getValueAt(i,14).toString()).append("\";\"").append(tbObat.getValueAt(i,15).toString()).append("\";\"").append(tbObat.getValueAt(i,16).toString()).append("\";\"").append(tbObat.getValueAt(i,17).toString()).append("\";\"").append(tbObat.getValueAt(i,18).toString()).append("\";\"").append(tbObat.getValueAt(i,19).toString()).append("\";\"").append(tbObat.getValueAt(i,20).toString()).append("\";\"").append(tbObat.getValueAt(i,21).toString()).append("\";\"").append(tbObat.getValueAt(i,22).toString()).append("\";\"").append(tbObat.getValueAt(i,23).toString()).append("\";\"").append(tbObat.getValueAt(i,24).toString()).append("\";\"").append(tbObat.getValueAt(i,25).toString()).append("\";\"").append(tbObat.getValueAt(i,26).toString()).append("\";\"").append(tbObat.getValueAt(i,27).toString()).append("\";\"").append(tbObat.getValueAt(i,28).toString()).append("\";\"").append(tbObat.getValueAt(i,29).toString()).append("\";\"").append(tbObat.getValueAt(i,30).toString()).append("\";\"").append(tbObat.getValueAt(i,31).toString()).append("\";\"").append(tbObat.getValueAt(i,32).toString()).append("\";\"").append(tbObat.getValueAt(i,33).toString()).append("\";\"").append(tbObat.getValueAt(i,34).toString()).append("\";\"").append(tbObat.getValueAt(i,35).toString()).append("\";\"").append(tbObat.getValueAt(i,36).toString()).append("\";\"").append(tbObat.getValueAt(i,37).toString()).append("\";\"").append(tbObat.getValueAt(i,38).toString()).append("\";\"").append(tbObat.getValueAt(i,39).toString()).append("\";\"").append(tbObat.getValueAt(i,40).toString()).append("\";\"").append(tbObat.getValueAt(i,41).toString()).append("\";\"").append(tbObat.getValueAt(i,42).toString()).append("\";\"").append(tbObat.getValueAt(i,43).toString()).append("\";\"").append(tbObat.getValueAt(i,44).toString()).append("\";\"").append(tbObat.getValueAt(i,45).toString()).append("\";\"").append(tbObat.getValueAt(i,46).toString()).append("\";\"").append(tbObat.getValueAt(i,47).toString()).append("\";\"").append(tbObat.getValueAt(i,48).toString()).append("\";\"").append(tbObat.getValueAt(i,49).toString()).append("\";\"").append(tbObat.getValueAt(i,50).toString()).append("\";\"").append(tbObat.getValueAt(i,51).toString()).append("\";\"").append(tbObat.getValueAt(i,52).toString()).append("\";\"").append(tbObat.getValueAt(i,53).toString()).append("\";\"").append(tbObat.getValueAt(i,54).toString()).append("\";\"").append(tbObat.getValueAt(i,55).toString()).append("\";\"").append(tbObat.getValueAt(i,56).toString()).append("\";\"").append(tbObat.getValueAt(i,57).toString()).append("\";\"").append(tbObat.getValueAt(i,58).toString()).append("\";\"").append(tbObat.getValueAt(i,59).toString()).append("\";\"").append(tbObat.getValueAt(i,60).toString()).append("\";\"").append(tbObat.getValueAt(i,61).toString()).append("\";\"").append(tbObat.getValueAt(i,62).toString()).append("\";\"").append(tbObat.getValueAt(i,63).toString()).append("\";\"").append(tbObat.getValueAt(i,64).toString()).append("\";\"").append(tbObat.getValueAt(i,65).toString()).append("\";\"").append(tbObat.getValueAt(i,66).toString()).append("\";\"").append(tbObat.getValueAt(i,67).toString()).append("\";\"").append(tbObat.getValueAt(i,68).toString()).append("\";\"").append(tbObat.getValueAt(i,69).toString()).append("\";\"").append(tbObat.getValueAt(i,70).toString()).append("\";\"").append(tbObat.getValueAt(i,71).toString()).append("\";\"").append(tbObat.getValueAt(i,72).toString()).append("\";\"").append(tbObat.getValueAt(i,73).toString()).append("\";\"").append(tbObat.getValueAt(i,74).toString()).append("\";\"").append(tbObat.getValueAt(i,75).toString()).append("\";\"").append(tbObat.getValueAt(i,76).toString()).append("\";\"").append(tbObat.getValueAt(i,77).toString()).append("\";\"").append(tbObat.getValueAt(i,78).toString()).append("\";\"").append(tbObat.getValueAt(i,79).toString()).append("\";\"").append(tbObat.getValueAt(i,80).toString()).append("\";\"").append(tbObat.getValueAt(i,81).toString()).append("\";\"").append(tbObat.getValueAt(i,82).toString()).append("\";\"").append(tbObat.getValueAt(i,83).toString()).append("\";\"").append(tbObat.getValueAt(i,84).toString()).append("\";\"").append(tbObat.getValueAt(i,85).toString()).append("\";\"").append(tbObat.getValueAt(i,86).toString()).append("\";\"").append(tbObat.getValueAt(i,87).toString()).append("\";\"").append(tbObat.getValueAt(i,88).toString()).append("\";\"").append(tbObat.getValueAt(i,89).toString()).append("\";\"").append(tbObat.getValueAt(i,90).toString()).append("\";\"").append(tbObat.getValueAt(i,91).toString()).append("\";\"").append(tbObat.getValueAt(i,92).toString()).append("\";\"").append(tbObat.getValueAt(i,93).toString()).append("\";\"").append(tbObat.getValueAt(i,94).toString()).append("\";\"").append(tbObat.getValueAt(i,95).toString()).append("\";\"").append(tbObat.getValueAt(i,96).toString()).append("\"\n");
                        }

                        f = new File("DataPenilaianAwalKeperawatanInvasifNonBedah.csv");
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
            Valid.pindah(evt, BtnEdit, BtnKeluar);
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
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnCari, TPasien);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
            if((evt.getClickCount()==2)&&(tbObat.getSelectedColumn()==0)){
                TabRawat.setSelectedIndex(0);
            }
        }
    }//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }else if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                try {
                    getData();
                    TabRawat.setSelectedIndex(0);
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbObatKeyPressed

    private void BtnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasActionPerformed
        if (petugas == null || !petugas.isDisplayable()) {
            petugas=new DlgCariPetugas(null,false);
            petugas.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            petugas.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(petugas.getTable().getSelectedRow()!= -1){
                        KdPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                        NmPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
                    }
                    BtnPetugas.requestFocus();
                    petugas=null;
                }
            });

            petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            petugas.setLocationRelativeTo(internalFrame1);
        }
        if (petugas == null) return;
        if (!petugas.isVisible()) {
            petugas.isCek();
            petugas.emptTeks();
        }

        if (petugas.isVisible()) {
            petugas.toFront();
            return;
        }
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnPetugasActionPerformed

    private void BtnPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasKeyPressed
        Valid.pindah(evt,TNoRw,TglAsuhan);
    }//GEN-LAST:event_BtnPetugasKeyPressed

    private void TglAsuhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglAsuhanKeyPressed
        Valid.pindah2(evt,BtnPetugas,Informasi);
    }//GEN-LAST:event_TglAsuhanKeyPressed

    private void InformasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InformasiKeyPressed
        Valid.pindah(evt,TglAsuhan,DiagnosisMedis);
    }//GEN-LAST:event_InformasiKeyPressed

    private void MnPenilaianKeperawatanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPenilaianKeperawatanActionPerformed
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()));
            Valid.MyReportqry("rptCetakPenilaianAwalKeperawatanInvasifNonBedah.jasper","report","::[ Formulir Pengkajian Awal Keperawatan Tindakan Invasif Non Bedah ]::",
                "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,penilaian_awal_keperawatan_invasif_non_bedah.tanggal,penilaian_awal_keperawatan_invasif_non_bedah.informasi,penilaian_awal_keperawatan_invasif_non_bedah.nip,penilaian_awal_keperawatan_invasif_non_bedah.diagnosis_medis,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.tujuan_angiografi,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_phlebectomy,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_dse_tee_endoskopi,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_ptca_cath_standby_pci,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_endovenous_laser,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.tujuan_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.status_fungsional,penilaian_awal_keperawatan_invasif_non_bedah.keluhan_utama,penilaian_awal_keperawatan_invasif_non_bedah.status_psikologis,penilaian_awal_keperawatan_invasif_non_bedah.keterangan_status_psikologis,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.riwayat_hipertensi,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_asma,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_diabetes_melitus,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_penyakit_jantung_bawaan,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_penyakit_ginjal,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.riwayat_kanker,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_operasi,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_tuberkulosis,penilaian_awal_keperawatan_invasif_non_bedah.warna_sputum,penilaian_awal_keperawatan_invasif_non_bedah.konsistensi_sputum,penilaian_awal_keperawatan_invasif_non_bedah.jumlah_sputum,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.pernafasan_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.muntah_darah,penilaian_awal_keperawatan_invasif_non_bedah.bab,penilaian_awal_keperawatan_invasif_non_bedah.urin_24_jam,penilaian_awal_keperawatan_invasif_non_bedah.double_antiplatelet,penilaian_awal_keperawatan_invasif_non_bedah.lama_double_antiplatelet,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.beta_bloker,penilaian_awal_keperawatan_invasif_non_bedah.lama_beta_bloker,penilaian_awal_keperawatan_invasif_non_bedah.pengobatan_bab,penilaian_awal_keperawatan_invasif_non_bedah.lama_pengobatan_bab,penilaian_awal_keperawatan_invasif_non_bedah.alergi,penilaian_awal_keperawatan_invasif_non_bedah.td,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.nadi,penilaian_awal_keperawatan_invasif_non_bedah.saturasi,penilaian_awal_keperawatan_invasif_non_bedah.rr,penilaian_awal_keperawatan_invasif_non_bedah.suhu,penilaian_awal_keperawatan_invasif_non_bedah.allen_radialis_kanan,penilaian_awal_keperawatan_invasif_non_bedah.allen_radialis_kiri,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.dorsalis_pedis_kanan,penilaian_awal_keperawatan_invasif_non_bedah.dorsalis_pedis_kiri,penilaian_awal_keperawatan_invasif_non_bedah.bb,penilaian_awal_keperawatan_invasif_non_bedah.tb,penilaian_awal_keperawatan_invasif_non_bedah.nyeri,penilaian_awal_keperawatan_invasif_non_bedah.lokasi_nyeri,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.pencetus_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.skala_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.kualitas_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.lama_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.penjalaran_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.penjalaran_nyeri_ke,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.edukasi_obat,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diet_nutrisi,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diagnosa_manajemen,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_perawatan_luka,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_rehabilitasi,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.edukasi_manajemen_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diagnostik_non_invasif,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_intervensi_non_bedah,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.lab_hb,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.lab_ht,penilaian_awal_keperawatan_invasif_non_bedah.lab_leukosit,penilaian_awal_keperawatan_invasif_non_bedah.lab_natrium,penilaian_awal_keperawatan_invasif_non_bedah.lab_ureum,penilaian_awal_keperawatan_invasif_non_bedah.lab_kreatinin,penilaian_awal_keperawatan_invasif_non_bedah.lab_hbsag,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.lab_kalium,penilaian_awal_keperawatan_invasif_non_bedah.lab_anti_hcv,penilaian_awal_keperawatan_invasif_non_bedah.lab_pt_inr,penilaian_awal_keperawatan_invasif_non_bedah.lab_pt_aptt,penilaian_awal_keperawatan_invasif_non_bedah.lab_gds,penilaian_awal_keperawatan_invasif_non_bedah.skor_risiko_jatuh,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.risiko_jatuh,penilaian_awal_keperawatan_invasif_non_bedah.hasil_echo,penilaian_awal_keperawatan_invasif_non_bedah.kesan_echo,penilaian_awal_keperawatan_invasif_non_bedah.masalah_penurunan_curah_jantung,penilaian_awal_keperawatan_invasif_non_bedah.masalah_penurunan_perfusi_jantung,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.masalah_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_tinggi_infeksi,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_perdarahan,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_jatuh,penilaian_awal_keperawatan_invasif_non_bedah.rencana_manajemen_nyeri,"+
                "penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_perdarahan,penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_ttv,penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_kesadaran,penilaian_awal_keperawatan_invasif_non_bedah.rencana_lainnya,petugas.nama from reg_periksa "+
                "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join penilaian_awal_keperawatan_invasif_non_bedah on reg_periksa.no_rawat=penilaian_awal_keperawatan_invasif_non_bedah.no_rawat inner join petugas on penilaian_awal_keperawatan_invasif_non_bedah.nip=petugas.nip "+
                "where penilaian_awal_keperawatan_invasif_non_bedah.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param
            );
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
        }
    }//GEN-LAST:event_MnPenilaianKeperawatanActionPerformed

    private void MnPenilaianKeperawatanESignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPenilaianKeperawatanESignActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())){
                WindowPhrase.setAlwaysOnTop(true);
                WindowPhrase.setLocationRelativeTo(internalFrame1);
                WindowPhrase.setVisible(true);
            }else{
                JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh petugas yang bersangkutan..!!");
            }
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
        }
    }//GEN-LAST:event_MnPenilaianKeperawatanESignActionPerformed

    private void MnPenilaianKeperawatanSertisignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPenilaianKeperawatanSertisignActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())){
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                param.put("finger","#1A");
                if(Valid.MyReportqryPDF2("rptCetakPenilaianAwalKeperawatanInvasifNonBedahTTE.jasper","report","::[ Formulir Pengkajian Awal Keperawatan Tindakan Invasif Non Bedah ]::",
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,penilaian_awal_keperawatan_invasif_non_bedah.tanggal,penilaian_awal_keperawatan_invasif_non_bedah.informasi,penilaian_awal_keperawatan_invasif_non_bedah.nip,penilaian_awal_keperawatan_invasif_non_bedah.diagnosis_medis,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.tujuan_angiografi,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_phlebectomy,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_dse_tee_endoskopi,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_ptca_cath_standby_pci,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_endovenous_laser,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.tujuan_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.status_fungsional,penilaian_awal_keperawatan_invasif_non_bedah.keluhan_utama,penilaian_awal_keperawatan_invasif_non_bedah.status_psikologis,penilaian_awal_keperawatan_invasif_non_bedah.keterangan_status_psikologis,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.riwayat_hipertensi,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_asma,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_diabetes_melitus,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_penyakit_jantung_bawaan,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_penyakit_ginjal,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.riwayat_kanker,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_operasi,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_tuberkulosis,penilaian_awal_keperawatan_invasif_non_bedah.warna_sputum,penilaian_awal_keperawatan_invasif_non_bedah.konsistensi_sputum,penilaian_awal_keperawatan_invasif_non_bedah.jumlah_sputum,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.pernafasan_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.muntah_darah,penilaian_awal_keperawatan_invasif_non_bedah.bab,penilaian_awal_keperawatan_invasif_non_bedah.urin_24_jam,penilaian_awal_keperawatan_invasif_non_bedah.double_antiplatelet,penilaian_awal_keperawatan_invasif_non_bedah.lama_double_antiplatelet,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.beta_bloker,penilaian_awal_keperawatan_invasif_non_bedah.lama_beta_bloker,penilaian_awal_keperawatan_invasif_non_bedah.pengobatan_bab,penilaian_awal_keperawatan_invasif_non_bedah.lama_pengobatan_bab,penilaian_awal_keperawatan_invasif_non_bedah.alergi,penilaian_awal_keperawatan_invasif_non_bedah.td,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.nadi,penilaian_awal_keperawatan_invasif_non_bedah.saturasi,penilaian_awal_keperawatan_invasif_non_bedah.rr,penilaian_awal_keperawatan_invasif_non_bedah.suhu,penilaian_awal_keperawatan_invasif_non_bedah.allen_radialis_kanan,penilaian_awal_keperawatan_invasif_non_bedah.allen_radialis_kiri,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.dorsalis_pedis_kanan,penilaian_awal_keperawatan_invasif_non_bedah.dorsalis_pedis_kiri,penilaian_awal_keperawatan_invasif_non_bedah.bb,penilaian_awal_keperawatan_invasif_non_bedah.tb,penilaian_awal_keperawatan_invasif_non_bedah.nyeri,penilaian_awal_keperawatan_invasif_non_bedah.lokasi_nyeri,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.pencetus_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.skala_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.kualitas_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.lama_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.penjalaran_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.penjalaran_nyeri_ke,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.edukasi_obat,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diet_nutrisi,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diagnosa_manajemen,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_perawatan_luka,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_rehabilitasi,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.edukasi_manajemen_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diagnostik_non_invasif,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_intervensi_non_bedah,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.lab_hb,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.lab_ht,penilaian_awal_keperawatan_invasif_non_bedah.lab_leukosit,penilaian_awal_keperawatan_invasif_non_bedah.lab_natrium,penilaian_awal_keperawatan_invasif_non_bedah.lab_ureum,penilaian_awal_keperawatan_invasif_non_bedah.lab_kreatinin,penilaian_awal_keperawatan_invasif_non_bedah.lab_hbsag,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.lab_kalium,penilaian_awal_keperawatan_invasif_non_bedah.lab_anti_hcv,penilaian_awal_keperawatan_invasif_non_bedah.lab_pt_inr,penilaian_awal_keperawatan_invasif_non_bedah.lab_pt_aptt,penilaian_awal_keperawatan_invasif_non_bedah.lab_gds,penilaian_awal_keperawatan_invasif_non_bedah.skor_risiko_jatuh,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.risiko_jatuh,penilaian_awal_keperawatan_invasif_non_bedah.hasil_echo,penilaian_awal_keperawatan_invasif_non_bedah.kesan_echo,penilaian_awal_keperawatan_invasif_non_bedah.masalah_penurunan_curah_jantung,penilaian_awal_keperawatan_invasif_non_bedah.masalah_penurunan_perfusi_jantung,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.masalah_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_tinggi_infeksi,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_perdarahan,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_jatuh,penilaian_awal_keperawatan_invasif_non_bedah.rencana_manajemen_nyeri,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_perdarahan,penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_ttv,penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_kesadaran,penilaian_awal_keperawatan_invasif_non_bedah.rencana_lainnya,petugas.nama from reg_periksa "+
                        "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join penilaian_awal_keperawatan_invasif_non_bedah on reg_periksa.no_rawat=penilaian_awal_keperawatan_invasif_non_bedah.no_rawat inner join petugas on penilaian_awal_keperawatan_invasif_non_bedah.nip=petugas.nip "+
                        "where penilaian_awal_keperawatan_invasif_non_bedah.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param
                    )){
                    File f = new File("./report/rptCetakPenilaianAwalKeperawatanInvasifNonBedahTTE.pdf");
                    try {
                        HttpPost post = new HttpPost(koneksiDB.URLAPISERTISIGN());
                        post.addHeader("apikey",koneksiDB.APIKEYSERTISIGN());
                        post.addHeader("Accept","application/json");
                        MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create()
                            .addBinaryBody("document", f, ContentType.APPLICATION_PDF, f.getName())
                            .addTextBody("signer",Sequel.cariIsi("select petugas.email from petugas where petugas.nip=?", akses.getkode()))
                            .addTextBody("keyword","#1A")
                            .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()))
                            .addTextBody("w", "40")
                            .addTextBody("h", "40");
                        HttpEntity entity = entityBuilder.build();
                        post.setEntity(entity);
                        System.out.println("URL Kirim File : "+koneksiDB.URLAPISERTISIGN());
                        try (CloseableHttpClient httpClient = HttpClients.createDefault(); CloseableHttpResponse response = httpClient.execute(post)) {
                            if (response.getCode() == 200) {
                                json=EntityUtils.toString(response.getEntity());
                                System.out.println("Respon Kirim File : " + json);
                                root = mapper.readTree(json);
                                System.out.println("Id File : " +root.path("data").path("transaction_id").asText());
                                System.out.println("URL Callback File : "+koneksiDB.URLDOKUMENSERTISIGN()+"/"+root.path("data").path("transaction_id").asText()+".pdf");
                                URLSertisign.setText(koneksiDB.URLDOKUMENSERTISIGN()+"/"+root.path("data").path("transaction_id").asText()+".pdf");
                                WindowURLSertisign.setAlwaysOnTop(true);
                                WindowURLSertisign.setLocationRelativeTo(internalFrame1);
                                WindowURLSertisign.setVisible(true);
                            } else {
                                json=EntityUtils.toString(response.getEntity());
                                System.out.println("Notifikasi : " + json);
                                JOptionPane.showMessageDialog(null,"Pengiriman ke Sertisign gagal, kode : "+response.getCode()+"\n"+json);
                            }
                        } catch (Exception a) {
                            System.out.println("Notifikasi : " + a);
                            JOptionPane.showMessageDialog(null,"Pengiriman ke Sertisign gagal : "+a);
                        }
                    } catch (Exception e) {
                        System.out.println("Notifikasi : " + e);
                        JOptionPane.showMessageDialog(null,"Pengiriman ke Sertisign gagal : "+e);
                    }
                    json="";
                    root=null;
                }
            }else{
                JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh petugas yang bersangkutan..!!");
            }
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
        }
    }//GEN-LAST:event_MnPenilaianKeperawatanSertisignActionPerformed

    private void BtnCloseUrlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCloseUrlActionPerformed
        URLSertisign.setText("");
        WindowURLSertisign.dispose();
    }//GEN-LAST:event_BtnCloseUrlActionPerformed

    private void BtnBukaURLActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBukaURLActionPerformed
        try {
            Desktop.getDesktop().browse(new URI(URLSertisign.getText()));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnBukaURLActionPerformed

    private void BtnDownloadFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("RMPenilaianAwalKeperawatanInvasifNonBedah"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "RMPenilaianAwalKeperawatanInvasifNonBedah"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadFileActionPerformed

    private void BtnDownloadBukaFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadBukaFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("RMPenilaianAwalKeperawatanInvasifNonBedah"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "RMPenilaianAwalKeperawatanInvasifNonBedah"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
            Desktop.getDesktop().browse(new File("RMPenilaianAwalKeperawatanInvasifNonBedah"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadBukaFileActionPerformed

    private void BtnClosePhraseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnClosePhraseActionPerformed
        Phrase.setText("");
        WindowPhrase.dispose();
    }//GEN-LAST:event_BtnClosePhraseActionPerformed

    private void BtnSimpanTandaTanganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanTandaTanganActionPerformed
        if(Phrase.getText().equals("")){
            Valid.textKosong(Phrase,"Phrase");
        }else{
            if(tbObat.getSelectedRow()>-1){
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                param.put("finger","#");
                if(Valid.MyReportqryPDF2("rptCetakPenilaianAwalKeperawatanInvasifNonBedahTTE.jasper","report","::[ Formulir Pengkajian Awal Keperawatan Tindakan Invasif Non Bedah ]::",
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,penilaian_awal_keperawatan_invasif_non_bedah.tanggal,penilaian_awal_keperawatan_invasif_non_bedah.informasi,penilaian_awal_keperawatan_invasif_non_bedah.nip,penilaian_awal_keperawatan_invasif_non_bedah.diagnosis_medis,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.tujuan_angiografi,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_phlebectomy,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_dse_tee_endoskopi,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_ptca_cath_standby_pci,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_endovenous_laser,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.tujuan_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.status_fungsional,penilaian_awal_keperawatan_invasif_non_bedah.keluhan_utama,penilaian_awal_keperawatan_invasif_non_bedah.status_psikologis,penilaian_awal_keperawatan_invasif_non_bedah.keterangan_status_psikologis,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.riwayat_hipertensi,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_asma,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_diabetes_melitus,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_penyakit_jantung_bawaan,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_penyakit_ginjal,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.riwayat_kanker,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_operasi,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_tuberkulosis,penilaian_awal_keperawatan_invasif_non_bedah.warna_sputum,penilaian_awal_keperawatan_invasif_non_bedah.konsistensi_sputum,penilaian_awal_keperawatan_invasif_non_bedah.jumlah_sputum,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.pernafasan_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.muntah_darah,penilaian_awal_keperawatan_invasif_non_bedah.bab,penilaian_awal_keperawatan_invasif_non_bedah.urin_24_jam,penilaian_awal_keperawatan_invasif_non_bedah.double_antiplatelet,penilaian_awal_keperawatan_invasif_non_bedah.lama_double_antiplatelet,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.beta_bloker,penilaian_awal_keperawatan_invasif_non_bedah.lama_beta_bloker,penilaian_awal_keperawatan_invasif_non_bedah.pengobatan_bab,penilaian_awal_keperawatan_invasif_non_bedah.lama_pengobatan_bab,penilaian_awal_keperawatan_invasif_non_bedah.alergi,penilaian_awal_keperawatan_invasif_non_bedah.td,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.nadi,penilaian_awal_keperawatan_invasif_non_bedah.saturasi,penilaian_awal_keperawatan_invasif_non_bedah.rr,penilaian_awal_keperawatan_invasif_non_bedah.suhu,penilaian_awal_keperawatan_invasif_non_bedah.allen_radialis_kanan,penilaian_awal_keperawatan_invasif_non_bedah.allen_radialis_kiri,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.dorsalis_pedis_kanan,penilaian_awal_keperawatan_invasif_non_bedah.dorsalis_pedis_kiri,penilaian_awal_keperawatan_invasif_non_bedah.bb,penilaian_awal_keperawatan_invasif_non_bedah.tb,penilaian_awal_keperawatan_invasif_non_bedah.nyeri,penilaian_awal_keperawatan_invasif_non_bedah.lokasi_nyeri,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.pencetus_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.skala_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.kualitas_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.lama_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.penjalaran_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.penjalaran_nyeri_ke,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.edukasi_obat,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diet_nutrisi,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diagnosa_manajemen,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_perawatan_luka,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_rehabilitasi,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.edukasi_manajemen_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diagnostik_non_invasif,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_intervensi_non_bedah,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.lab_hb,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.lab_ht,penilaian_awal_keperawatan_invasif_non_bedah.lab_leukosit,penilaian_awal_keperawatan_invasif_non_bedah.lab_natrium,penilaian_awal_keperawatan_invasif_non_bedah.lab_ureum,penilaian_awal_keperawatan_invasif_non_bedah.lab_kreatinin,penilaian_awal_keperawatan_invasif_non_bedah.lab_hbsag,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.lab_kalium,penilaian_awal_keperawatan_invasif_non_bedah.lab_anti_hcv,penilaian_awal_keperawatan_invasif_non_bedah.lab_pt_inr,penilaian_awal_keperawatan_invasif_non_bedah.lab_pt_aptt,penilaian_awal_keperawatan_invasif_non_bedah.lab_gds,penilaian_awal_keperawatan_invasif_non_bedah.skor_risiko_jatuh,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.risiko_jatuh,penilaian_awal_keperawatan_invasif_non_bedah.hasil_echo,penilaian_awal_keperawatan_invasif_non_bedah.kesan_echo,penilaian_awal_keperawatan_invasif_non_bedah.masalah_penurunan_curah_jantung,penilaian_awal_keperawatan_invasif_non_bedah.masalah_penurunan_perfusi_jantung,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.masalah_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_tinggi_infeksi,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_perdarahan,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_jatuh,penilaian_awal_keperawatan_invasif_non_bedah.rencana_manajemen_nyeri,"+
                        "penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_perdarahan,penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_ttv,penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_kesadaran,penilaian_awal_keperawatan_invasif_non_bedah.rencana_lainnya,petugas.nama from reg_periksa "+
                        "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join penilaian_awal_keperawatan_invasif_non_bedah on reg_periksa.no_rawat=penilaian_awal_keperawatan_invasif_non_bedah.no_rawat inner join petugas on penilaian_awal_keperawatan_invasif_non_bedah.nip=petugas.nip "+
                        "where penilaian_awal_keperawatan_invasif_non_bedah.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param
                    )){
                    File f = new File("./report/rptCetakPenilaianAwalKeperawatanInvasifNonBedahTTE.pdf");
                    try {
                        HttpPost post = new HttpPost(koneksiDB.URLAKSESFILEESIGN());
                        post.setHeader("Content-Type", "application/json");
                        post.addHeader("username", koneksiDB.USERNAMEAPIESIGN());
                        post.addHeader("password", koneksiDB.PASSAPIESIGN());
                        post.addHeader("url", koneksiDB.URLAPIESIGN());

                        byte[] fileContent = Files.readAllBytes(f.toPath());

                        json="{" +
                                 "\"file\":\""+Base64.getEncoder().encodeToString(fileContent)+"\"," +
                                 "\"nik\":\""+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\"," +
                                 "\"passphrase\":"+mapper.writeValueAsString(Phrase.getText())+"," +
                                 "\"tampilan\":\"visible\"," +
                                 "\"image\":\"false\"," +
                                 "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+" ID "+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()+" Tanggal "+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()))+"," +
                                 "\"width\":\"55\"," +
                                 "\"height\":\"55\"," +
                                 "\"tag_koordinat\":\"#\"" +
                              "}";

                        System.out.println("URL Akses file :"+koneksiDB.URLAKSESFILEESIGN());
                        post.setEntity(new StringEntity(json));
                        try (CloseableHttpClient httpClient = HttpClients.createDefault(); CloseableHttpResponse response = httpClient.execute(post)) {
                            System.out.println("Response Status : " + response.getCode());
                            json=EntityUtils.toString(response.getEntity());
                            root = mapper.readTree(json);
                            if (response.getCode() == 200) {
                                try (FileOutputStream fos = new FileOutputStream(new File("RMPenilaianAwalKeperawatanInvasifNonBedah"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf"))) {
                                    byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                    fos.write(fileBytes);
                                    WindowPhrase.dispose();
                                    JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                    Desktop.getDesktop().browse(new File("RMPenilaianAwalKeperawatanInvasifNonBedah"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
                                } catch (Exception e) {
                                    WindowPhrase.dispose();
                                    JOptionPane.showMessageDialog(null,"Gagal mengkonversi base64 ke file...");
                                    System.out.println("Notif : " +e);
                                }
                            } else {
                                WindowPhrase.dispose();
                                JOptionPane.showMessageDialog(null,"Code : "+root.path("metadata").path("code").asText()+" Pesan : "+root.path("metadata").path("message").asText());
                            }
                        } catch (IOException a) {
                            System.out.println("Notifikasi : " + a);
                            WindowPhrase.dispose();
                            JOptionPane.showMessageDialog(null,""+a);
                        }
                    } catch (Exception e) {
                        System.out.println("Notifikasi : " + e);
                        WindowPhrase.dispose();
                        JOptionPane.showMessageDialog(null,""+e);
                    }
                }
            }else{
                JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
            }
            Phrase.setText("");
            json="";
            root=null;
        }
    }//GEN-LAST:event_BtnSimpanTandaTanganActionPerformed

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

    private void DiagnosisMedisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosisMedisKeyPressed
        Valid.pindah(evt,Informasi,StatusFungsional);
    }//GEN-LAST:event_DiagnosisMedisKeyPressed

    private void TujuanAngiografiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TujuanAngiografiKeyPressed
        Valid.pindah(evt,TujuanPhlebectomy,TujuanEndovenousLaser);
    }//GEN-LAST:event_TujuanAngiografiKeyPressed

    private void TujuanPhlebectomyKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TujuanPhlebectomyKeyPressed
        Valid.pindah(evt,TujuanDSETEEEndoskopi,TujuanAngiografi);
    }//GEN-LAST:event_TujuanPhlebectomyKeyPressed

    private void TujuanDSETEEEndoskopiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TujuanDSETEEEndoskopiKeyPressed
        Valid.pindah(evt,StatusFungsional,TujuanPhlebectomy);
    }//GEN-LAST:event_TujuanDSETEEEndoskopiKeyPressed

    private void TujuanPTCACathStandbyKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TujuanPTCACathStandbyKeyPressed
        Valid.pindah(evt,TujuanEndovenousLaser,TujuanLainnya);
    }//GEN-LAST:event_TujuanPTCACathStandbyKeyPressed

    private void TujuanEndovenousLaserKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TujuanEndovenousLaserKeyPressed
        Valid.pindah(evt,TujuanAngiografi,TujuanPTCACathStandby);
    }//GEN-LAST:event_TujuanEndovenousLaserKeyPressed

    private void TujuanLainnyaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TujuanLainnyaKeyPressed
        Valid.pindah(evt,TujuanPTCACathStandby,KeluhanUtama);
    }//GEN-LAST:event_TujuanLainnyaKeyPressed

    private void StatusFungsionalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_StatusFungsionalKeyPressed
        Valid.pindah(evt,DiagnosisMedis,TujuanDSETEEEndoskopi);
    }//GEN-LAST:event_StatusFungsionalKeyPressed

    private void KeluhanUtamaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluhanUtamaKeyPressed
        Valid.pindah2(evt,TujuanLainnya,StatusPsikologis);
    }//GEN-LAST:event_KeluhanUtamaKeyPressed

    private void StatusPsikologisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_StatusPsikologisKeyPressed
        Valid.pindah(evt,KeluhanUtama,KetStatusPsikologis);
    }//GEN-LAST:event_StatusPsikologisKeyPressed

    private void KetStatusPsikologisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetStatusPsikologisKeyPressed
        Valid.pindah(evt,StatusPsikologis,Alergi);
    }//GEN-LAST:event_KetStatusPsikologisKeyPressed

    private void RiwayatHipertensiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RiwayatHipertensiKeyPressed
        Valid.pindah(evt,RiwayatTuberkulosis,RiwayatKanker);
    }//GEN-LAST:event_RiwayatHipertensiKeyPressed

    private void RiwayatAsmaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RiwayatAsmaKeyPressed
        Valid.pindah(evt,RiwayatOperasi,WarnaSputum);
    }//GEN-LAST:event_RiwayatAsmaKeyPressed

    private void RiwayatDiabetesMelitusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RiwayatDiabetesMelitusKeyPressed
        Valid.pindah(evt,Alergi,RiwayatTuberkulosis);
    }//GEN-LAST:event_RiwayatDiabetesMelitusKeyPressed

    private void RiwayatJantungBawaanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RiwayatJantungBawaanKeyPressed
        Valid.pindah(evt,RiwayatKanker,RiwayatPenyakitGinjal);
    }//GEN-LAST:event_RiwayatJantungBawaanKeyPressed

    private void RiwayatPenyakitGinjalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RiwayatPenyakitGinjalKeyPressed
        Valid.pindah(evt,RiwayatJantungBawaan,RiwayatOperasi);
    }//GEN-LAST:event_RiwayatPenyakitGinjalKeyPressed

    private void RiwayatKankerKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RiwayatKankerKeyPressed
        Valid.pindah(evt,RiwayatHipertensi,RiwayatJantungBawaan);
    }//GEN-LAST:event_RiwayatKankerKeyPressed

    private void RiwayatOperasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RiwayatOperasiKeyPressed
        Valid.pindah(evt,RiwayatPenyakitGinjal,RiwayatAsma);
    }//GEN-LAST:event_RiwayatOperasiKeyPressed

    private void RiwayatTuberkulosisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RiwayatTuberkulosisKeyPressed
        Valid.pindah(evt,RiwayatDiabetesMelitus,RiwayatHipertensi);
    }//GEN-LAST:event_RiwayatTuberkulosisKeyPressed

    private void WarnaSputumKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_WarnaSputumKeyPressed
        Valid.pindah(evt,RiwayatAsma,JumlahSputum);
    }//GEN-LAST:event_WarnaSputumKeyPressed

    private void KonsistensiSputumKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KonsistensiSputumKeyPressed
        Valid.pindah(evt,JumlahSputum,PernafasanLainnya);
    }//GEN-LAST:event_KonsistensiSputumKeyPressed

    private void JumlahSputumKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JumlahSputumKeyPressed
        Valid.pindah(evt,WarnaSputum,KonsistensiSputum);
    }//GEN-LAST:event_JumlahSputumKeyPressed

    private void PernafasanLainnyaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PernafasanLainnyaKeyPressed
        Valid.pindah(evt,KonsistensiSputum,MuntahDarah);
    }//GEN-LAST:event_PernafasanLainnyaKeyPressed

    private void MuntahDarahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MuntahDarahKeyPressed
        Valid.pindah(evt,PernafasanLainnya,BAB);
    }//GEN-LAST:event_MuntahDarahKeyPressed

    private void BABKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BABKeyPressed
        Valid.pindah(evt,MuntahDarah,Urin24Jam);
    }//GEN-LAST:event_BABKeyPressed

    private void Urin24JamKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Urin24JamKeyPressed
        Valid.pindah(evt,BAB,BB);
    }//GEN-LAST:event_Urin24JamKeyPressed

    private void DoubleAntiplateletKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DoubleAntiplateletKeyPressed
        Valid.pindah(evt,LamaPengobatanBAB,LamaDoubleAntiplatelet);
    }//GEN-LAST:event_DoubleAntiplateletKeyPressed

    private void LamaDoubleAntiplateletKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LamaDoubleAntiplateletKeyPressed
        Valid.pindah(evt,DoubleAntiplatelet,TD);
    }//GEN-LAST:event_LamaDoubleAntiplateletKeyPressed

    private void BetaBlokerKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BetaBlokerKeyPressed
        Valid.pindah(evt,TB,LamaBetaBloker);
    }//GEN-LAST:event_BetaBlokerKeyPressed

    private void LamaBetaBlokerKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LamaBetaBlokerKeyPressed
        Valid.pindah(evt,BetaBloker,PengobatanBAB);
    }//GEN-LAST:event_LamaBetaBlokerKeyPressed

    private void PengobatanBABKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PengobatanBABKeyPressed
        Valid.pindah(evt,LamaBetaBloker,LamaPengobatanBAB);
    }//GEN-LAST:event_PengobatanBABKeyPressed

    private void LamaPengobatanBABKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LamaPengobatanBABKeyPressed
        Valid.pindah(evt,PengobatanBAB,DoubleAntiplatelet);
    }//GEN-LAST:event_LamaPengobatanBABKeyPressed

    private void AlergiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlergiKeyPressed
        Valid.pindah(evt,KetStatusPsikologis,RiwayatDiabetesMelitus);
    }//GEN-LAST:event_AlergiKeyPressed

    private void TDKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TDKeyPressed
        Valid.pindah(evt,LamaDoubleAntiplatelet,Nadi);
    }//GEN-LAST:event_TDKeyPressed

    private void NadiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NadiKeyPressed
        Valid.pindah(evt,TD,Saturasi);
    }//GEN-LAST:event_NadiKeyPressed

    private void SaturasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SaturasiKeyPressed
        Valid.pindah(evt,Nadi,RR);
    }//GEN-LAST:event_SaturasiKeyPressed

    private void RRKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RRKeyPressed
        Valid.pindah(evt,Saturasi,Suhu);
    }//GEN-LAST:event_RRKeyPressed

    private void SuhuKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SuhuKeyPressed
        Valid.pindah(evt,RR,AllenRadialisKanan);
    }//GEN-LAST:event_SuhuKeyPressed

    private void AllenRadialisKananKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AllenRadialisKananKeyPressed
        Valid.pindah(evt,Suhu,AllenRadialisKiri);
    }//GEN-LAST:event_AllenRadialisKananKeyPressed

    private void AllenRadialisKiriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AllenRadialisKiriKeyPressed
        Valid.pindah(evt,AllenRadialisKanan,DorsalisPedisKanan);
    }//GEN-LAST:event_AllenRadialisKiriKeyPressed

    private void DorsalisPedisKananKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DorsalisPedisKananKeyPressed
        Valid.pindah(evt,AllenRadialisKiri,DorsalisPedisKiri);
    }//GEN-LAST:event_DorsalisPedisKananKeyPressed

    private void DorsalisPedisKiriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DorsalisPedisKiriKeyPressed
        Valid.pindah(evt,DorsalisPedisKanan,Nyeri);
    }//GEN-LAST:event_DorsalisPedisKiriKeyPressed

    private void BBKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BBKeyPressed
        Valid.pindah(evt,Urin24Jam,TB);
    }//GEN-LAST:event_BBKeyPressed

    private void TBKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TBKeyPressed
        Valid.pindah(evt,BB,BetaBloker);
    }//GEN-LAST:event_TBKeyPressed

    private void NyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NyeriKeyPressed
        Valid.pindah(evt,DorsalisPedisKiri,LokasiNyeri);
    }//GEN-LAST:event_NyeriKeyPressed

    private void LokasiNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LokasiNyeriKeyPressed
        Valid.pindah(evt,Nyeri,PencetusNyeri);
    }//GEN-LAST:event_LokasiNyeriKeyPressed

    private void PencetusNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PencetusNyeriKeyPressed
        Valid.pindah(evt,LokasiNyeri,SkalaNyeri);
    }//GEN-LAST:event_PencetusNyeriKeyPressed

    private void SkalaNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaNyeriKeyPressed
        Valid.pindah(evt,PencetusNyeri,KualitasNyeri);
    }//GEN-LAST:event_SkalaNyeriKeyPressed

    private void KualitasNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KualitasNyeriKeyPressed
        Valid.pindah(evt,SkalaNyeri,LamaNyeri);
    }//GEN-LAST:event_KualitasNyeriKeyPressed

    private void LamaNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LamaNyeriKeyPressed
        Valid.pindah(evt,KualitasNyeri,PenjalaranNyeri);
    }//GEN-LAST:event_LamaNyeriKeyPressed

    private void PenjalaranNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenjalaranNyeriKeyPressed
        Valid.pindah(evt,LamaNyeri,PenjalaranNyeriKe);
    }//GEN-LAST:event_PenjalaranNyeriKeyPressed

    private void PenjalaranNyeriKeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenjalaranNyeriKeKeyPressed
        Valid.pindah(evt,PenjalaranNyeri,EdukasiDiagnostikNonInvasif);
    }//GEN-LAST:event_PenjalaranNyeriKeKeyPressed

    private void EdukasiObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EdukasiObatKeyPressed
        Valid.pindah(evt,EdukasiManajemenNyeri,EdukasiRehabilitasi);
    }//GEN-LAST:event_EdukasiObatKeyPressed

    private void EdukasiDietNutrisiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EdukasiDietNutrisiKeyPressed
        Valid.pindah(evt,EdukasiDiagnosaManajemen,EdukasiPerawatanLuka);
    }//GEN-LAST:event_EdukasiDietNutrisiKeyPressed

    private void EdukasiDiagnosaManajemenKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EdukasiDiagnosaManajemenKeyPressed
        Valid.pindah(evt,EdukasiRehabilitasi,EdukasiDietNutrisi);
    }//GEN-LAST:event_EdukasiDiagnosaManajemenKeyPressed

    private void EdukasiPerawatanLukaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EdukasiPerawatanLukaKeyPressed
        Valid.pindah(evt,EdukasiDietNutrisi,EdukasiIntervensiNonBedah);
    }//GEN-LAST:event_EdukasiPerawatanLukaKeyPressed

    private void EdukasiRehabilitasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EdukasiRehabilitasiKeyPressed
        Valid.pindah(evt,EdukasiObat,EdukasiDiagnosaManajemen);
    }//GEN-LAST:event_EdukasiRehabilitasiKeyPressed

    private void EdukasiManajemenNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EdukasiManajemenNyeriKeyPressed
        Valid.pindah(evt,EdukasiDiagnostikNonInvasif,EdukasiObat);
    }//GEN-LAST:event_EdukasiManajemenNyeriKeyPressed

    private void EdukasiDiagnostikNonInvasifKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EdukasiDiagnostikNonInvasifKeyPressed
        Valid.pindah(evt,PenjalaranNyeriKe,EdukasiManajemenNyeri);
    }//GEN-LAST:event_EdukasiDiagnostikNonInvasifKeyPressed

    private void EdukasiIntervensiNonBedahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EdukasiIntervensiNonBedahKeyPressed
        Valid.pindah(evt,EdukasiPerawatanLuka,EdukasiLainnya);
    }//GEN-LAST:event_EdukasiIntervensiNonBedahKeyPressed

    private void EdukasiLainnyaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EdukasiLainnyaKeyPressed
        Valid.pindah(evt,EdukasiIntervensiNonBedah,LabPTINR);
    }//GEN-LAST:event_EdukasiLainnyaKeyPressed

    private void LabHbKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LabHbKeyPressed
        Valid.pindah(evt,LabAntiHCV,LabPTAPTT);
    }//GEN-LAST:event_LabHbKeyPressed

    private void LabHtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LabHtKeyPressed
        Valid.pindah(evt,LabPTINR,LabLeukosit);
    }//GEN-LAST:event_LabHtKeyPressed

    private void LabLeukositKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LabLeukositKeyPressed
        Valid.pindah(evt,LabHt,LabNatrium);
    }//GEN-LAST:event_LabLeukositKeyPressed

    private void LabNatriumKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LabNatriumKeyPressed
        Valid.pindah(evt,LabLeukosit,LabGDS);
    }//GEN-LAST:event_LabNatriumKeyPressed

    private void LabUreumKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LabUreumKeyPressed
        Valid.pindah(evt,LabPTAPTT,SkorJatuh);
    }//GEN-LAST:event_LabUreumKeyPressed

    private void LabKreatininKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LabKreatininKeyPressed
        Valid.pindah(evt,LabGDS,LabHBsAg);
    }//GEN-LAST:event_LabKreatininKeyPressed

    private void LabHBsAgKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LabHBsAgKeyPressed
        Valid.pindah(evt,LabKreatinin,LabKalium);
    }//GEN-LAST:event_LabHBsAgKeyPressed

    private void LabKaliumKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LabKaliumKeyPressed
        Valid.pindah(evt,LabHBsAg,LabAntiHCV);
    }//GEN-LAST:event_LabKaliumKeyPressed

    private void LabAntiHCVKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LabAntiHCVKeyPressed
        Valid.pindah(evt,LabKalium,LabHb);
    }//GEN-LAST:event_LabAntiHCVKeyPressed

    private void LabPTINRKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LabPTINRKeyPressed
        Valid.pindah(evt,EdukasiLainnya,LabHt);
    }//GEN-LAST:event_LabPTINRKeyPressed

    private void LabPTAPTTKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LabPTAPTTKeyPressed
        Valid.pindah(evt,LabHb,LabUreum);
    }//GEN-LAST:event_LabPTAPTTKeyPressed

    private void LabGDSKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LabGDSKeyPressed
        Valid.pindah(evt,LabNatrium,LabKreatinin);
    }//GEN-LAST:event_LabGDSKeyPressed

    private void SkorJatuhKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkorJatuhKeyPressed
        Valid.pindah(evt,LabUreum,RisikoJatuh);
    }//GEN-LAST:event_SkorJatuhKeyPressed

    private void RisikoJatuhKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RisikoJatuhKeyPressed
        Valid.pindah(evt,SkorJatuh,HasilEcho);
    }//GEN-LAST:event_RisikoJatuhKeyPressed

    private void HasilEchoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HasilEchoKeyPressed
        Valid.pindah(evt,RisikoJatuh,KesanEcho);
    }//GEN-LAST:event_HasilEchoKeyPressed

    private void KesanEchoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KesanEchoKeyPressed
        Valid.pindah(evt,HasilEcho,MasalahCurahJantung);
    }//GEN-LAST:event_KesanEchoKeyPressed

    private void MasalahCurahJantungKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MasalahCurahJantungKeyPressed
        Valid.pindah(evt,KesanEcho,MasalahRisikoInfeksi);
    }//GEN-LAST:event_MasalahCurahJantungKeyPressed

    private void MasalahPerfusiJantungKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MasalahPerfusiJantungKeyPressed
        Valid.pindah(evt,MasalahNyeri,MasalahRisikoJatuh);
    }//GEN-LAST:event_MasalahPerfusiJantungKeyPressed

    private void MasalahNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MasalahNyeriKeyPressed
        Valid.pindah(evt,MasalahRisikoPerdarahan,MasalahPerfusiJantung);
    }//GEN-LAST:event_MasalahNyeriKeyPressed

    private void MasalahRisikoInfeksiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MasalahRisikoInfeksiKeyPressed
        Valid.pindah(evt,MasalahCurahJantung,MasalahRisikoPerdarahan);
    }//GEN-LAST:event_MasalahRisikoInfeksiKeyPressed

    private void MasalahRisikoPerdarahanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MasalahRisikoPerdarahanKeyPressed
        Valid.pindah(evt,MasalahRisikoInfeksi,MasalahNyeri);
    }//GEN-LAST:event_MasalahRisikoPerdarahanKeyPressed

    private void MasalahRisikoJatuhKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MasalahRisikoJatuhKeyPressed
        Valid.pindah(evt,MasalahPerfusiJantung,RencanaManajemenNyeri);
    }//GEN-LAST:event_MasalahRisikoJatuhKeyPressed

    private void RencanaManajemenNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RencanaManajemenNyeriKeyPressed
        Valid.pindah(evt,MasalahRisikoJatuh,RencanaMonitoringKesadaran);
    }//GEN-LAST:event_RencanaManajemenNyeriKeyPressed

    private void RencanaMonitoringPerdarahanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RencanaMonitoringPerdarahanKeyPressed
        Valid.pindah(evt,RencanaMonitoringKesadaran,RencanaMonitoringTTV);
    }//GEN-LAST:event_RencanaMonitoringPerdarahanKeyPressed

    private void RencanaMonitoringTTVKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RencanaMonitoringTTVKeyPressed
        Valid.pindah(evt,RencanaMonitoringPerdarahan,RencanaLainnya);
    }//GEN-LAST:event_RencanaMonitoringTTVKeyPressed

    private void RencanaMonitoringKesadaranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RencanaMonitoringKesadaranKeyPressed
        Valid.pindah(evt,RencanaManajemenNyeri,RencanaMonitoringPerdarahan);
    }//GEN-LAST:event_RencanaMonitoringKesadaranKeyPressed

    private void RencanaLainnyaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RencanaLainnyaKeyPressed
        Valid.pindah(evt,RencanaMonitoringTTV,BtnSimpan);
    }//GEN-LAST:event_RencanaLainnyaKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMPenilaianAwalKeperawatanInvasifNonBedah dialog = new RMPenilaianAwalKeperawatanInvasifNonBedah(new javax.swing.JFrame(), true);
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
    private widget.TextBox Alergi;
    private widget.ComboBox AllenRadialisKanan;
    private widget.ComboBox AllenRadialisKiri;
    private widget.ComboBox BAB;
    private widget.TextBox BB;
    private widget.ComboBox BetaBloker;
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnBukaURL;
    private widget.Button BtnCari;
    private widget.Button BtnClosePhrase;
    private widget.Button BtnCloseUrl;
    private widget.Button BtnDownloadBukaFile;
    private widget.Button BtnDownloadFile;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPetugas;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.Button BtnSimpanTandaTangan;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.TextBox DiagnosisMedis;
    private widget.ComboBox DorsalisPedisKanan;
    private widget.ComboBox DorsalisPedisKiri;
    private widget.ComboBox DoubleAntiplatelet;
    private widget.ComboBox EdukasiDiagnosaManajemen;
    private widget.ComboBox EdukasiDiagnostikNonInvasif;
    private widget.ComboBox EdukasiDietNutrisi;
    private widget.ComboBox EdukasiIntervensiNonBedah;
    private widget.TextBox EdukasiLainnya;
    private widget.ComboBox EdukasiManajemenNyeri;
    private widget.ComboBox EdukasiObat;
    private widget.ComboBox EdukasiPerawatanLuka;
    private widget.ComboBox EdukasiRehabilitasi;
    private widget.PanelBiasa FormInput;
    private widget.ComboBox HasilEcho;
    private widget.ComboBox Informasi;
    private widget.TextBox Jk;
    private widget.TextBox JumlahSputum;
    private widget.TextBox KdPetugas;
    private widget.TextArea KeluhanUtama;
    private widget.TextBox KesanEcho;
    private widget.TextBox KetStatusPsikologis;
    private widget.ComboBox KonsistensiSputum;
    private widget.TextBox KualitasNyeri;
    private widget.Label LCount;
    private widget.TextBox LabAntiHCV;
    private widget.TextBox LabGDS;
    private widget.TextBox LabHBsAg;
    private widget.TextBox LabHb;
    private widget.TextBox LabHt;
    private widget.TextBox LabKalium;
    private widget.TextBox LabKreatinin;
    private widget.TextBox LabLeukosit;
    private widget.TextBox LabNatrium;
    private widget.TextBox LabPTAPTT;
    private widget.TextBox LabPTINR;
    private widget.TextBox LabUreum;
    private widget.TextBox LamaBetaBloker;
    private widget.TextBox LamaDoubleAntiplatelet;
    private widget.TextBox LamaNyeri;
    private widget.TextBox LamaPengobatanBAB;
    private widget.editorpane LoadHTML;
    private widget.TextBox LokasiNyeri;
    private widget.ComboBox MasalahCurahJantung;
    private widget.ComboBox MasalahNyeri;
    private widget.ComboBox MasalahPerfusiJantung;
    private widget.ComboBox MasalahRisikoInfeksi;
    private widget.ComboBox MasalahRisikoJatuh;
    private widget.ComboBox MasalahRisikoPerdarahan;
    private widget.MenuItem MnPenilaianKeperawatan;
    private widget.MenuItem MnPenilaianKeperawatanESign;
    private widget.MenuItem MnPenilaianKeperawatanSertisign;
    private widget.ComboBox MuntahDarah;
    private widget.TextBox Nadi;
    private widget.TextBox NmPetugas;
    private widget.ComboBox Nyeri;
    private widget.TextBox PencetusNyeri;
    private widget.ComboBox PengobatanBAB;
    private widget.ComboBox PenjalaranNyeri;
    private widget.TextBox PenjalaranNyeriKe;
    private widget.TextBox PernafasanLainnya;
    private widget.PasswordBox Phrase;
    private widget.TextBox RR;
    private widget.TextBox RencanaLainnya;
    private widget.ComboBox RencanaManajemenNyeri;
    private widget.ComboBox RencanaMonitoringKesadaran;
    private widget.ComboBox RencanaMonitoringPerdarahan;
    private widget.ComboBox RencanaMonitoringTTV;
    private widget.ComboBox RisikoJatuh;
    private widget.ComboBox RiwayatAsma;
    private widget.ComboBox RiwayatDiabetesMelitus;
    private widget.ComboBox RiwayatHipertensi;
    private widget.ComboBox RiwayatJantungBawaan;
    private widget.ComboBox RiwayatKanker;
    private widget.ComboBox RiwayatOperasi;
    private widget.ComboBox RiwayatPenyakitGinjal;
    private widget.ComboBox RiwayatTuberkulosis;
    private widget.TextBox Saturasi;
    private widget.ScrollPane Scroll;
    private widget.TextBox SkalaNyeri;
    private widget.TextBox SkorJatuh;
    private widget.ComboBox StatusFungsional;
    private widget.ComboBox StatusPsikologis;
    private widget.TextBox Suhu;
    private widget.TextBox TB;
    private widget.TextBox TCari;
    private widget.TextBox TD;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.TabPane TabRawat;
    private widget.TextBox TanggalRegistrasi;
    private widget.Tanggal TglAsuhan;
    private widget.TextBox TglLahir;
    private widget.ComboBox TujuanAngiografi;
    private widget.ComboBox TujuanDSETEEEndoskopi;
    private widget.ComboBox TujuanEndovenousLaser;
    private widget.TextBox TujuanLainnya;
    private widget.ComboBox TujuanPTCACathStandby;
    private widget.ComboBox TujuanPhlebectomy;
    private widget.TextBox URLSertisign;
    private widget.TextBox Urin24Jam;
    private widget.TextBox WarnaSputum;
    private javax.swing.JDialog WindowPhrase;
    private javax.swing.JDialog WindowURLSertisign;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame8;
    private widget.InternalFrame internalFrame9;
    private widget.Label jLabel10;
    private widget.Label jLabel100;
    private widget.Label jLabel101;
    private widget.Label jLabel102;
    private widget.Label jLabel103;
    private widget.Label jLabel104;
    private widget.Label jLabel105;
    private widget.Label jLabel106;
    private widget.Label jLabel107;
    private widget.Label jLabel108;
    private widget.Label jLabel109;
    private widget.Label jLabel11;
    private widget.Label jLabel110;
    private widget.Label jLabel111;
    private widget.Label jLabel112;
    private widget.Label jLabel113;
    private widget.Label jLabel114;
    private widget.Label jLabel115;
    private widget.Label jLabel116;
    private widget.Label jLabel117;
    private widget.Label jLabel118;
    private widget.Label jLabel119;
    private widget.Label jLabel120;
    private widget.Label jLabel121;
    private widget.Label jLabel122;
    private widget.Label jLabel123;
    private widget.Label jLabel124;
    private widget.Label jLabel125;
    private widget.Label jLabel126;
    private widget.Label jLabel127;
    private widget.Label jLabel128;
    private widget.Label jLabel129;
    private widget.Label jLabel130;
    private widget.Label jLabel131;
    private widget.Label jLabel132;
    private widget.Label jLabel133;
    private widget.Label jLabel134;
    private widget.Label jLabel135;
    private widget.Label jLabel136;
    private widget.Label jLabel137;
    private widget.Label jLabel138;
    private widget.Label jLabel139;
    private widget.Label jLabel140;
    private widget.Label jLabel141;
    private widget.Label jLabel142;
    private widget.Label jLabel143;
    private widget.Label jLabel144;
    private widget.Label jLabel145;
    private widget.Label jLabel146;
    private widget.Label jLabel147;
    private widget.Label jLabel148;
    private widget.Label jLabel149;
    private widget.Label jLabel150;
    private widget.Label jLabel151;
    private widget.Label jLabel152;
    private widget.Label jLabel153;
    private widget.Label jLabel154;
    private widget.Label jLabel155;
    private widget.Label jLabel156;
    private widget.Label jLabel157;
    private widget.Label jLabel158;
    private widget.Label jLabel159;
    private widget.Label jLabel160;
    private widget.Label jLabel161;
    private widget.Label jLabel162;
    private widget.Label jLabel163;
    private widget.Label jLabel164;
    private widget.Label jLabel165;
    private widget.Label jLabel166;
    private widget.Label jLabel167;
    private widget.Label jLabel168;
    private widget.Label jLabel169;
    private widget.Label jLabel170;
    private widget.Label jLabel171;
    private widget.Label jLabel172;
    private widget.Label jLabel173;
    private widget.Label jLabel174;
    private widget.Label jLabel175;
    private widget.Label jLabel176;
    private widget.Label jLabel177;
    private widget.Label jLabel178;
    private widget.Label jLabel179;
    private widget.Label jLabel180;
    private widget.Label jLabel181;
    private widget.Label jLabel182;
    private widget.Label jLabel183;
    private widget.Label jLabel184;
    private widget.Label jLabel185;
    private widget.Label jLabel186;
    private widget.Label jLabel187;
    private widget.Label jLabel188;
    private widget.Label jLabel189;
    private widget.Label jLabel19;
    private widget.Label jLabel190;
    private widget.Label jLabel191;
    private widget.Label jLabel192;
    private widget.Label jLabel193;
    private widget.Label jLabel194;
    private widget.Label jLabel195;
    private widget.Label jLabel196;
    private widget.Label jLabel198;
    private widget.Label jLabel199;
    private widget.Label jLabel200;
    private widget.Label jLabel201;
    private widget.Label jLabel202;
    private widget.Label jLabel203;
    private widget.Label jLabel204;
    private widget.Label jLabel205;
    private widget.Label jLabel206;
    private widget.Label jLabel207;
    private widget.Label jLabel208;
    private widget.Label jLabel209;
    private widget.Label jLabel21;
    private widget.Label jLabel210;
    private widget.Label jLabel212;
    private widget.Label jLabel213;
    private widget.Label jLabel215;
    private widget.Label jLabel216;
    private widget.Label jLabel217;
    private widget.Label jLabel218;
    private widget.Label jLabel219;
    private widget.Label jLabel220;
    private widget.Label jLabel221;
    private widget.Label jLabel222;
    private widget.Label jLabel223;
    private widget.Label jLabel224;
    private widget.Label jLabel225;
    private widget.Label jLabel226;
    private widget.Label jLabel227;
    private widget.Label jLabel228;
    private widget.Label jLabel229;
    private widget.Label jLabel230;
    private widget.Label jLabel231;
    private widget.Label jLabel232;
    private widget.Label jLabel233;
    private widget.Label jLabel234;
    private widget.Label jLabel235;
    private widget.Label jLabel36;
    private widget.Label jLabel47;
    private widget.Label jLabel48;
    private widget.Label jLabel50;
    private widget.Label jLabel51;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.PopupMenu jPopupMenu1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private widget.Label label11;
    private widget.Label label14;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.panelisi panelisi5;
    private widget.panelisi panelisi6;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,penilaian_awal_keperawatan_invasif_non_bedah.tanggal,penilaian_awal_keperawatan_invasif_non_bedah.informasi,penilaian_awal_keperawatan_invasif_non_bedah.nip,penilaian_awal_keperawatan_invasif_non_bedah.diagnosis_medis,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_angiografi,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_phlebectomy,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.tujuan_dse_tee_endoskopi,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_ptca_cath_standby_pci,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_endovenous_laser,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.status_fungsional,penilaian_awal_keperawatan_invasif_non_bedah.keluhan_utama,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.status_psikologis,penilaian_awal_keperawatan_invasif_non_bedah.keterangan_status_psikologis,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_hipertensi,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_asma,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_diabetes_melitus,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_penyakit_jantung_bawaan,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.riwayat_penyakit_ginjal,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_kanker,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_operasi,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_tuberkulosis,penilaian_awal_keperawatan_invasif_non_bedah.warna_sputum,penilaian_awal_keperawatan_invasif_non_bedah.konsistensi_sputum,penilaian_awal_keperawatan_invasif_non_bedah.jumlah_sputum,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.pernafasan_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.muntah_darah,penilaian_awal_keperawatan_invasif_non_bedah.bab,penilaian_awal_keperawatan_invasif_non_bedah.urin_24_jam,penilaian_awal_keperawatan_invasif_non_bedah.double_antiplatelet,penilaian_awal_keperawatan_invasif_non_bedah.lama_double_antiplatelet,penilaian_awal_keperawatan_invasif_non_bedah.beta_bloker,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.lama_beta_bloker,penilaian_awal_keperawatan_invasif_non_bedah.pengobatan_bab,penilaian_awal_keperawatan_invasif_non_bedah.lama_pengobatan_bab,penilaian_awal_keperawatan_invasif_non_bedah.alergi,penilaian_awal_keperawatan_invasif_non_bedah.td,penilaian_awal_keperawatan_invasif_non_bedah.nadi,penilaian_awal_keperawatan_invasif_non_bedah.saturasi,penilaian_awal_keperawatan_invasif_non_bedah.rr,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.suhu,penilaian_awal_keperawatan_invasif_non_bedah.allen_radialis_kanan,penilaian_awal_keperawatan_invasif_non_bedah.allen_radialis_kiri,penilaian_awal_keperawatan_invasif_non_bedah.dorsalis_pedis_kanan,penilaian_awal_keperawatan_invasif_non_bedah.dorsalis_pedis_kiri,penilaian_awal_keperawatan_invasif_non_bedah.bb,penilaian_awal_keperawatan_invasif_non_bedah.tb,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.nyeri,penilaian_awal_keperawatan_invasif_non_bedah.lokasi_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.pencetus_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.skala_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.kualitas_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.lama_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.penjalaran_nyeri,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.penjalaran_nyeri_ke,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_obat,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diet_nutrisi,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diagnosa_manajemen,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_perawatan_luka,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_rehabilitasi,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.edukasi_manajemen_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diagnostik_non_invasif,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_intervensi_non_bedah,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.lab_hb,penilaian_awal_keperawatan_invasif_non_bedah.lab_ht,penilaian_awal_keperawatan_invasif_non_bedah.lab_leukosit,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.lab_natrium,penilaian_awal_keperawatan_invasif_non_bedah.lab_ureum,penilaian_awal_keperawatan_invasif_non_bedah.lab_kreatinin,penilaian_awal_keperawatan_invasif_non_bedah.lab_hbsag,penilaian_awal_keperawatan_invasif_non_bedah.lab_kalium,penilaian_awal_keperawatan_invasif_non_bedah.lab_anti_hcv,penilaian_awal_keperawatan_invasif_non_bedah.lab_pt_inr,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.lab_pt_aptt,penilaian_awal_keperawatan_invasif_non_bedah.lab_gds,penilaian_awal_keperawatan_invasif_non_bedah.skor_risiko_jatuh,penilaian_awal_keperawatan_invasif_non_bedah.risiko_jatuh,penilaian_awal_keperawatan_invasif_non_bedah.hasil_echo,penilaian_awal_keperawatan_invasif_non_bedah.kesan_echo,penilaian_awal_keperawatan_invasif_non_bedah.masalah_penurunan_curah_jantung,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.masalah_penurunan_perfusi_jantung,penilaian_awal_keperawatan_invasif_non_bedah.masalah_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_tinggi_infeksi,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_perdarahan,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_jatuh,penilaian_awal_keperawatan_invasif_non_bedah.rencana_manajemen_nyeri,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_perdarahan,penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_ttv,penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_kesadaran,penilaian_awal_keperawatan_invasif_non_bedah.rencana_lainnya,petugas.nama from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join penilaian_awal_keperawatan_invasif_non_bedah on reg_periksa.no_rawat=penilaian_awal_keperawatan_invasif_non_bedah.no_rawat inner join petugas on penilaian_awal_keperawatan_invasif_non_bedah.nip=petugas.nip where penilaian_awal_keperawatan_invasif_non_bedah.tanggal between ? and ? "+
                    "order by penilaian_awal_keperawatan_invasif_non_bedah.tanggal"
                );
            }else{
                ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,penilaian_awal_keperawatan_invasif_non_bedah.tanggal,penilaian_awal_keperawatan_invasif_non_bedah.informasi,penilaian_awal_keperawatan_invasif_non_bedah.nip,penilaian_awal_keperawatan_invasif_non_bedah.diagnosis_medis,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_angiografi,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_phlebectomy,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.tujuan_dse_tee_endoskopi,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_ptca_cath_standby_pci,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_endovenous_laser,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.status_fungsional,penilaian_awal_keperawatan_invasif_non_bedah.keluhan_utama,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.status_psikologis,penilaian_awal_keperawatan_invasif_non_bedah.keterangan_status_psikologis,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_hipertensi,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_asma,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_diabetes_melitus,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_penyakit_jantung_bawaan,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.riwayat_penyakit_ginjal,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_kanker,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_operasi,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_tuberkulosis,penilaian_awal_keperawatan_invasif_non_bedah.warna_sputum,penilaian_awal_keperawatan_invasif_non_bedah.konsistensi_sputum,penilaian_awal_keperawatan_invasif_non_bedah.jumlah_sputum,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.pernafasan_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.muntah_darah,penilaian_awal_keperawatan_invasif_non_bedah.bab,penilaian_awal_keperawatan_invasif_non_bedah.urin_24_jam,penilaian_awal_keperawatan_invasif_non_bedah.double_antiplatelet,penilaian_awal_keperawatan_invasif_non_bedah.lama_double_antiplatelet,penilaian_awal_keperawatan_invasif_non_bedah.beta_bloker,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.lama_beta_bloker,penilaian_awal_keperawatan_invasif_non_bedah.pengobatan_bab,penilaian_awal_keperawatan_invasif_non_bedah.lama_pengobatan_bab,penilaian_awal_keperawatan_invasif_non_bedah.alergi,penilaian_awal_keperawatan_invasif_non_bedah.td,penilaian_awal_keperawatan_invasif_non_bedah.nadi,penilaian_awal_keperawatan_invasif_non_bedah.saturasi,penilaian_awal_keperawatan_invasif_non_bedah.rr,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.suhu,penilaian_awal_keperawatan_invasif_non_bedah.allen_radialis_kanan,penilaian_awal_keperawatan_invasif_non_bedah.allen_radialis_kiri,penilaian_awal_keperawatan_invasif_non_bedah.dorsalis_pedis_kanan,penilaian_awal_keperawatan_invasif_non_bedah.dorsalis_pedis_kiri,penilaian_awal_keperawatan_invasif_non_bedah.bb,penilaian_awal_keperawatan_invasif_non_bedah.tb,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.nyeri,penilaian_awal_keperawatan_invasif_non_bedah.lokasi_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.pencetus_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.skala_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.kualitas_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.lama_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.penjalaran_nyeri,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.penjalaran_nyeri_ke,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_obat,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diet_nutrisi,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diagnosa_manajemen,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_perawatan_luka,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_rehabilitasi,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.edukasi_manajemen_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diagnostik_non_invasif,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_intervensi_non_bedah,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.lab_hb,penilaian_awal_keperawatan_invasif_non_bedah.lab_ht,penilaian_awal_keperawatan_invasif_non_bedah.lab_leukosit,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.lab_natrium,penilaian_awal_keperawatan_invasif_non_bedah.lab_ureum,penilaian_awal_keperawatan_invasif_non_bedah.lab_kreatinin,penilaian_awal_keperawatan_invasif_non_bedah.lab_hbsag,penilaian_awal_keperawatan_invasif_non_bedah.lab_kalium,penilaian_awal_keperawatan_invasif_non_bedah.lab_anti_hcv,penilaian_awal_keperawatan_invasif_non_bedah.lab_pt_inr,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.lab_pt_aptt,penilaian_awal_keperawatan_invasif_non_bedah.lab_gds,penilaian_awal_keperawatan_invasif_non_bedah.skor_risiko_jatuh,penilaian_awal_keperawatan_invasif_non_bedah.risiko_jatuh,penilaian_awal_keperawatan_invasif_non_bedah.hasil_echo,penilaian_awal_keperawatan_invasif_non_bedah.kesan_echo,penilaian_awal_keperawatan_invasif_non_bedah.masalah_penurunan_curah_jantung,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.masalah_penurunan_perfusi_jantung,penilaian_awal_keperawatan_invasif_non_bedah.masalah_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_tinggi_infeksi,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_perdarahan,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_jatuh,penilaian_awal_keperawatan_invasif_non_bedah.rencana_manajemen_nyeri,"+
                    "penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_perdarahan,penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_ttv,penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_kesadaran,penilaian_awal_keperawatan_invasif_non_bedah.rencana_lainnya,petugas.nama from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join penilaian_awal_keperawatan_invasif_non_bedah on reg_periksa.no_rawat=penilaian_awal_keperawatan_invasif_non_bedah.no_rawat inner join petugas on penilaian_awal_keperawatan_invasif_non_bedah.nip=petugas.nip where penilaian_awal_keperawatan_invasif_non_bedah.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                    "penilaian_awal_keperawatan_invasif_non_bedah.nip like ? or petugas.nama like ? or penilaian_awal_keperawatan_invasif_non_bedah.diagnosis_medis like ?) order by penilaian_awal_keperawatan_invasif_non_bedah.tanggal"
                );
            }

            try {
                if(TCari.getText().trim().equals("")){
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                }else{
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                    ps.setString(8,"%"+TCari.getText()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("tgl_lahir"),rs.getString("jk").replaceAll("L","Laki-Laki").replaceAll("P","Perempuan"),
                        rs.getString("nip"),rs.getString("nama"),rs.getString("tanggal"),rs.getString("informasi"),rs.getString("diagnosis_medis"),rs.getString("tujuan_angiografi"),rs.getString("tujuan_phlebectomy"),
                        rs.getString("tujuan_dse_tee_endoskopi"),rs.getString("tujuan_ptca_cath_standby_pci"),rs.getString("tujuan_endovenous_laser"),rs.getString("tujuan_lainnya"),rs.getString("status_fungsional"),
                        rs.getString("keluhan_utama"),rs.getString("status_psikologis"),rs.getString("keterangan_status_psikologis"),rs.getString("riwayat_hipertensi"),rs.getString("riwayat_asma"),
                        rs.getString("riwayat_diabetes_melitus"),rs.getString("riwayat_penyakit_jantung_bawaan"),rs.getString("riwayat_penyakit_ginjal"),rs.getString("riwayat_kanker"),rs.getString("riwayat_operasi"),
                        rs.getString("riwayat_tuberkulosis"),rs.getString("warna_sputum"),rs.getString("konsistensi_sputum"),rs.getString("jumlah_sputum"),rs.getString("pernafasan_lainnya"),
                        rs.getString("muntah_darah"),rs.getString("bab"),rs.getString("urin_24_jam"),rs.getString("double_antiplatelet"),rs.getString("lama_double_antiplatelet"),rs.getString("beta_bloker"),
                        rs.getString("lama_beta_bloker"),rs.getString("pengobatan_bab"),rs.getString("lama_pengobatan_bab"),rs.getString("alergi"),rs.getString("td"),rs.getString("nadi"),rs.getString("saturasi"),
                        rs.getString("rr"),rs.getString("suhu"),rs.getString("allen_radialis_kanan"),rs.getString("allen_radialis_kiri"),rs.getString("dorsalis_pedis_kanan"),rs.getString("dorsalis_pedis_kiri"),
                        rs.getString("bb"),rs.getString("tb"),rs.getString("nyeri"),rs.getString("lokasi_nyeri"),rs.getString("pencetus_nyeri"),rs.getString("skala_nyeri"),rs.getString("kualitas_nyeri"),
                        rs.getString("lama_nyeri"),rs.getString("penjalaran_nyeri"),rs.getString("penjalaran_nyeri_ke"),rs.getString("edukasi_obat"),rs.getString("edukasi_diet_nutrisi"),
                        rs.getString("edukasi_diagnosa_manajemen"),rs.getString("edukasi_perawatan_luka"),rs.getString("edukasi_rehabilitasi"),rs.getString("edukasi_manajemen_nyeri"),
                        rs.getString("edukasi_diagnostik_non_invasif"),rs.getString("edukasi_intervensi_non_bedah"),rs.getString("edukasi_lainnya"),rs.getString("lab_hb"),rs.getString("lab_ht"),
                        rs.getString("lab_leukosit"),rs.getString("lab_natrium"),rs.getString("lab_ureum"),rs.getString("lab_kreatinin"),rs.getString("lab_hbsag"),rs.getString("lab_kalium"),rs.getString("lab_anti_hcv"),
                        rs.getString("lab_pt_inr"),rs.getString("lab_pt_aptt"),rs.getString("lab_gds"),rs.getString("skor_risiko_jatuh"),rs.getString("risiko_jatuh"),rs.getString("hasil_echo"),rs.getString("kesan_echo"),
                        rs.getString("masalah_penurunan_curah_jantung"),rs.getString("masalah_penurunan_perfusi_jantung"),rs.getString("masalah_nyeri"),rs.getString("masalah_risiko_tinggi_infeksi"),
                        rs.getString("masalah_risiko_perdarahan"),rs.getString("masalah_risiko_jatuh"),rs.getString("rencana_manajemen_nyeri"),rs.getString("rencana_monitoring_perdarahan"),
                        rs.getString("rencana_monitoring_ttv"),rs.getString("rencana_monitoring_kesadaran"),rs.getString("rencana_lainnya")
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

        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        LCount.setText(""+tabMode.getRowCount());
    }

    public void emptTeks() {
        TglAsuhan.setDate(new Date());
        Informasi.setSelectedIndex(0);
        DiagnosisMedis.setText("");
        TujuanAngiografi.setSelectedIndex(0);
        TujuanPhlebectomy.setSelectedIndex(0);
        TujuanDSETEEEndoskopi.setSelectedIndex(0);
        TujuanPTCACathStandby.setSelectedIndex(0);
        TujuanEndovenousLaser.setSelectedIndex(0);
        TujuanLainnya.setText("");
        StatusFungsional.setSelectedIndex(0);
        KeluhanUtama.setText("");
        StatusPsikologis.setSelectedIndex(0);
        KetStatusPsikologis.setText("");
        RiwayatHipertensi.setSelectedIndex(0);
        RiwayatAsma.setSelectedIndex(0);
        RiwayatDiabetesMelitus.setSelectedIndex(0);
        RiwayatJantungBawaan.setSelectedIndex(0);
        RiwayatPenyakitGinjal.setSelectedIndex(0);
        RiwayatKanker.setSelectedIndex(0);
        RiwayatOperasi.setSelectedIndex(0);
        RiwayatTuberkulosis.setSelectedIndex(0);
        WarnaSputum.setText("");
        KonsistensiSputum.setSelectedIndex(0);
        JumlahSputum.setText("");
        PernafasanLainnya.setText("");
        MuntahDarah.setSelectedIndex(0);
        BAB.setSelectedIndex(0);
        Urin24Jam.setText("");
        DoubleAntiplatelet.setSelectedIndex(0);
        LamaDoubleAntiplatelet.setText("");
        BetaBloker.setSelectedIndex(0);
        LamaBetaBloker.setText("");
        PengobatanBAB.setSelectedIndex(0);
        LamaPengobatanBAB.setText("");
        TD.setText("");
        Nadi.setText("");
        Saturasi.setText("");
        RR.setText("");
        Suhu.setText("");
        AllenRadialisKanan.setSelectedIndex(0);
        AllenRadialisKiri.setSelectedIndex(0);
        DorsalisPedisKanan.setSelectedIndex(0);
        DorsalisPedisKiri.setSelectedIndex(0);
        BB.setText("");
        TB.setText("");
        Nyeri.setSelectedIndex(0);
        LokasiNyeri.setText("");
        PencetusNyeri.setText("");
        SkalaNyeri.setText("");
        KualitasNyeri.setText("");
        LamaNyeri.setText("");
        PenjalaranNyeri.setSelectedIndex(0);
        PenjalaranNyeriKe.setText("");
        EdukasiObat.setSelectedIndex(0);
        EdukasiDietNutrisi.setSelectedIndex(0);
        EdukasiDiagnosaManajemen.setSelectedIndex(0);
        EdukasiPerawatanLuka.setSelectedIndex(0);
        EdukasiRehabilitasi.setSelectedIndex(0);
        EdukasiManajemenNyeri.setSelectedIndex(0);
        EdukasiDiagnostikNonInvasif.setSelectedIndex(0);
        EdukasiIntervensiNonBedah.setSelectedIndex(0);
        EdukasiLainnya.setText("");
        LabHb.setText("");
        LabHt.setText("");
        LabLeukosit.setText("");
        LabNatrium.setText("");
        LabUreum.setText("");
        LabKreatinin.setText("");
        LabHBsAg.setText("");
        LabKalium.setText("");
        LabAntiHCV.setText("");
        LabPTINR.setText("");
        LabPTAPTT.setText("");
        LabGDS.setText("");
        SkorJatuh.setText("");
        RisikoJatuh.setSelectedIndex(0);
        HasilEcho.setSelectedIndex(0);
        KesanEcho.setText("");
        MasalahCurahJantung.setSelectedIndex(0);
        MasalahPerfusiJantung.setSelectedIndex(0);
        MasalahNyeri.setSelectedIndex(0);
        MasalahRisikoInfeksi.setSelectedIndex(0);
        MasalahRisikoPerdarahan.setSelectedIndex(0);
        MasalahRisikoJatuh.setSelectedIndex(0);
        RencanaManajemenNyeri.setSelectedIndex(0);
        RencanaMonitoringPerdarahan.setSelectedIndex(0);
        RencanaMonitoringTTV.setSelectedIndex(0);
        RencanaMonitoringKesadaran.setSelectedIndex(0);
        RencanaLainnya.setText("");
        TabRawat.setSelectedIndex(0);
        DiagnosisMedis.requestFocus();
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            Jk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            Informasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            DiagnosisMedis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            TujuanAngiografi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            TujuanPhlebectomy.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            TujuanDSETEEEndoskopi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            TujuanPTCACathStandby.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            TujuanEndovenousLaser.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            TujuanLainnya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            StatusFungsional.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            KeluhanUtama.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            StatusPsikologis.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            KetStatusPsikologis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            RiwayatHipertensi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            RiwayatAsma.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
            RiwayatDiabetesMelitus.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
            RiwayatJantungBawaan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString());
            RiwayatPenyakitGinjal.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString());
            RiwayatKanker.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString());
            RiwayatOperasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString());
            RiwayatTuberkulosis.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString());
            WarnaSputum.setText(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString());
            KonsistensiSputum.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString());
            JumlahSputum.setText(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString());
            PernafasanLainnya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
            MuntahDarah.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),32).toString());
            BAB.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),33).toString());
            Urin24Jam.setText(tbObat.getValueAt(tbObat.getSelectedRow(),34).toString());
            DoubleAntiplatelet.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),35).toString());
            LamaDoubleAntiplatelet.setText(tbObat.getValueAt(tbObat.getSelectedRow(),36).toString());
            BetaBloker.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),37).toString());
            LamaBetaBloker.setText(tbObat.getValueAt(tbObat.getSelectedRow(),38).toString());
            PengobatanBAB.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),39).toString());
            LamaPengobatanBAB.setText(tbObat.getValueAt(tbObat.getSelectedRow(),40).toString());
            Alergi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),41).toString());
            TD.setText(tbObat.getValueAt(tbObat.getSelectedRow(),42).toString());
            Nadi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),43).toString());
            Saturasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),44).toString());
            RR.setText(tbObat.getValueAt(tbObat.getSelectedRow(),45).toString());
            Suhu.setText(tbObat.getValueAt(tbObat.getSelectedRow(),46).toString());
            AllenRadialisKanan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),47).toString());
            AllenRadialisKiri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),48).toString());
            DorsalisPedisKanan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),49).toString());
            DorsalisPedisKiri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),50).toString());
            BB.setText(tbObat.getValueAt(tbObat.getSelectedRow(),51).toString());
            TB.setText(tbObat.getValueAt(tbObat.getSelectedRow(),52).toString());
            Nyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),53).toString());
            LokasiNyeri.setText(tbObat.getValueAt(tbObat.getSelectedRow(),54).toString());
            PencetusNyeri.setText(tbObat.getValueAt(tbObat.getSelectedRow(),55).toString());
            SkalaNyeri.setText(tbObat.getValueAt(tbObat.getSelectedRow(),56).toString());
            KualitasNyeri.setText(tbObat.getValueAt(tbObat.getSelectedRow(),57).toString());
            LamaNyeri.setText(tbObat.getValueAt(tbObat.getSelectedRow(),58).toString());
            PenjalaranNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),59).toString());
            PenjalaranNyeriKe.setText(tbObat.getValueAt(tbObat.getSelectedRow(),60).toString());
            EdukasiObat.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),61).toString());
            EdukasiDietNutrisi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),62).toString());
            EdukasiDiagnosaManajemen.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),63).toString());
            EdukasiPerawatanLuka.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),64).toString());
            EdukasiRehabilitasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),65).toString());
            EdukasiManajemenNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),66).toString());
            EdukasiDiagnostikNonInvasif.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),67).toString());
            EdukasiIntervensiNonBedah.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),68).toString());
            EdukasiLainnya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),69).toString());
            LabHb.setText(tbObat.getValueAt(tbObat.getSelectedRow(),70).toString());
            LabHt.setText(tbObat.getValueAt(tbObat.getSelectedRow(),71).toString());
            LabLeukosit.setText(tbObat.getValueAt(tbObat.getSelectedRow(),72).toString());
            LabNatrium.setText(tbObat.getValueAt(tbObat.getSelectedRow(),73).toString());
            LabUreum.setText(tbObat.getValueAt(tbObat.getSelectedRow(),74).toString());
            LabKreatinin.setText(tbObat.getValueAt(tbObat.getSelectedRow(),75).toString());
            LabHBsAg.setText(tbObat.getValueAt(tbObat.getSelectedRow(),76).toString());
            LabKalium.setText(tbObat.getValueAt(tbObat.getSelectedRow(),77).toString());
            LabAntiHCV.setText(tbObat.getValueAt(tbObat.getSelectedRow(),78).toString());
            LabPTINR.setText(tbObat.getValueAt(tbObat.getSelectedRow(),79).toString());
            LabPTAPTT.setText(tbObat.getValueAt(tbObat.getSelectedRow(),80).toString());
            LabGDS.setText(tbObat.getValueAt(tbObat.getSelectedRow(),81).toString());
            SkorJatuh.setText(tbObat.getValueAt(tbObat.getSelectedRow(),82).toString());
            RisikoJatuh.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),83).toString());
            HasilEcho.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),84).toString());
            KesanEcho.setText(tbObat.getValueAt(tbObat.getSelectedRow(),85).toString());
            MasalahCurahJantung.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),86).toString());
            MasalahPerfusiJantung.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),87).toString());
            MasalahNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),88).toString());
            MasalahRisikoInfeksi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),89).toString());
            MasalahRisikoPerdarahan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),90).toString());
            MasalahRisikoJatuh.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),91).toString());
            RencanaManajemenNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),92).toString());
            RencanaMonitoringPerdarahan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),93).toString());
            RencanaMonitoringTTV.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),94).toString());
            RencanaMonitoringKesadaran.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),95).toString());
            RencanaLainnya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),96).toString());
            Valid.SetTgl2(TglAsuhan,tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            TanggalRegistrasi.setText("");
        }
    }

    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                "select reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,alergi_pasien.alergi "+
                "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis left join alergi_pasien on alergi_pasien.no_rkm_medis=pasien.no_rkm_medis "+
                "where reg_periksa.no_rawat=?"
            );
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    Jk.setText(rs.getString("jk").replaceAll("L","Laki-Laki").replaceAll("P","Perempuan"));
                    TglLahir.setText(rs.getString("tgl_lahir"));
                    Alergi.setText(rs.getString("alergi"));
                    TanggalRegistrasi.setText(rs.getString("tgl_registrasi")+" "+rs.getString("jam_reg"));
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

    public void setNoRm(String norwt,Date tgl2) {
        TNoRw.setText(norwt);
        TCari.setText(norwt);
        DTPCari2.setDate(tgl2);
        isRawat();
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getpenilaian_awal_keperawatan_invasif_non_bedah());
        BtnHapus.setEnabled(akses.getpenilaian_awal_keperawatan_invasif_non_bedah());
        BtnEdit.setEnabled(akses.getpenilaian_awal_keperawatan_invasif_non_bedah());
        BtnPrint.setEnabled(akses.getpenilaian_awal_keperawatan_invasif_non_bedah());
        if(akses.getjml2()>=1){
            KdPetugas.setEditable(false);
            BtnPetugas.setEnabled(false);
            KdPetugas.setText(akses.getkode());
            NmPetugas.setText(Sequel.CariPetugas(KdPetugas.getText()));
            if(NmPetugas.getText().equals("")){
                KdPetugas.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
            }
        }

        if(TANGGALMUNDUR.equals("no")){
            if(!akses.getkode().equals("Admin Utama")){
                TglAsuhan.setEditable(false);
                TglAsuhan.setEnabled(false);
            }
        }
    }

    public void setTampil(){
       TabRawat.setSelectedIndex(1);
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from penilaian_awal_keperawatan_invasif_non_bedah where no_rawat=?",1,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            TabRawat.setSelectedIndex(1);
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    private void ganti() {
        if(Sequel.mengedittf("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","no_rawat=?,tanggal=?,informasi=?,nip=?,diagnosis_medis=?,tujuan_angiografi=?,tujuan_phlebectomy=?,tujuan_dse_tee_endoskopi=?,tujuan_ptca_cath_standby_pci=?,"+
                "tujuan_endovenous_laser=?,tujuan_lainnya=?,status_fungsional=?,keluhan_utama=?,status_psikologis=?,keterangan_status_psikologis=?,riwayat_hipertensi=?,riwayat_asma=?,riwayat_diabetes_melitus=?,riwayat_penyakit_jantung_bawaan=?,"+
                "riwayat_penyakit_ginjal=?,riwayat_kanker=?,riwayat_operasi=?,riwayat_tuberkulosis=?,warna_sputum=?,konsistensi_sputum=?,jumlah_sputum=?,pernafasan_lainnya=?,muntah_darah=?,bab=?,urin_24_jam=?,double_antiplatelet=?,"+
                "lama_double_antiplatelet=?,beta_bloker=?,lama_beta_bloker=?,pengobatan_bab=?,lama_pengobatan_bab=?,alergi=?,td=?,nadi=?,saturasi=?,rr=?,suhu=?,allen_radialis_kanan=?,allen_radialis_kiri=?,dorsalis_pedis_kanan=?,dorsalis_pedis_kiri=?,"+
                "bb=?,tb=?,nyeri=?,lokasi_nyeri=?,pencetus_nyeri=?,skala_nyeri=?,kualitas_nyeri=?,lama_nyeri=?,penjalaran_nyeri=?,penjalaran_nyeri_ke=?,edukasi_obat=?,edukasi_diet_nutrisi=?,edukasi_diagnosa_manajemen=?,edukasi_perawatan_luka=?,"+
                "edukasi_rehabilitasi=?,edukasi_manajemen_nyeri=?,edukasi_diagnostik_non_invasif=?,edukasi_intervensi_non_bedah=?,edukasi_lainnya=?,lab_hb=?,lab_ht=?,lab_leukosit=?,lab_natrium=?,lab_ureum=?,lab_kreatinin=?,lab_hbsag=?,lab_kalium=?,"+
                "lab_anti_hcv=?,lab_pt_inr=?,lab_pt_aptt=?,lab_gds=?,skor_risiko_jatuh=?,risiko_jatuh=?,hasil_echo=?,kesan_echo=?,masalah_penurunan_curah_jantung=?,masalah_penurunan_perfusi_jantung=?,masalah_nyeri=?,masalah_risiko_tinggi_infeksi=?,"+
                "masalah_risiko_perdarahan=?,masalah_risiko_jatuh=?,rencana_manajemen_nyeri=?,rencana_monitoring_perdarahan=?,rencana_monitoring_ttv=?,rencana_monitoring_kesadaran=?,rencana_lainnya=?",93,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),Informasi.getSelectedItem().toString(),KdPetugas.getText(),DiagnosisMedis.getText(),TujuanAngiografi.getSelectedItem().toString(),TujuanPhlebectomy.getSelectedItem().toString(),
                TujuanDSETEEEndoskopi.getSelectedItem().toString(),TujuanPTCACathStandby.getSelectedItem().toString(),TujuanEndovenousLaser.getSelectedItem().toString(),TujuanLainnya.getText(),StatusFungsional.getSelectedItem().toString(),KeluhanUtama.getText(),
                StatusPsikologis.getSelectedItem().toString(),KetStatusPsikologis.getText(),RiwayatHipertensi.getSelectedItem().toString(),RiwayatAsma.getSelectedItem().toString(),RiwayatDiabetesMelitus.getSelectedItem().toString(),RiwayatJantungBawaan.getSelectedItem().toString(),
                RiwayatPenyakitGinjal.getSelectedItem().toString(),RiwayatKanker.getSelectedItem().toString(),RiwayatOperasi.getSelectedItem().toString(),RiwayatTuberkulosis.getSelectedItem().toString(),WarnaSputum.getText(),KonsistensiSputum.getSelectedItem().toString(),
                JumlahSputum.getText(),PernafasanLainnya.getText(),MuntahDarah.getSelectedItem().toString(),BAB.getSelectedItem().toString(),Urin24Jam.getText(),DoubleAntiplatelet.getSelectedItem().toString(),LamaDoubleAntiplatelet.getText(),BetaBloker.getSelectedItem().toString(),
                LamaBetaBloker.getText(),PengobatanBAB.getSelectedItem().toString(),LamaPengobatanBAB.getText(),Alergi.getText(),TD.getText(),Nadi.getText(),Saturasi.getText(),RR.getText(),Suhu.getText(),AllenRadialisKanan.getSelectedItem().toString(),
                AllenRadialisKiri.getSelectedItem().toString(),DorsalisPedisKanan.getSelectedItem().toString(),DorsalisPedisKiri.getSelectedItem().toString(),BB.getText(),TB.getText(),Nyeri.getSelectedItem().toString(),LokasiNyeri.getText(),PencetusNyeri.getText(),SkalaNyeri.getText(),
                KualitasNyeri.getText(),LamaNyeri.getText(),PenjalaranNyeri.getSelectedItem().toString(),PenjalaranNyeriKe.getText(),EdukasiObat.getSelectedItem().toString(),EdukasiDietNutrisi.getSelectedItem().toString(),EdukasiDiagnosaManajemen.getSelectedItem().toString(),
                EdukasiPerawatanLuka.getSelectedItem().toString(),EdukasiRehabilitasi.getSelectedItem().toString(),EdukasiManajemenNyeri.getSelectedItem().toString(),EdukasiDiagnostikNonInvasif.getSelectedItem().toString(),EdukasiIntervensiNonBedah.getSelectedItem().toString(),
                EdukasiLainnya.getText(),LabHb.getText(),LabHt.getText(),LabLeukosit.getText(),LabNatrium.getText(),LabUreum.getText(),LabKreatinin.getText(),LabHBsAg.getText(),LabKalium.getText(),LabAntiHCV.getText(),LabPTINR.getText(),LabPTAPTT.getText(),LabGDS.getText(),
                SkorJatuh.getText(),RisikoJatuh.getSelectedItem().toString(),HasilEcho.getSelectedItem().toString(),KesanEcho.getText(),MasalahCurahJantung.getSelectedItem().toString(),MasalahPerfusiJantung.getSelectedItem().toString(),MasalahNyeri.getSelectedItem().toString(),
                MasalahRisikoInfeksi.getSelectedItem().toString(),MasalahRisikoPerdarahan.getSelectedItem().toString(),MasalahRisikoJatuh.getSelectedItem().toString(),RencanaManajemenNyeri.getSelectedItem().toString(),RencanaMonitoringPerdarahan.getSelectedItem().toString(),
                RencanaMonitoringTTV.getSelectedItem().toString(),RencanaMonitoringKesadaran.getSelectedItem().toString(),RencanaLainnya.getText(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
            })==true){
               if(!Alergi.getText().equals("")){
                   Sequel.menyimpan2("alergi_pasien","?,?",2,new String[]{TNoRM.getText(),Alergi.getText()},"no_rkm_medis=?","alergi=?",2,new String[]{Alergi.getText(),TNoRM.getText()});
               }
               tbObat.setValueAt(TNoRw.getText(),tbObat.getSelectedRow(),0);
               tbObat.setValueAt(TNoRM.getText(),tbObat.getSelectedRow(),1);
               tbObat.setValueAt(TPasien.getText(),tbObat.getSelectedRow(),2);
               tbObat.setValueAt(TglLahir.getText(),tbObat.getSelectedRow(),3);
               tbObat.setValueAt(Jk.getText(),tbObat.getSelectedRow(),4);
               tbObat.setValueAt(KdPetugas.getText(),tbObat.getSelectedRow(),5);
               tbObat.setValueAt(NmPetugas.getText(),tbObat.getSelectedRow(),6);
               tbObat.setValueAt(Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),tbObat.getSelectedRow(),7);
               tbObat.setValueAt(Informasi.getSelectedItem().toString(),tbObat.getSelectedRow(),8);
               tbObat.setValueAt(DiagnosisMedis.getText(),tbObat.getSelectedRow(),9);
               tbObat.setValueAt(TujuanAngiografi.getSelectedItem().toString(),tbObat.getSelectedRow(),10);
               tbObat.setValueAt(TujuanPhlebectomy.getSelectedItem().toString(),tbObat.getSelectedRow(),11);
               tbObat.setValueAt(TujuanDSETEEEndoskopi.getSelectedItem().toString(),tbObat.getSelectedRow(),12);
               tbObat.setValueAt(TujuanPTCACathStandby.getSelectedItem().toString(),tbObat.getSelectedRow(),13);
               tbObat.setValueAt(TujuanEndovenousLaser.getSelectedItem().toString(),tbObat.getSelectedRow(),14);
               tbObat.setValueAt(TujuanLainnya.getText(),tbObat.getSelectedRow(),15);
               tbObat.setValueAt(StatusFungsional.getSelectedItem().toString(),tbObat.getSelectedRow(),16);
               tbObat.setValueAt(KeluhanUtama.getText(),tbObat.getSelectedRow(),17);
               tbObat.setValueAt(StatusPsikologis.getSelectedItem().toString(),tbObat.getSelectedRow(),18);
               tbObat.setValueAt(KetStatusPsikologis.getText(),tbObat.getSelectedRow(),19);
               tbObat.setValueAt(RiwayatHipertensi.getSelectedItem().toString(),tbObat.getSelectedRow(),20);
               tbObat.setValueAt(RiwayatAsma.getSelectedItem().toString(),tbObat.getSelectedRow(),21);
               tbObat.setValueAt(RiwayatDiabetesMelitus.getSelectedItem().toString(),tbObat.getSelectedRow(),22);
               tbObat.setValueAt(RiwayatJantungBawaan.getSelectedItem().toString(),tbObat.getSelectedRow(),23);
               tbObat.setValueAt(RiwayatPenyakitGinjal.getSelectedItem().toString(),tbObat.getSelectedRow(),24);
               tbObat.setValueAt(RiwayatKanker.getSelectedItem().toString(),tbObat.getSelectedRow(),25);
               tbObat.setValueAt(RiwayatOperasi.getSelectedItem().toString(),tbObat.getSelectedRow(),26);
               tbObat.setValueAt(RiwayatTuberkulosis.getSelectedItem().toString(),tbObat.getSelectedRow(),27);
               tbObat.setValueAt(WarnaSputum.getText(),tbObat.getSelectedRow(),28);
               tbObat.setValueAt(KonsistensiSputum.getSelectedItem().toString(),tbObat.getSelectedRow(),29);
               tbObat.setValueAt(JumlahSputum.getText(),tbObat.getSelectedRow(),30);
               tbObat.setValueAt(PernafasanLainnya.getText(),tbObat.getSelectedRow(),31);
               tbObat.setValueAt(MuntahDarah.getSelectedItem().toString(),tbObat.getSelectedRow(),32);
               tbObat.setValueAt(BAB.getSelectedItem().toString(),tbObat.getSelectedRow(),33);
               tbObat.setValueAt(Urin24Jam.getText(),tbObat.getSelectedRow(),34);
               tbObat.setValueAt(DoubleAntiplatelet.getSelectedItem().toString(),tbObat.getSelectedRow(),35);
               tbObat.setValueAt(LamaDoubleAntiplatelet.getText(),tbObat.getSelectedRow(),36);
               tbObat.setValueAt(BetaBloker.getSelectedItem().toString(),tbObat.getSelectedRow(),37);
               tbObat.setValueAt(LamaBetaBloker.getText(),tbObat.getSelectedRow(),38);
               tbObat.setValueAt(PengobatanBAB.getSelectedItem().toString(),tbObat.getSelectedRow(),39);
               tbObat.setValueAt(LamaPengobatanBAB.getText(),tbObat.getSelectedRow(),40);
               tbObat.setValueAt(Alergi.getText(),tbObat.getSelectedRow(),41);
               tbObat.setValueAt(TD.getText(),tbObat.getSelectedRow(),42);
               tbObat.setValueAt(Nadi.getText(),tbObat.getSelectedRow(),43);
               tbObat.setValueAt(Saturasi.getText(),tbObat.getSelectedRow(),44);
               tbObat.setValueAt(RR.getText(),tbObat.getSelectedRow(),45);
               tbObat.setValueAt(Suhu.getText(),tbObat.getSelectedRow(),46);
               tbObat.setValueAt(AllenRadialisKanan.getSelectedItem().toString(),tbObat.getSelectedRow(),47);
               tbObat.setValueAt(AllenRadialisKiri.getSelectedItem().toString(),tbObat.getSelectedRow(),48);
               tbObat.setValueAt(DorsalisPedisKanan.getSelectedItem().toString(),tbObat.getSelectedRow(),49);
               tbObat.setValueAt(DorsalisPedisKiri.getSelectedItem().toString(),tbObat.getSelectedRow(),50);
               tbObat.setValueAt(BB.getText(),tbObat.getSelectedRow(),51);
               tbObat.setValueAt(TB.getText(),tbObat.getSelectedRow(),52);
               tbObat.setValueAt(Nyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),53);
               tbObat.setValueAt(LokasiNyeri.getText(),tbObat.getSelectedRow(),54);
               tbObat.setValueAt(PencetusNyeri.getText(),tbObat.getSelectedRow(),55);
               tbObat.setValueAt(SkalaNyeri.getText(),tbObat.getSelectedRow(),56);
               tbObat.setValueAt(KualitasNyeri.getText(),tbObat.getSelectedRow(),57);
               tbObat.setValueAt(LamaNyeri.getText(),tbObat.getSelectedRow(),58);
               tbObat.setValueAt(PenjalaranNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),59);
               tbObat.setValueAt(PenjalaranNyeriKe.getText(),tbObat.getSelectedRow(),60);
               tbObat.setValueAt(EdukasiObat.getSelectedItem().toString(),tbObat.getSelectedRow(),61);
               tbObat.setValueAt(EdukasiDietNutrisi.getSelectedItem().toString(),tbObat.getSelectedRow(),62);
               tbObat.setValueAt(EdukasiDiagnosaManajemen.getSelectedItem().toString(),tbObat.getSelectedRow(),63);
               tbObat.setValueAt(EdukasiPerawatanLuka.getSelectedItem().toString(),tbObat.getSelectedRow(),64);
               tbObat.setValueAt(EdukasiRehabilitasi.getSelectedItem().toString(),tbObat.getSelectedRow(),65);
               tbObat.setValueAt(EdukasiManajemenNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),66);
               tbObat.setValueAt(EdukasiDiagnostikNonInvasif.getSelectedItem().toString(),tbObat.getSelectedRow(),67);
               tbObat.setValueAt(EdukasiIntervensiNonBedah.getSelectedItem().toString(),tbObat.getSelectedRow(),68);
               tbObat.setValueAt(EdukasiLainnya.getText(),tbObat.getSelectedRow(),69);
               tbObat.setValueAt(LabHb.getText(),tbObat.getSelectedRow(),70);
               tbObat.setValueAt(LabHt.getText(),tbObat.getSelectedRow(),71);
               tbObat.setValueAt(LabLeukosit.getText(),tbObat.getSelectedRow(),72);
               tbObat.setValueAt(LabNatrium.getText(),tbObat.getSelectedRow(),73);
               tbObat.setValueAt(LabUreum.getText(),tbObat.getSelectedRow(),74);
               tbObat.setValueAt(LabKreatinin.getText(),tbObat.getSelectedRow(),75);
               tbObat.setValueAt(LabHBsAg.getText(),tbObat.getSelectedRow(),76);
               tbObat.setValueAt(LabKalium.getText(),tbObat.getSelectedRow(),77);
               tbObat.setValueAt(LabAntiHCV.getText(),tbObat.getSelectedRow(),78);
               tbObat.setValueAt(LabPTINR.getText(),tbObat.getSelectedRow(),79);
               tbObat.setValueAt(LabPTAPTT.getText(),tbObat.getSelectedRow(),80);
               tbObat.setValueAt(LabGDS.getText(),tbObat.getSelectedRow(),81);
               tbObat.setValueAt(SkorJatuh.getText(),tbObat.getSelectedRow(),82);
               tbObat.setValueAt(RisikoJatuh.getSelectedItem().toString(),tbObat.getSelectedRow(),83);
               tbObat.setValueAt(HasilEcho.getSelectedItem().toString(),tbObat.getSelectedRow(),84);
               tbObat.setValueAt(KesanEcho.getText(),tbObat.getSelectedRow(),85);
               tbObat.setValueAt(MasalahCurahJantung.getSelectedItem().toString(),tbObat.getSelectedRow(),86);
               tbObat.setValueAt(MasalahPerfusiJantung.getSelectedItem().toString(),tbObat.getSelectedRow(),87);
               tbObat.setValueAt(MasalahNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),88);
               tbObat.setValueAt(MasalahRisikoInfeksi.getSelectedItem().toString(),tbObat.getSelectedRow(),89);
               tbObat.setValueAt(MasalahRisikoPerdarahan.getSelectedItem().toString(),tbObat.getSelectedRow(),90);
               tbObat.setValueAt(MasalahRisikoJatuh.getSelectedItem().toString(),tbObat.getSelectedRow(),91);
               tbObat.setValueAt(RencanaManajemenNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),92);
               tbObat.setValueAt(RencanaMonitoringPerdarahan.getSelectedItem().toString(),tbObat.getSelectedRow(),93);
               tbObat.setValueAt(RencanaMonitoringTTV.getSelectedItem().toString(),tbObat.getSelectedRow(),94);
               tbObat.setValueAt(RencanaMonitoringKesadaran.getSelectedItem().toString(),tbObat.getSelectedRow(),95);
               tbObat.setValueAt(RencanaLainnya.getText(),tbObat.getSelectedRow(),96);
               emptTeks();
               TabRawat.setSelectedIndex(1);
        }
    }

    private void simpan() {
        if(Sequel.menyimpantf("penilaian_awal_keperawatan_invasif_non_bedah","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'','','','','','','','','','','','','','','','','','','','','','','','','','','',''","No.Rawat",92,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),Informasi.getSelectedItem().toString(),KdPetugas.getText(),DiagnosisMedis.getText(),TujuanAngiografi.getSelectedItem().toString(),TujuanPhlebectomy.getSelectedItem().toString(),TujuanDSETEEEndoskopi.getSelectedItem().toString(),
                TujuanPTCACathStandby.getSelectedItem().toString(),TujuanEndovenousLaser.getSelectedItem().toString(),TujuanLainnya.getText(),StatusFungsional.getSelectedItem().toString(),KeluhanUtama.getText(),StatusPsikologis.getSelectedItem().toString(),KetStatusPsikologis.getText(),RiwayatHipertensi.getSelectedItem().toString(),RiwayatAsma.getSelectedItem().toString(),
                RiwayatDiabetesMelitus.getSelectedItem().toString(),RiwayatJantungBawaan.getSelectedItem().toString(),RiwayatPenyakitGinjal.getSelectedItem().toString(),RiwayatKanker.getSelectedItem().toString(),RiwayatOperasi.getSelectedItem().toString(),RiwayatTuberkulosis.getSelectedItem().toString(),WarnaSputum.getText(),KonsistensiSputum.getSelectedItem().toString(),
                JumlahSputum.getText(),PernafasanLainnya.getText(),MuntahDarah.getSelectedItem().toString(),BAB.getSelectedItem().toString(),Urin24Jam.getText(),DoubleAntiplatelet.getSelectedItem().toString(),LamaDoubleAntiplatelet.getText(),BetaBloker.getSelectedItem().toString(),LamaBetaBloker.getText(),PengobatanBAB.getSelectedItem().toString(),LamaPengobatanBAB.getText(),
                Alergi.getText(),TD.getText(),Nadi.getText(),Saturasi.getText(),RR.getText(),Suhu.getText(),AllenRadialisKanan.getSelectedItem().toString(),AllenRadialisKiri.getSelectedItem().toString(),DorsalisPedisKanan.getSelectedItem().toString(),DorsalisPedisKiri.getSelectedItem().toString(),BB.getText(),TB.getText(),Nyeri.getSelectedItem().toString(),LokasiNyeri.getText(),
                PencetusNyeri.getText(),SkalaNyeri.getText(),KualitasNyeri.getText(),LamaNyeri.getText(),PenjalaranNyeri.getSelectedItem().toString(),PenjalaranNyeriKe.getText(),EdukasiObat.getSelectedItem().toString(),EdukasiDietNutrisi.getSelectedItem().toString(),EdukasiDiagnosaManajemen.getSelectedItem().toString(),EdukasiPerawatanLuka.getSelectedItem().toString(),
                EdukasiRehabilitasi.getSelectedItem().toString(),EdukasiManajemenNyeri.getSelectedItem().toString(),EdukasiDiagnostikNonInvasif.getSelectedItem().toString(),EdukasiIntervensiNonBedah.getSelectedItem().toString(),EdukasiLainnya.getText(),LabHb.getText(),LabHt.getText(),LabLeukosit.getText(),LabNatrium.getText(),LabUreum.getText(),LabKreatinin.getText(),
                LabHBsAg.getText(),LabKalium.getText(),LabAntiHCV.getText(),LabPTINR.getText(),LabPTAPTT.getText(),LabGDS.getText(),SkorJatuh.getText(),RisikoJatuh.getSelectedItem().toString(),HasilEcho.getSelectedItem().toString(),KesanEcho.getText(),MasalahCurahJantung.getSelectedItem().toString(),MasalahPerfusiJantung.getSelectedItem().toString(),
                MasalahNyeri.getSelectedItem().toString(),MasalahRisikoInfeksi.getSelectedItem().toString(),MasalahRisikoPerdarahan.getSelectedItem().toString(),MasalahRisikoJatuh.getSelectedItem().toString(),RencanaManajemenNyeri.getSelectedItem().toString(),RencanaMonitoringPerdarahan.getSelectedItem().toString(),RencanaMonitoringTTV.getSelectedItem().toString(),
                RencanaMonitoringKesadaran.getSelectedItem().toString(),RencanaLainnya.getText()
            })==true){
                if(!Alergi.getText().equals("")){
                    Sequel.menyimpan2("alergi_pasien","?,?",2,new String[]{TNoRM.getText(),Alergi.getText()},"no_rkm_medis=?","alergi=?",2,new String[]{Alergi.getText(),TNoRM.getText()});
                }
                tabMode.addRow(new Object[]{
                    TNoRw.getText(),TNoRM.getText(),TPasien.getText(),TglLahir.getText(),Jk.getText(),KdPetugas.getText(),NmPetugas.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),Informasi.getSelectedItem().toString(),DiagnosisMedis.getText(),TujuanAngiografi.getSelectedItem().toString(),
                    TujuanPhlebectomy.getSelectedItem().toString(),TujuanDSETEEEndoskopi.getSelectedItem().toString(),TujuanPTCACathStandby.getSelectedItem().toString(),TujuanEndovenousLaser.getSelectedItem().toString(),TujuanLainnya.getText(),StatusFungsional.getSelectedItem().toString(),KeluhanUtama.getText(),StatusPsikologis.getSelectedItem().toString(),
                    KetStatusPsikologis.getText(),RiwayatHipertensi.getSelectedItem().toString(),RiwayatAsma.getSelectedItem().toString(),RiwayatDiabetesMelitus.getSelectedItem().toString(),RiwayatJantungBawaan.getSelectedItem().toString(),RiwayatPenyakitGinjal.getSelectedItem().toString(),RiwayatKanker.getSelectedItem().toString(),RiwayatOperasi.getSelectedItem().toString(),
                    RiwayatTuberkulosis.getSelectedItem().toString(),WarnaSputum.getText(),KonsistensiSputum.getSelectedItem().toString(),JumlahSputum.getText(),PernafasanLainnya.getText(),MuntahDarah.getSelectedItem().toString(),BAB.getSelectedItem().toString(),Urin24Jam.getText(),DoubleAntiplatelet.getSelectedItem().toString(),LamaDoubleAntiplatelet.getText(),
                    BetaBloker.getSelectedItem().toString(),LamaBetaBloker.getText(),PengobatanBAB.getSelectedItem().toString(),LamaPengobatanBAB.getText(),Alergi.getText(),TD.getText(),Nadi.getText(),Saturasi.getText(),RR.getText(),Suhu.getText(),AllenRadialisKanan.getSelectedItem().toString(),AllenRadialisKiri.getSelectedItem().toString(),
                    DorsalisPedisKanan.getSelectedItem().toString(),DorsalisPedisKiri.getSelectedItem().toString(),BB.getText(),TB.getText(),Nyeri.getSelectedItem().toString(),LokasiNyeri.getText(),PencetusNyeri.getText(),SkalaNyeri.getText(),KualitasNyeri.getText(),LamaNyeri.getText(),PenjalaranNyeri.getSelectedItem().toString(),PenjalaranNyeriKe.getText(),
                    EdukasiObat.getSelectedItem().toString(),EdukasiDietNutrisi.getSelectedItem().toString(),EdukasiDiagnosaManajemen.getSelectedItem().toString(),EdukasiPerawatanLuka.getSelectedItem().toString(),EdukasiRehabilitasi.getSelectedItem().toString(),EdukasiManajemenNyeri.getSelectedItem().toString(),EdukasiDiagnostikNonInvasif.getSelectedItem().toString(),
                    EdukasiIntervensiNonBedah.getSelectedItem().toString(),EdukasiLainnya.getText(),LabHb.getText(),LabHt.getText(),LabLeukosit.getText(),LabNatrium.getText(),LabUreum.getText(),LabKreatinin.getText(),LabHBsAg.getText(),LabKalium.getText(),LabAntiHCV.getText(),LabPTINR.getText(),LabPTAPTT.getText(),LabGDS.getText(),SkorJatuh.getText(),
                    RisikoJatuh.getSelectedItem().toString(),HasilEcho.getSelectedItem().toString(),KesanEcho.getText(),MasalahCurahJantung.getSelectedItem().toString(),MasalahPerfusiJantung.getSelectedItem().toString(),MasalahNyeri.getSelectedItem().toString(),MasalahRisikoInfeksi.getSelectedItem().toString(),MasalahRisikoPerdarahan.getSelectedItem().toString(),
                    MasalahRisikoJatuh.getSelectedItem().toString(),RencanaManajemenNyeri.getSelectedItem().toString(),RencanaMonitoringPerdarahan.getSelectedItem().toString(),RencanaMonitoringTTV.getSelectedItem().toString(),RencanaMonitoringKesadaran.getSelectedItem().toString(),RencanaLainnya.getText()
                });
                LCount.setText(""+tabMode.getRowCount());
                emptTeks();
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
        if(petugas!=null){
            petugas.dispose();
        }
        super.dispose();
    }
}
