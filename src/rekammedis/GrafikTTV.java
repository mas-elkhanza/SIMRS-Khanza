/*
 * Grafik Tanda Vital (TTV) rawat inap.
 *
 * Tampilan dan cetakan MENGIKUTI FORMULIR KERTAS "GRAFIK TANDA VITAL" RS Puspa Husada :
 *   - satu lembar = 7 hari, tiap hari 4 kolom : P (Pagi), S (Siang), S (Sore), M (Malam)
 *   - baris judul : Tanggal/Bulan, Hari ke, P S S M
 *   - grafik : Nadi 40-160 /menit (kiri) dan Suhu 35-41 C (kanan, ikut skala yang sama),
 *     6 pita besar x 5 kotak kecil (1 pita = 20 /menit = 1 C ; 1 kotak kecil = 4 /menit = 0,2 C)
 *   - Nadi = titik merah (bulat penuh), Suhu = tanda silang biru
 *   - baris isian bawah : Respirasi, Tensi (sistolik/diastolik), SpO2 (dari data Pemeriksaan Ranap),
 *     Oral / Parenteral / Injeksi dan blok Intake / Output / Balance Cairan (dikosongkan untuk tulisan tangan)
 *
 * Sumber data : tabel pemeriksaan_ranap (suhu_tubuh, tensi, nadi, respirasi, spo2) per No.Rawat,
 *   ditambah Catatan Observasi Ranap, Kebidanan dan Postpartum (tabel catatan_observasi_ranap, _kebidanan, _postpartum : suhu, td, hr, rr, spo2).
 *   Bila waktunya sama dengan pemeriksaan ranap, catatan observasi hanya melengkapi nilai yang kosong.
 * Satuan mengikuti Kamus Data RME Kemenkes (KMK HK.01.07/MENKES/1423/2022) :
 *   denyut jantung dan pernapasan per menit, tekanan darah mmHg, suhu derajat Celsius.
 *
 * Pembagian kolom (jam) tiap kali pemeriksaan ditempatkan pada kolom :
 *   Pagi 05.00-10.59, Siang 11.00-16.59, Sore 17.00-22.59, Malam 23.00-04.59 (00.00-04.59 masuk Malam hari sebelumnya).
 *   Ubah SHIFT_MULAI_JAM bila pembagian jam di RS berbeda.
 *
 * Dipakai oleh DlgRawatInap (tab Grafik TTV) dan RMRiwayatPerawatan (riwayat pasien).
 * Hanya memakai Java standar (Swing/Java2D, java.sql, java.time) - tanpa pustaka tambahan.
 */
package rekammedis;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.Stroke;
import java.awt.FlowLayout;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.awt.print.PageFormat;
import java.awt.print.Paper;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.Scrollable;
import javax.swing.SwingConstants;
import javax.swing.ToolTipManager;

public class GrafikTTV {

    // ------------------------------------------------------------------ pengaturan
    /** jumlah hari dalam satu lembar (sesuai formulir : 7 hari) */
    public static final int HARI_PER_LEMBAR = 7;
    /** jam mulai kolom Pagi, Siang, Sore, Malam */
    public static final int[] SHIFT_MULAI_JAM = {5, 11, 17, 23};
    public static final String[] SHIFT_HURUF = {"P", "S", "S", "M"};
    public static final String[] SHIFT_NAMA = {"Pagi", "Siang", "Sore", "Malam"};
    /** skala grafik pada formulir */
    public static final double NADI_MIN = 40, NADI_MAX = 160, SUHU_MIN = 35, SUHU_MAX = 41;
    /** baris isian di bawah grafik : {label, jenis, jumlah baris}. jenis 0=respirasi 1=sistolik 2=diastolik 3=SpO2 9=kosong */
    static final Object[][] BARIS = {
        {"Respirasi (x/menit)", 0, 1},
        {"Tensi Sistolik (mmHg)", 1, 1},
        {"Tensi Diastolik (mmHg)", 2, 1},
        {"SpO2 (%)", 3, 1},
        {"Oral (cc)", 9, 2},
        {"Parenteral (cc)", 9, 2},
        {"Injeksi (cc)", 9, 2}
    };
    /** blok besar paling bawah (satu kotak per hari) */
    static final String[] BLOK = {"Intake", "Output", "Balance Cairan"};
    static final String JUDUL = "GRAFIK TANDA VITAL";

    // ------------------------------------------------------------------ ukuran lembar (A4 pada 96 dpi)
    public static final int LEBAR = 794, TINGGI = 1123;
    static final int ML = 30, MR = 30, MT = 24;
    static final int LABW = 112, NADIW = 48, KOL = HARI_PER_LEMBAR * 4;
    static final double CELLW = (LEBAR - ML - MR - LABW) / (double) KOL;
    static final int TOP = 172, H_HDR = 16, H_ROW = 18, BAND = 6, ROW_BAND = 5, H_DATA = 16, H_BLOK = 38;

    // ------------------------------------------------------------------ geometri report Jasper (report/rptGrafikTTV.jrxml)
    // Jasper hanya menerima koordinat bulat (satuan point = 1/72 inci), sehingga report memakai geometri sendiri.
    // Garis, kotak dan tulisan formulir ada di jrxml (bisa diubah di Jaspersoft Studio / iReport). Titik, garis Nadi/Suhu dan
    // angka di luar skala berupa gambar transparan dari renderLapisanData() yang ditempatkan tepat di atas kotak grafik.
    public static final int RP_LEBAR = 555, RP_LABW = 84, RP_NADIW = 36;
    public static final int RP_YH1 = 98, RP_H_HDR = 12, RP_H_ROW = 13, RP_H_DATA = 12, RP_H_BLOK = 28;
    /** ketajaman gambar lapisan data : piksel per point (3 = 216 dpi) */
    public static final int RP_SKALA = 3;

    /** batas x (point) tiap kolom P/S/S/M pada report : KOL + 1 nilai, dibulatkan ke bilangan bulat */
    public static int[] rpBatasKolom() {
        int[] b = new int[KOL + 1];
        for (int c = 0; c <= KOL; c++) {
            b[c] = RP_LABW + (int) Math.floor(c * (RP_LEBAR - RP_LABW) / (double) KOL + 0.5);
        }
        return b;
    }

    /** y atas area grafik pada report (point) */
    public static int rpYG() {
        return RP_YH1 + 3 * RP_H_HDR;
    }

    /** y bawah area grafik pada report (point) */
    public static int rpYGE() {
        return rpYG() + BAND * ROW_BAND * RP_H_ROW;
    }

    private static final Color MERAH = new Color(0xD0, 0x1F, 0x1F);
    private static final Color BIRU = new Color(0x1F, 0x3F, 0xC8);
    private static final Color GARIS_TIPIS = new Color(0x8C, 0x8C, 0x8C);
    private static final Color GARIS_TEBAL = new Color(0x22, 0x22, 0x22);
    private static final DateTimeFormatter FMT_TGL = DateTimeFormatter.ofPattern("dd/MM/yy");
    private static final DateTimeFormatter FMT_TGL_LENGKAP = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FMT_JAM = DateTimeFormatter.ofPattern("HH:mm");

    // ------------------------------------------------------------------ model data
    /** satu kali pemeriksaan. Nilai null = tidak diisi. */
    public static class Titik {
        public LocalDateTime waktu;
        public Double suhu, nadi, resp, spo2;
        public Integer sistole, diastole;
        /** diisi oleh Data.hitungAwal() : tanggal kolom, nomor kolom shift (0..3) dan posisi dalam kolom (0..1) */
        public LocalDate tglKol;
        public int sh;
        public double fr;
    }

    public static class Info {
        public String noRawat = "", noRM = "", nama = "", umur = "", dokter = "", kelas = "", kamar = "";
        public String namars = "", alamatrs = "", kontakrs = "";
        public LocalDate tglMasuk, tglKeluar;
        public Image logo;
    }

    public static class Data {
        public Info info = new Info();
        public final List<Titik> titik = new ArrayList<Titik>();
        /** tanggal "Hari ke 1" pada lembar pertama */
        public LocalDate tglAwal = LocalDate.now();

        public boolean kosong() {
            return titik.isEmpty();
        }

        /** tanggal kolom (setelah aturan Malam 00.00-04.59 masuk hari sebelumnya) dari data terakhir */
        public LocalDate tglTerakhir() {
            LocalDate t = null;
            for (Titik x : titik) {
                LocalDate k = x.tglKol != null ? x.tglKol : tglKolom(x);
                if (t == null || k.isAfter(t)) {
                    t = k;
                }
            }
            return t == null ? tglAwal : t;
        }

        public int jumlahLembar() {
            long hari = ChronoUnit.DAYS.between(tglAwal, tglTerakhir());
            if (hari < 0) {
                hari = 0;
            }
            return (int) (hari / HARI_PER_LEMBAR) + 1;
        }

        /**
         * Tentukan kolom tiap pemeriksaan dan tanggal "Hari ke 1".
         * Hari ke 1 = tanggal masuk. Pemeriksaan dini hari pada hari masuk (00.00-04.59, secara jam masuk Malam hari sebelumnya)
         * atau yang tercatat sebelum tanggal masuk dimasukkan ke kolom Pagi hari ke 1 supaya lembar tidak dimulai sehari lebih awal.
         */
        public void hitungAwal() {
            LocalDate a = info.tglMasuk;
            for (Titik x : titik) {
                x.tglKol = tglKolom(x);
                x.sh = shift(x.waktu);
                x.fr = pecahan(x);
                if (info.tglMasuk != null && x.tglKol.isBefore(info.tglMasuk)) {
                    x.tglKol = info.tglMasuk;
                    x.sh = 0;
                    x.fr = 0;
                }
                if (a == null || x.tglKol.isBefore(a)) {
                    a = x.tglKol;
                }
            }
            tglAwal = a == null ? LocalDate.now() : a;
        }
    }

    public static Data kosong() {
        Data d = new Data();
        d.tglAwal = LocalDate.now();
        return d;
    }

    // ------------------------------------------------------------------ penempatan kolom
    /** 0 Pagi, 1 Siang, 2 Sore, 3 Malam */
    static int shift(LocalDateTime w) {
        int h = w.getHour();
        if (h < SHIFT_MULAI_JAM[0]) {
            return 3;
        }
        for (int i = SHIFT_MULAI_JAM.length - 1; i >= 0; i--) {
            if (h >= SHIFT_MULAI_JAM[i]) {
                return i;
            }
        }
        return 3;
    }

    static LocalDate tglKolom(Titik t) {
        LocalDate k = t.waktu.toLocalDate();
        return t.waktu.getHour() < SHIFT_MULAI_JAM[0] ? k.minusDays(1) : k;
    }

    /** posisi dalam kolom 0..1 menurut jam */
    static double pecahan(Titik t) {
        int s = shift(t.waktu);
        int menit = t.waktu.getHour() * 60 + t.waktu.getMinute();
        int mulai = SHIFT_MULAI_JAM[s] * 60;
        int lama = menit - mulai;
        if (lama < 0) {
            lama += 24 * 60;
        }
        int panjang = ((s + 1 < SHIFT_MULAI_JAM.length ? SHIFT_MULAI_JAM[s + 1] : SHIFT_MULAI_JAM[0] + 24) - SHIFT_MULAI_JAM[s]) * 60;
        double f = lama / (double) panjang;
        return Math.max(0, Math.min(0.999, f));
    }

    /** nomor kolom 0..27 pada lembar tersebut, atau -1 bila bukan lembar ini */
    static int kolom(Data d, Titik t, int lembar) {
        long hari = ChronoUnit.DAYS.between(d.tglAwal, t.tglKol) - (long) lembar * HARI_PER_LEMBAR;
        if (hari < 0 || hari >= HARI_PER_LEMBAR) {
            return -1;
        }
        return (int) hari * 4 + t.sh;
    }

    // ------------------------------------------------------------------ baca angka
    private static final Pattern POLA_ANGKA = Pattern.compile("-?\\d+(\\.\\d+)?");
    private static final Pattern POLA_TENSI = Pattern.compile("(\\d{2,3})\\s*[/\\\\-]\\s*(\\d{2,3})");
    private static final Pattern POLA_SATU = Pattern.compile("(\\d{2,3})");

    static Double angka(String s) {
        if (s == null) {
            return null;
        }
        s = s.trim().replace(',', '.');
        if (s.isEmpty()) {
            return null;
        }
        Matcher m = POLA_ANGKA.matcher(s);
        if (!m.find()) {
            return null;
        }
        try {
            double v = Double.parseDouble(m.group());
            return v > 0 ? Double.valueOf(v) : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /** {sistole, diastole} ; elemen null bila tidak terbaca */
    static Integer[] tensi(String s) {
        Integer[] r = new Integer[]{null, null};
        if (s == null) {
            return r;
        }
        Matcher m = POLA_TENSI.matcher(s);
        if (m.find()) {
            r[0] = Integer.valueOf(m.group(1));
            r[1] = Integer.valueOf(m.group(2));
            return r;
        }
        m = POLA_SATU.matcher(s);
        if (m.find()) {
            r[0] = Integer.valueOf(m.group(1));
        }
        return r;
    }

    // ------------------------------------------------------------------ muat dari database
    /** Muat identitas + seluruh pemeriksaan ranap milik satu No.Rawat. Tidak pernah melempar exception. */
    public static Data muat(Connection k, String noRawat) {
        Data d = new Data();
        d.info.noRawat = noRawat == null ? "" : noRawat.trim();
        if (k == null || d.info.noRawat.isEmpty()) {
            d.hitungAwal();
            return d;
        }
        muatPasien(k, d.info);
        muatKamar(k, d.info);
        muatRS(k, d.info);
        muatPemeriksaan(k, d);
        muatObservasi(k, d);
        java.util.Collections.sort(d.titik, new java.util.Comparator<Titik>() {
            @Override
            public int compare(Titik a, Titik b) {
                return a.waktu.compareTo(b.waktu);
            }
        });
        d.hitungAwal();
        return d;
    }

    private static void muatPasien(Connection k, Info f) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = k.prepareStatement("select reg_periksa.no_rkm_medis,pasien.nm_pasien,reg_periksa.umurdaftar,reg_periksa.sttsumur,"
                    + "reg_periksa.tgl_registrasi,dokter.nm_dokter from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                    + "inner join dokter on reg_periksa.kd_dokter=dokter.kd_dokter where reg_periksa.no_rawat=?");
            ps.setString(1, f.noRawat);
            rs = ps.executeQuery();
            if (rs.next()) {
                f.noRM = nn(rs.getString(1));
                f.nama = nn(rs.getString(2));
                f.umur = (nn(rs.getString(3)) + " " + nn(rs.getString(4))).trim();
                f.dokter = nn(rs.getString(6));
                java.sql.Date tr = rs.getDate(5);
                if (tr != null) {
                    f.tglMasuk = tr.toLocalDate();
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi Grafik TTV (pasien) : " + e);
        } finally {
            tutup(rs, ps);
        }
        // dokter penanggung jawab rawat inap (bila ada) menggantikan dokter registrasi
        try {
            ps = k.prepareStatement("select dokter.nm_dokter from dpjp_ranap inner join dokter on dpjp_ranap.kd_dokter=dokter.kd_dokter "
                    + "where dpjp_ranap.no_rawat=? order by dokter.nm_dokter");
            ps.setString(1, f.noRawat);
            rs = ps.executeQuery();
            StringBuilder sb = new StringBuilder();
            while (rs.next()) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nn(rs.getString(1)));
            }
            if (sb.length() > 0) {
                f.dokter = sb.toString();
            }
        } catch (Exception e) {
            System.out.println("Notifikasi Grafik TTV (dpjp) : " + e);
        } finally {
            tutup(rs, ps);
        }
    }

    private static void muatKamar(Connection k, Info f) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = k.prepareStatement("select kamar_inap.tgl_masuk,kamar_inap.tgl_keluar,kamar_inap.kd_kamar,kamar.kelas,bangsal.nm_bangsal "
                    + "from kamar_inap inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "
                    + "inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal where kamar_inap.no_rawat=? "
                    + "order by kamar_inap.tgl_masuk,kamar_inap.jam_masuk");
            ps.setString(1, f.noRawat);
            rs = ps.executeQuery();
            boolean pertama = true;
            java.sql.Date keluar = null;
            while (rs.next()) {
                if (pertama) {
                    java.sql.Date m = rs.getDate(1);
                    if (m != null) {
                        f.tglMasuk = m.toLocalDate();
                    }
                    pertama = false;
                }
                keluar = rs.getDate(2);
                f.kelas = nn(rs.getString(4));
                f.kamar = (nn(rs.getString(5)) + " / " + nn(rs.getString(3))).trim();
            }
            f.tglKeluar = keluar == null ? null : keluar.toLocalDate();
        } catch (Exception e) {
            System.out.println("Notifikasi Grafik TTV (kamar) : " + e);
        } finally {
            tutup(rs, ps);
        }
    }

    private static void muatRS(Connection k, Info f) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            for (int pass = 0; pass < 2; pass++) {
                ps = k.prepareStatement("select nama_instansi,alamat_instansi,kabupaten,propinsi,kontak,logo from setting"
                        + (pass == 0 ? " where aktifkan='Yes'" : "") + " limit 1");
                rs = ps.executeQuery();
                if (rs.next()) {
                    f.namars = nn(rs.getString(1));
                    f.alamatrs = (nn(rs.getString(2)) + ", " + nn(rs.getString(3)) + ", " + nn(rs.getString(4))).replaceAll("(, )+$", "").replaceAll("^(, )+", "");
                    f.kontakrs = nn(rs.getString(5));
                    try {
                        byte[] b = rs.getBytes(6);
                        if (b != null && b.length > 0) {
                            f.logo = ImageIO.read(new ByteArrayInputStream(b));
                        }
                    } catch (Exception e) {
                        f.logo = null;
                    }
                    return;
                }
                tutup(rs, ps);
                rs = null;
                ps = null;
            }
        } catch (Exception e) {
            System.out.println("Notifikasi Grafik TTV (setting) : " + e);
        } finally {
            tutup(rs, ps);
        }
    }

    private static void muatPemeriksaan(Connection k, Data d) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = k.prepareStatement("select tgl_perawatan,jam_rawat,suhu_tubuh,tensi,nadi,respirasi,spo2 from pemeriksaan_ranap "
                    + "where no_rawat=? order by tgl_perawatan,jam_rawat");
            ps.setString(1, d.info.noRawat);
            rs = ps.executeQuery();
            while (rs.next()) {
                java.sql.Date tg = rs.getDate(1);
                java.sql.Time jm = rs.getTime(2);
                if (tg == null || jm == null) {
                    continue;
                }
                Titik t = new Titik();
                t.waktu = LocalDateTime.of(tg.toLocalDate(), jm.toLocalTime());
                t.suhu = angka(rs.getString(3));
                Integer[] td = tensi(rs.getString(4));
                t.sistole = td[0];
                t.diastole = td[1];
                t.nadi = angka(rs.getString(5));
                t.resp = angka(rs.getString(6));
                t.spo2 = angka(rs.getString(7));
                if (t.suhu != null || t.sistole != null || t.nadi != null || t.resp != null || t.spo2 != null) {
                    d.titik.add(t);
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi Grafik TTV (pemeriksaan) : " + e);
        } finally {
            tutup(rs, ps);
        }
    }

    /** Nama tabel catatan observasi yang ikut menjadi titik grafik (kolom sama: suhu, td, hr, rr, spo2). */
    private static final String[] TABEL_OBSERVASI = {
        "catatan_observasi_ranap",
        "catatan_observasi_ranap_kebidanan",
        "catatan_observasi_ranap_postpartum"
    };

    /** Catatan Observasi Rawat Inap, Kebidanan dan Postpartum ikut menjadi titik grafik. Tidak pernah melempar exception. */
    private static void muatObservasi(Connection k, Data d) {
        for (String tabel : TABEL_OBSERVASI) {
            muatObservasiTabel(k, d, tabel);
        }
    }

    private static void muatObservasiTabel(Connection k, Data d, String tabel) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = k.prepareStatement("select tgl_perawatan,jam_rawat,suhu,td,hr,rr,spo2 from " + tabel + " "
                    + "where no_rawat=? order by tgl_perawatan,jam_rawat");
            ps.setString(1, d.info.noRawat);
            rs = ps.executeQuery();
            while (rs.next()) {
                java.sql.Date tg = rs.getDate(1);
                java.sql.Time jm = rs.getTime(2);
                if (tg == null || jm == null) {
                    continue;
                }
                LocalDateTime w = LocalDateTime.of(tg.toLocalDate(), jm.toLocalTime());
                Titik t = null;
                for (Titik x : d.titik) {
                    if (x.waktu.equals(w)) {
                        t = x;
                        break;
                    }
                }
                boolean baru = (t == null);
                if (baru) {
                    t = new Titik();
                    t.waktu = w;
                }
                if (t.suhu == null) {
                    t.suhu = angka(rs.getString(3));
                }
                Integer[] td = tensi(rs.getString(4));
                if (t.sistole == null) {
                    t.sistole = td[0];
                    t.diastole = td[1];
                }
                if (t.nadi == null) {
                    t.nadi = angka(rs.getString(5));
                }
                if (t.resp == null) {
                    t.resp = angka(rs.getString(6));
                }
                if (t.spo2 == null) {
                    t.spo2 = angka(rs.getString(7));
                }
                if (baru && (t.suhu != null || t.sistole != null || t.nadi != null || t.resp != null || t.spo2 != null)) {
                    d.titik.add(t);
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi Grafik TTV (" + tabel + ") : " + e);
        } finally {
            tutup(rs, ps);
        }
    }

    private static String nn(String s) {
        return s == null ? "" : s;
    }

    private static void tutup(ResultSet rs, PreparedStatement ps) {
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

    // ------------------------------------------------------------------ gambar lembar
    private static final Font F_KECIL = new Font("SansSerif", Font.PLAIN, 8);
    private static final Font F_KECIL_B = new Font("SansSerif", Font.BOLD, 8);
    private static final Font F_ISI = new Font("SansSerif", Font.PLAIN, 9);
    private static final Font F_ISI_B = new Font("SansSerif", Font.BOLD, 9);

    private static void teks(Graphics2D g, String s, double x, double y, Font f, Color c) {
        g.setFont(f);
        g.setColor(c);
        g.drawString(s, (float) x, (float) y);
    }

    private static void tengah(Graphics2D g, String s, double cx, double baris, Font f, Color c) {
        g.setFont(f);
        g.setColor(c);
        FontMetrics fm = g.getFontMetrics();
        g.drawString(s, (float) (cx - fm.stringWidth(s) / 2.0), (float) baris);
    }

    private static String pas(Graphics2D g, String s, double lebarMaks) {
        FontMetrics fm = g.getFontMetrics();
        if (fm.stringWidth(s) <= lebarMaks) {
            return s;
        }
        while (s.length() > 1 && fm.stringWidth(s + "..") > lebarMaks) {
            s = s.substring(0, s.length() - 1);
        }
        return s + "..";
    }

    private static void garis(Graphics2D g, double x1, double y1, double x2, double y2, Color c, float w) {
        g.setColor(c);
        g.setStroke(new BasicStroke(w));
        g.draw(new Line2D.Double(x1, y1, x2, y2));
    }

    private static void kotak(Graphics2D g, double x, double y, double w, double h, Color c, float lw) {
        g.setColor(c);
        g.setStroke(new BasicStroke(lw));
        g.draw(new java.awt.geom.Rectangle2D.Double(x, y, w, h));
    }

    static String fmt(Double v) {
        if (v == null) {
            return "";
        }
        if (Math.abs(v - Math.rint(v)) < 0.0001) {
            return String.valueOf((long) Math.rint(v));
        }
        return String.format(Locale.US, "%.1f", v).replace('.', ',');
    }

    static String fmtSuhu(Double v) {
        return v == null ? "" : String.format(Locale.US, "%.1f", v).replace('.', ',');
    }

    private static double yNadi(double v, double yG, double yGE) {
        double c = Math.max(NADI_MIN, Math.min(NADI_MAX, v));
        return yG + (NADI_MAX - c) / (NADI_MAX - NADI_MIN) * (yGE - yG);
    }

    private static double ySuhu(double v, double yG, double yGE) {
        double c = Math.max(SUHU_MIN, Math.min(SUHU_MAX, v));
        return yG + (SUHU_MAX - c) / (SUHU_MAX - SUHU_MIN) * (yGE - yG);
    }

    /**
     * Gambar satu lembar pada koordinat logis LEBAR x TINGGI. Graphics2D harus sudah diskala oleh pemanggil.
     * @param petunjuk true = tampilkan tulisan petunjuk pada layar bila belum ada data (tidak ikut tercetak)
     */
    public static void gambar(Graphics2D g, Data d, int lembar, boolean petunjuk) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, LEBAR, TINGGI);

        final int jml = d.jumlahLembar();
        if (lembar < 0) {
            lembar = 0;
        }
        if (lembar >= jml) {
            lembar = jml - 1;
        }
        final LocalDate awal = d.tglAwal.plusDays((long) lembar * HARI_PER_LEMBAR);

        kepala(g, d, lembar, jml);

        // ---- geometri tabel
        final double xG = ML + LABW;
        final double xR = xG + KOL * CELLW;
        final double yH1 = TOP, yH2 = yH1 + H_HDR, yH3 = yH2 + H_HDR, yG = yH3 + H_HDR;
        final double yGE = yG + BAND * ROW_BAND * H_ROW;
        int hData = 0;
        for (Object[] b : BARIS) {
            hData += ((Integer) b[2]).intValue() * H_DATA;
        }
        final double yDE = yGE + hData;
        final double yBE = yDE + BLOK.length * H_BLOK;

        // tanggal terakhir yang perlu dicetak pada baris tanggal
        LocalDate batas = batasTanggal(d);

        // ---- sel judul
        g.setStroke(new BasicStroke(0.8f));
        teks(g, "Tanggal/Bulan", ML + 3, yH1 + H_HDR - 4, F_KECIL, Color.BLACK);
        teks(g, "Hari ke", ML + 3, yH2 + H_HDR - 4, F_KECIL, Color.BLACK);
        tengah(g, "Nadi", ML + NADIW / 2.0, yH3 + H_HDR - 4, F_KECIL_B, Color.BLACK);
        tengah(g, "Suhu", ML + NADIW + (LABW - NADIW) / 2.0, yH3 + H_HDR - 4, F_KECIL_B, Color.BLACK);
        for (int h = 0; h < HARI_PER_LEMBAR; h++) {
            LocalDate tg = awal.plusDays(h);
            double x0 = xG + h * 4 * CELLW;
            if (!tg.isAfter(batas)) {
                tengah(g, tg.format(FMT_TGL), x0 + 2 * CELLW, yH1 + H_HDR - 4, F_KECIL, Color.BLACK);
                long hk = ChronoUnit.DAYS.between(d.tglAwal, tg) + 1;
                tengah(g, String.valueOf(hk), x0 + 2 * CELLW, yH2 + H_HDR - 4, F_KECIL_B, Color.BLACK);
            }
        }
        for (int c = 0; c < KOL; c++) {
            tengah(g, SHIFT_HURUF[c % 4], xG + (c + 0.5) * CELLW, yH3 + H_HDR - 4, F_KECIL, Color.BLACK);
        }

        // ---- garis datar grafik (kotak kecil)
        for (int r = 0; r <= BAND * ROW_BAND; r++) {
            double y = yG + r * H_ROW;
            boolean tebal = r % ROW_BAND == 0;
            garis(g, xG, y, xR, y, tebal ? GARIS_TEBAL : GARIS_TIPIS, tebal ? 0.9f : 0.5f);
        }
        // ---- sel Nadi / Suhu dan angka skala (angka berada tepat di bawah garis pita = nilai garis itu)
        for (int b = 0; b < BAND; b++) {
            double yb = yG + b * ROW_BAND * H_ROW;
            kotak(g, ML, yb, NADIW, ROW_BAND * H_ROW, GARIS_TEBAL, 0.9f);
            kotak(g, ML + NADIW, yb, LABW - NADIW, ROW_BAND * H_ROW, GARIS_TEBAL, 0.9f);
            // angka tiap pita ditulis di bagian atas kotak (sama seperti formulir kertas) : 160/41 ... 60/36
            int nadi = (int) NADI_MAX - b * 20;
            int suhu = (int) SUHU_MAX - b;
            tengah(g, String.valueOf(nadi), ML + NADIW / 2.0, yb + 12, F_ISI, Color.BLACK);
            tengah(g, String.valueOf(suhu), ML + NADIW + (LABW - NADIW) / 2.0, yb + 12, F_ISI, Color.BLACK);
        }
        // ---- garis datar baris isian
        double y = yGE;
        for (Object[] b : BARIS) {
            int n = ((Integer) b[2]).intValue();
            for (int i = 0; i < n; i++) {
                double yy = y + i * H_DATA;
                garis(g, ML, yy, xR, yy, i == 0 ? GARIS_TEBAL : GARIS_TIPIS, i == 0 ? 0.8f : 0.5f);
            }
            teks(g, (String) b[0], ML + 3, y + 11, F_KECIL, Color.BLACK);
            y += n * H_DATA;
        }
        garis(g, ML, yDE, xR, yDE, GARIS_TEBAL, 0.9f);
        // ---- blok bawah : satu kotak per hari
        for (int i = 0; i < BLOK.length; i++) {
            double yb = yDE + i * H_BLOK;
            kotak(g, ML, yb, LABW, H_BLOK, GARIS_TEBAL, 0.8f);
            teks(g, BLOK[i], ML + 3, yb + H_BLOK / 2.0 + 3, F_KECIL_B, Color.BLACK);
            for (int h = 0; h < HARI_PER_LEMBAR; h++) {
                kotak(g, xG + h * 4 * CELLW, yb, 4 * CELLW, H_BLOK, GARIS_TEBAL, 0.8f);
            }
        }
        // ---- garis tegak : kolom (tipis) dan hari (tebal)
        for (int c = 0; c <= KOL; c++) {
            double x = xG + c * CELLW;
            if (c % 4 == 0) {
                garis(g, x, yH1, x, yDE, GARIS_TEBAL, 1.0f);
            } else {
                garis(g, x, yH3, x, yDE, GARIS_TIPIS, 0.5f);
            }
        }
        garis(g, xG, yH2, xR, yH2, GARIS_TEBAL, 0.8f);
        garis(g, xG, yH1, xR, yH1, GARIS_TEBAL, 0.9f);
        garis(g, xG, yH3, xR, yH3, GARIS_TEBAL, 0.8f);
        kotak(g, ML, yH1, LABW, H_HDR, GARIS_TEBAL, 0.8f);
        kotak(g, ML, yH2, LABW, H_HDR, GARIS_TEBAL, 0.8f);
        kotak(g, ML, yH3, NADIW, H_HDR, GARIS_TEBAL, 0.8f);
        kotak(g, ML + NADIW, yH3, LABW - NADIW, H_HDR, GARIS_TEBAL, 0.8f);
        kotak(g, ML, yG, xR - ML, yDE - yG, GARIS_TEBAL, 1.2f);

        // ---- titik data dan garis penghubung Nadi/Suhu pada lembar ini
        double[] bx = new double[KOL + 1];
        for (int c = 0; c <= KOL; c++) {
            bx[c] = xG + c * CELLW;
        }
        seri(g, d, lembar, bx, yG, yGE, 1.0);
        Titik[] akhirKolom = akhirKolom(d, lembar);
        // angka pada baris isian (pemeriksaan terakhir pada kolom itu)
        double yb = yGE;
        for (Object[] b : BARIS) {
            int jenis = ((Integer) b[1]).intValue();
            if (jenis != 9) {
                for (int c = 0; c < KOL; c++) {
                    Titik t = akhirKolom[c];
                    if (t == null) {
                        continue;
                    }
                    String s = jenis == 0 ? fmt(t.resp) : jenis == 1 ? (t.sistole == null ? "" : String.valueOf(t.sistole))
                            : jenis == 2 ? (t.diastole == null ? "" : String.valueOf(t.diastole)) : fmt(t.spo2);
                    if (!s.isEmpty()) {
                        tengah(g, s, xG + (c + 0.5) * CELLW, yb + H_DATA - 5, F_KECIL, Color.BLACK);
                    }
                }
            }
            yb += ((Integer) b[2]).intValue() * H_DATA;
        }

        // ---- petunjuk pada layar bila belum ada data
        if (petunjuk && d.kosong()) {
            g.setComposite(AlphaComposite.SrcOver);
            String s = d.info.noRawat.isEmpty()
                    ? "Klik data pasien pada tabel (tab Data) untuk menampilkan grafik TTV"
                    : "Belum ada data TTV (suhu, tensi, nadi, respirasi, SpO2) pada pemeriksaan pasien ini";
            g.setFont(new Font("SansSerif", Font.BOLD, 12));
            FontMetrics fm = g.getFontMetrics();
            int w = fm.stringWidth(s) + 24;
            double cx = xG + (xR - xG) / 2.0, cy = yG + (yGE - yG) / 2.0;
            g.setColor(new Color(255, 255, 255, 225));
            g.fill(new RoundRectangle2D.Double(cx - w / 2.0, cy - 16, w, 32, 10, 10));
            g.setColor(new Color(0x80, 0x80, 0x80));
            g.setStroke(new BasicStroke(1f));
            g.draw(new RoundRectangle2D.Double(cx - w / 2.0, cy - 16, w, 32, 10, 10));
            tengah(g, s, cx, cy + 4, new Font("SansSerif", Font.BOLD, 12), new Color(0x55, 0x55, 0x55));
        }

        legenda(g, yBE + 14, lembar, jml);
    }

    /** pemeriksaan terakhir pada tiap kolom P/S/S/M lembar ini (null = kolom kosong) */
    static Titik[] akhirKolom(Data d, int lembar) {
        Titik[] a = new Titik[KOL];
        for (Titik t : d.titik) {
            int c = kolom(d, t, lembar);
            if (c >= 0) {
                a[c] = t;
            }
        }
        return a;
    }

    /** tanggal terakhir yang perlu dicetak pada baris tanggal */
    static LocalDate batasTanggal(Data d) {
        LocalDate batas = d.tglTerakhir();
        LocalDate akhirRawat = d.info.tglKeluar != null ? d.info.tglKeluar : LocalDate.now();
        if (akhirRawat.isAfter(batas)) {
            batas = akhirRawat;
        }
        return batas;
    }

    /**
     * Gambar garis penghubung, titik Nadi (merah), tanda Suhu (biru) dan angka di luar skala untuk satu lembar.
     * Dipakai bersama oleh tampilan layar (sk = 1, satuan piksel) dan lapisan data report Jasper (sk = 0,75, satuan point).
     * @param bx batas x tiap kolom (KOL + 1 nilai) ; yG, yGE = tepi atas dan bawah area grafik ; sk = faktor ukuran simbol dan huruf
     */
    private static void seri(Graphics2D g, Data d, int lembar, double[] bx, double yG, double yGE, double sk) {
        List<Titik> hal = new ArrayList<Titik>();
        for (Titik t : d.titik) {
            if (kolom(d, t, lembar) >= 0) {
                hal.add(t);
            }
        }
        Stroke tebalGaris = new BasicStroke((float) (1.3 * sk), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
        // garis penghubung
        Point2D.Double pn = null, ps = null;
        for (Titik t : hal) {
            int c = kolom(d, t, lembar);
            double x = bx[c] + (bx[c + 1] - bx[c]) * (0.14 + 0.72 * t.fr);
            if (t.nadi != null) {
                Point2D.Double p = new Point2D.Double(x, yNadi(t.nadi, yG, yGE));
                if (pn != null) {
                    g.setColor(new Color(MERAH.getRed(), MERAH.getGreen(), MERAH.getBlue(), 200));
                    g.setStroke(tebalGaris);
                    g.draw(new Line2D.Double(pn, p));
                }
                pn = p;
            }
            if (t.suhu != null) {
                Point2D.Double p = new Point2D.Double(x, ySuhu(t.suhu, yG, yGE));
                if (ps != null) {
                    g.setColor(new Color(BIRU.getRed(), BIRU.getGreen(), BIRU.getBlue(), 200));
                    g.setStroke(tebalGaris);
                    g.draw(new Line2D.Double(ps, p));
                }
                ps = p;
            }
        }
        // simbol
        final double r = 3 * sk;
        final Font fo = new Font("SansSerif", Font.BOLD, 7).deriveFont((float) (7 * sk));
        for (Titik t : hal) {
            int c = kolom(d, t, lembar);
            double x = bx[c] + (bx[c + 1] - bx[c]) * (0.14 + 0.72 * t.fr);
            if (t.nadi != null) {
                double yy = yNadi(t.nadi, yG, yGE);
                g.setColor(MERAH);
                g.fill(new java.awt.geom.Ellipse2D.Double(x - r, yy - r, 2 * r, 2 * r));
                if (t.nadi > NADI_MAX || t.nadi < NADI_MIN) {
                    // angka nilai di luar skala : Nadi di kiri titik, Suhu di kanan titik (supaya tidak bertumpuk)
                    g.setFont(fo);
                    teks(g, fmt(t.nadi), x - 4 * sk - g.getFontMetrics().stringWidth(fmt(t.nadi)), yy + (t.nadi > NADI_MAX ? 9 * sk : -2 * sk), fo, MERAH);
                }
            }
            if (t.suhu != null) {
                double yy = ySuhu(t.suhu, yG, yGE);
                g.setColor(BIRU);
                g.setStroke(new BasicStroke((float) (1.6 * sk), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.draw(new Line2D.Double(x - r, yy - r, x + r, yy + r));
                g.draw(new Line2D.Double(x - r, yy + r, x + r, yy - r));
                if (t.suhu > SUHU_MAX || t.suhu < SUHU_MIN) {
                    teks(g, fmtSuhu(t.suhu), x + 4 * sk, yy + (t.suhu > SUHU_MAX ? 9 * sk : -2 * sk), fo, BIRU);
                }
            }
        }
    }

    /** keterangan jam tiap kolom, mis. "P = Pagi (05.00-10.59)   S = Siang (...) ..." */
    public static String teksShift() {
        String sh = "";
        for (int i = 0; i < 4; i++) {
            sh += (i > 0 ? "   " : "") + SHIFT_HURUF[i] + " = " + SHIFT_NAMA[i] + " ("
                    + String.format("%02d.00", SHIFT_MULAI_JAM[i]) + "-" + String.format("%02d.59", (SHIFT_MULAI_JAM[(i + 1) % 4] + 23) % 24) + ")";
        }
        return sh;
    }

    /** keterangan skala di bawah grafik */
    public static String teksSkala() {
        return "Skala : Nadi 40-160 x/menit (1 kotak besar = 20, 1 kotak kecil = 4) ; Suhu 35-41 \u00b0C (1 kotak besar = 1 \u00b0C, 1 kotak kecil = 0,2 \u00b0C). "
                + "Nilai di luar skala digambar di tepi grafik disertai angkanya.";
    }

    private static void kepala(Graphics2D g, Data d, int lembar, int jml) {
        Info f = d.info;
        int x0 = ML;
        if (f.logo != null && f.logo.getHeight(null) > 0) {
            int lh = 52;
            int lw = (int) Math.round(f.logo.getWidth(null) * (lh / (double) f.logo.getHeight(null)));
            lw = Math.max(20, Math.min(lw, 110));
            g.drawImage(f.logo, ML, MT, lw, lh, null);
            x0 = ML + lw + 10;
        }
        double maksNama = 420 - (x0 - ML);
        g.setFont(new Font("SansSerif", Font.BOLD, 14));
        String nm = pas(g, f.namars.isEmpty() ? "" : f.namars.toUpperCase(), maksNama + 120);
        teks(g, nm, x0, MT + 16, new Font("SansSerif", Font.BOLD, 14), Color.BLACK);
        g.setFont(new Font("SansSerif", Font.PLAIN, 8));
        teks(g, pas(g, f.alamatrs, 400), x0, MT + 29, new Font("SansSerif", Font.PLAIN, 8), Color.DARK_GRAY);
        teks(g, pas(g, f.kontakrs, 400), x0, MT + 40, new Font("SansSerif", Font.PLAIN, 8), Color.DARK_GRAY);

        // judul formulir (tanpa nomor formulir)
        double bw = 214, bh = 26, bx = LEBAR - MR - bw, by = MT + 12;
        g.setColor(new Color(0xEC, 0xEC, 0xEC));
        g.fill(new RoundRectangle2D.Double(bx, by, bw, bh, 5, 5));
        g.setColor(new Color(0xB5, 0xB5, 0xB5));
        g.setStroke(new BasicStroke(1f));
        g.draw(new RoundRectangle2D.Double(bx, by, bw, bh, 5, 5));
        tengah(g, JUDUL, bx + bw / 2.0, by + 18, new Font("SansSerif", Font.BOLD, 13), new Color(0x33, 0x33, 0x33));

        // identitas pasien
        double y1 = 100, ly = 14;
        String[] kiri = {"Tgl. Masuk", "Dokter", "Kelas"};
        String[] vkiri = {f.tglMasuk == null ? "" : f.tglMasuk.format(FMT_TGL_LENGKAP), f.dokter, f.kelas};
        g.setFont(F_ISI_B);
        for (int i = 0; i < 3; i++) {
            teks(g, kiri[i], ML, y1 + i * ly, F_ISI, Color.BLACK);
            teks(g, ":", ML + 56, y1 + i * ly, F_ISI, Color.BLACK);
            g.setFont(F_ISI_B);
            teks(g, pas(g, vkiri[i], 200), ML + 63, y1 + i * ly, F_ISI_B, Color.BLACK);
        }
        teks(g, "Kamar", ML + 285, y1 + ly, F_ISI, Color.BLACK);
        teks(g, ":", ML + 322, y1 + ly, F_ISI, Color.BLACK);
        g.setFont(F_ISI_B);
        teks(g, pas(g, f.kamar, 150), ML + 329, y1 + ly, F_ISI_B, Color.BLACK);
        double xr = ML + 480;
        String[] kanan = {"Nama Pasien", "No. RM", "Umur"};
        String[] vkanan = {f.nama, f.noRM, f.umur};
        for (int i = 0; i < 3; i++) {
            teks(g, kanan[i], xr, y1 + i * ly, F_ISI, Color.BLACK);
            teks(g, ":", xr + 62, y1 + i * ly, F_ISI, Color.BLACK);
            g.setFont(F_ISI_B);
            teks(g, pas(g, vkanan[i], LEBAR - MR - (xr + 70)), xr + 69, y1 + i * ly, F_ISI_B, Color.BLACK);
        }
        // No.Rawat kecil di bawah identitas
        if (!f.noRawat.isEmpty()) {
            teks(g, "No.Rawat : " + f.noRawat, ML, y1 + 3 * ly + 6, new Font("SansSerif", Font.PLAIN, 7), Color.GRAY);
        }
    }

    private static void legenda(Graphics2D g, double y, int lembar, int jml) {
        double x = ML;
        // Nadi
        g.setColor(MERAH);
        g.fill(new java.awt.geom.Ellipse2D.Double(x, y - 7, 7, 7));
        teks(g, "Nadi (x/menit)", x + 11, y, F_KECIL, Color.BLACK);
        x += 82;
        g.setColor(BIRU);
        g.setStroke(new BasicStroke(1.6f));
        g.draw(new Line2D.Double(x, y - 7, x + 7, y));
        g.draw(new Line2D.Double(x, y, x + 7, y - 7));
        teks(g, "Suhu (\u00b0C)", x + 11, y, F_KECIL, Color.BLACK);
        x += 70;
        teks(g, teksShift(), x, y, F_KECIL, Color.BLACK);
        teks(g, teksSkala(), ML, y + 12, new Font("SansSerif", Font.PLAIN, 7), Color.DARK_GRAY);
        String ft = "Lembar " + (lembar + 1) + " / " + jml + "   |   Dicetak " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        g.setFont(new Font("SansSerif", Font.PLAIN, 7));
        FontMetrics fm = g.getFontMetrics();
        teks(g, ft, LEBAR - MR - fm.stringWidth(ft), y + 24, new Font("SansSerif", Font.PLAIN, 7), Color.GRAY);
    }

    // ------------------------------------------------------------------ keluaran gambar
    public static BufferedImage render(Data d, int lembar, int lebarPx) {
        double s = lebarPx / (double) LEBAR;
        int h = (int) Math.round(TINGGI * s);
        BufferedImage im = new BufferedImage(lebarPx, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = im.createGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, lebarPx, h);
        g.scale(s, s);
        gambar(g, d, lembar, false);
        g.dispose();
        return im;
    }

    // ------------------------------------------------------------------ bahan untuk report Jasper (report/rptGrafikTTV.jrxml)
    /**
     * Gambar transparan berisi garis, titik Nadi/Suhu dan angka di luar skala untuk satu lembar, persis seukuran kotak grafik
     * pada report (RP_LEBAR - RP_LABW) x (rpYGE - rpYG) point, dikali skalaPx piksel per point.
     */
    public static BufferedImage renderLapisanData(Data d, int lembar, int skalaPx) {
        int[] b = rpBatasKolom();
        double yGE = rpYGE() - rpYG();
        int w = (RP_LEBAR - RP_LABW) * skalaPx;
        int h = (int) Math.round(yGE * skalaPx);
        BufferedImage im = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = im.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g.scale(skalaPx, skalaPx);
        double[] bx = new double[KOL + 1];
        for (int c = 0; c <= KOL; c++) {
            bx[c] = b[c] - RP_LABW;
        }
        seri(g, d, lembar, bx, 0, yGE, 0.75);
        g.dispose();
        return im;
    }

    /** teks SQL untuk Valid.MyReportqry : satu baris per lembar (kolom "lembar" = 1, 2, 3 ...), satu lembar report per baris */
    public static String sqlLembar(Data d) {
        StringBuilder sb = new StringBuilder();
        int jml = d.jumlahLembar();
        for (int l = 1; l <= jml; l++) {
            sb.append(l > 1 ? " union all " : "").append("select '").append(l).append("' as lembar");
        }
        return sb.toString();
    }

    /**
     * Parameter report rptGrafikTTV.jasper (di luar parameter RS : namars, alamatrs, kotars, propinsirs, kontakrs, emailrs, logo
     * yang diisi pemanggil sesuai kebiasaan Khanza). Parameter "nilai" dan "gambar" berisi data semua lembar dengan kunci
     * "lembar|jenis|nomor", mis. "2|r0|13" = Respirasi kolom ke-13 pada lembar 2.
     */
    public static java.util.Map<String, Object> paramLaporan(Data d) {
        java.util.Map<String, Object> p = new java.util.HashMap<String, Object>();
        Info f = d.info;
        p.put("norawat", f.noRawat);
        p.put("norm", f.noRM);
        p.put("nmpasien", f.nama);
        p.put("umur", f.umur);
        p.put("dokter", f.dokter);
        p.put("kelas", f.kelas);
        p.put("kamar", f.kamar);
        p.put("tglmasuk", f.tglMasuk == null ? "" : f.tglMasuk.format(FMT_TGL_LENGKAP));
        final int jml = d.jumlahLembar();
        p.put("jumlah", String.valueOf(jml));
        p.put("ketshift", teksShift());
        p.put("ketskala", teksSkala());
        java.util.Map<String, String> nilai = new java.util.HashMap<String, String>();
        java.util.Map<String, Object> gambar = new java.util.HashMap<String, Object>();
        LocalDate batas = batasTanggal(d);
        for (int l = 0; l < jml; l++) {
            String k = String.valueOf(l + 1);
            LocalDate awal = d.tglAwal.plusDays((long) l * HARI_PER_LEMBAR);
            for (int h = 0; h < HARI_PER_LEMBAR; h++) {
                LocalDate tg = awal.plusDays(h);
                if (!tg.isAfter(batas)) {
                    nilai.put(k + "|t|" + h, tg.format(FMT_TGL));
                    nilai.put(k + "|h|" + h, String.valueOf(ChronoUnit.DAYS.between(d.tglAwal, tg) + 1));
                }
            }
            Titik[] ak = akhirKolom(d, l);
            for (int c = 0; c < KOL; c++) {
                Titik t = ak[c];
                if (t == null) {
                    continue;
                }
                String[] v = {fmt(t.resp), t.sistole == null ? "" : String.valueOf(t.sistole),
                    t.diastole == null ? "" : String.valueOf(t.diastole), fmt(t.spo2)};
                for (int j = 0; j < v.length; j++) {
                    if (!v[j].isEmpty()) {
                        nilai.put(k + "|r" + j + "|" + c, v[j]);
                    }
                }
            }
            gambar.put(k, renderLapisanData(d, l, RP_SKALA));
        }
        p.put("nilai", nilai);
        p.put("gambar", gambar);
        return p;
    }

    /** teks tooltip untuk titik (x,y) pada koordinat logis, null bila di luar kolom */
    static String tooltip(Data d, int lembar, double lx, double ly) {
        double xG = ML + LABW;
        int hData = 0;
        for (Object[] b : BARIS) {
            hData += ((Integer) b[2]).intValue() * H_DATA;
        }
        double yAwal = TOP, yAkhir = TOP + 3 * H_HDR + BAND * ROW_BAND * H_ROW + hData;
        if (lx < xG || lx >= xG + KOL * CELLW || ly < yAwal || ly >= yAkhir) {
            return null;
        }
        int c = (int) ((lx - xG) / CELLW);
        LocalDate tg = d.tglAwal.plusDays((long) lembar * HARI_PER_LEMBAR + c / 4);
        StringBuilder sb = new StringBuilder("<html><b>").append(tg.format(FMT_TGL_LENGKAP)).append(" - Hari ke ")
                .append(ChronoUnit.DAYS.between(d.tglAwal, tg) + 1).append(" - ").append(SHIFT_NAMA[c % 4]).append("</b>");
        int n = 0;
        for (Titik t : d.titik) {
            if (kolom(d, t, lembar) != c) {
                continue;
            }
            n++;
            sb.append("<br>").append(t.waktu.format(FMT_JAM)).append(" &nbsp;Suhu ").append(t.suhu == null ? "-" : fmtSuhu(t.suhu))
                    .append(" &nbsp;Nadi ").append(t.nadi == null ? "-" : fmt(t.nadi))
                    .append(" &nbsp;TD ").append(t.sistole == null ? "-" : t.sistole + "/" + (t.diastole == null ? "-" : t.diastole))
                    .append(" &nbsp;RR ").append(t.resp == null ? "-" : fmt(t.resp))
                    .append(" &nbsp;SpO2 ").append(t.spo2 == null ? "-" : fmt(t.spo2));
        }
        if (n == 0) {
            sb.append("<br><i>belum ada pemeriksaan</i>");
        }
        return sb.append("</html>").toString();
    }

    // ------------------------------------------------------------------ tampilan layar
    /** lembar grafik yang diskala mengikuti lebar jendela (minimal lebar asli, di bawah itu muncul scroll mendatar) */
    public static class PanelLembar extends JPanel implements Scrollable {
        private Data data = kosong();
        private int lembar = 0;

        public PanelLembar() {
            setBackground(Color.WHITE);
            ToolTipManager.sharedInstance().registerComponent(this);
        }

        public void setData(Data d, int lembar) {
            this.data = d == null ? kosong() : d;
            this.lembar = Math.max(0, Math.min(lembar, this.data.jumlahLembar() - 1));
            revalidate();
            repaint();
        }

        public int getLembar() {
            return lembar;
        }

        private double skala() {
            return Math.max(1, getWidth()) / (double) LEBAR;
        }

        @Override
        protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0.create();
            double s = skala();
            g.scale(s, s);
            gambar(g, data, lembar, true);
            g.dispose();
        }

        @Override
        public Dimension getPreferredSize() {
            int w = LEBAR;
            Container p = getParent();
            if (p instanceof JViewport) {
                w = Math.max(LEBAR, ((JViewport) p).getWidth());
            }
            return new Dimension(w, (int) Math.round(TINGGI * (w / (double) LEBAR)));
        }

        @Override
        public String getToolTipText(MouseEvent e) {
            double s = skala();
            return tooltip(data, lembar, e.getX() / s, e.getY() / s);
        }

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return new Dimension(LEBAR, 360);
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle r, int orientation, int direction) {
            return 24;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle r, int orientation, int direction) {
            return Math.max(40, (orientation == SwingConstants.VERTICAL ? r.height : r.width) - 24);
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            Container p = getParent();
            return p instanceof JViewport && ((JViewport) p).getWidth() >= LEBAR;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }

    /** panel isi tab "Grafik TTV" : tombol lembar sebelumnya/berikutnya, Cetak, Simpan Gambar, dan lembar grafik */
    public static class PanelGrafik extends JPanel {
        private final Connection koneksi;
        private final PanelLembar lembarPanel = new PanelLembar();
        private final JScrollPane scroll = new JScrollPane(lembarPanel);
        private final AbstractButton btnSebelum, btnBerikut, btnCetak, btnGambar;
        private final JLabel lblHalaman = new JLabel(" ");
        private Data data = kosong();
        private int lembar = 0;
        private String noRawatSekarang = "";
        private Runnable aksiCetak;

        public PanelGrafik(Connection koneksi, Supplier<AbstractButton> pabrik) {
            this.koneksi = koneksi;
            setLayout(new BorderLayout(1, 1));
            setOpaque(false);
            btnSebelum = pabrik.get();
            btnBerikut = pabrik.get();
            btnCetak = pabrik.get();
            btnGambar = pabrik.get();
            btnSebelum.setText("<  Sebelumnya");
            btnBerikut.setText("Berikutnya  >");
            btnCetak.setText("Cetak Grafik");
            btnGambar.setText("Simpan Gambar");
            btnSebelum.setName("BtnGrafikSebelum");
            btnBerikut.setName("BtnGrafikBerikut");
            btnCetak.setName("BtnGrafikCetak");
            btnGambar.setName("BtnGrafikGambar");
            btnSebelum.setToolTipText("Lembar sebelumnya (7 hari sebelumnya)");
            btnBerikut.setToolTipText("Lembar berikutnya (7 hari berikutnya)");
            btnCetak.setToolTipText("Cetak lembar Grafik Tanda Vital (kertas A4) - sama dengan tombol Cetak di bawah saat tab ini aktif");
            btnGambar.setToolTipText("Simpan lembar yang tampil sebagai gambar PNG");
            btnSebelum.setPreferredSize(new Dimension(105, 23));
            btnBerikut.setPreferredSize(new Dimension(105, 23));
            btnCetak.setPreferredSize(new Dimension(105, 23));
            btnGambar.setPreferredSize(new Dimension(115, 23));
            lblHalaman.setFont(new Font("Tahoma", Font.PLAIN, 11));
            lblHalaman.setPreferredSize(new Dimension(330, 23));
            lblHalaman.setHorizontalAlignment(SwingConstants.CENTER);
            JPanel bar = new JPanel(new FlowLayout(FlowLayout.CENTER, 4, 2));
            bar.setOpaque(false);
            bar.setPreferredSize(new Dimension(100, 29));
            bar.add(btnSebelum);
            bar.add(lblHalaman);
            bar.add(btnBerikut);
            bar.add(btnCetak);
            bar.add(btnGambar);
            scroll.setBorder(BorderFactory.createEmptyBorder());
            scroll.getVerticalScrollBar().setUnitIncrement(24);
            scroll.getHorizontalScrollBar().setUnitIncrement(24);
            add(bar, BorderLayout.PAGE_START);
            add(scroll, BorderLayout.CENTER);
            btnSebelum.addActionListener(new java.awt.event.ActionListener() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    setLembar(lembar - 1);
                }
            });
            btnBerikut.addActionListener(new java.awt.event.ActionListener() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    setLembar(lembar + 1);
                }
            });
            btnCetak.addActionListener(new java.awt.event.ActionListener() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    cetak();
                }
            });
            btnGambar.addActionListener(new java.awt.event.ActionListener() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    simpanGambar();
                }
            });
            tampilkan();
        }

        /** muat ulang data satu No.Rawat. Bila No.Rawat sama, lembar yang sedang dilihat dipertahankan. */
        public void muat(String noRawat) {
            String nr = noRawat == null ? "" : noRawat.trim();
            boolean sama = nr.equals(noRawatSekarang);
            data = nr.isEmpty() ? kosong() : GrafikTTV.muat(koneksi, nr);
            noRawatSekarang = nr;
            if (sama) {
                lembar = Math.max(0, Math.min(lembar, data.jumlahLembar() - 1));
            } else {
                lembar = data.jumlahLembar() - 1;   // buka pada lembar terakhir (data terbaru)
            }
            tampilkan();
        }

        public Data getData() {
            return data;
        }

        public int getLembar() {
            return lembar;
        }

        public PanelLembar getPanelLembar() {
            return lembarPanel;
        }

        public void setLembar(int l) {
            lembar = Math.max(0, Math.min(l, data.jumlahLembar() - 1));
            tampilkan();
        }

        private void tampilkan() {
            int jml = data.jumlahLembar();
            lembarPanel.setData(data, lembar);
            btnSebelum.setEnabled(lembar > 0);
            btnBerikut.setEnabled(lembar < jml - 1);
            btnCetak.setEnabled(!data.kosong());
            btnGambar.setEnabled(!data.kosong());
            if (data.info.noRawat.isEmpty()) {
                lblHalaman.setText("Pilih pasien pada tabel (tab Data)");
            } else {
                LocalDate a = data.tglAwal.plusDays((long) lembar * HARI_PER_LEMBAR);
                lblHalaman.setText("Lembar " + (lembar + 1) + " dari " + jml + "  (hari ke " + (lembar * HARI_PER_LEMBAR + 1) + " - "
                        + ((lembar + 1) * HARI_PER_LEMBAR) + " : " + a.format(FMT_TGL) + " s/d " + a.plusDays(HARI_PER_LEMBAR - 1).format(FMT_TGL) + ")");
            }
        }

        /** ganti cara mencetak (mis. memakai report Jasper). null = cetak langsung ke printer memakai dialog cetak sistem */
        public void setAksiCetak(Runnable aksi) {
            this.aksiCetak = aksi;
        }

        /** cetak (dipanggil juga oleh tombol Cetak di bagian bawah dialog) */
        public void cetak() {
            if (data.kosong()) {
                JOptionPane.showMessageDialog(this, "Maaf, belum ada data TTV pada pasien ini yang bisa dicetak...!!!!");
                return;
            }
            if (aksiCetak != null) {
                aksiCetak.run();
                return;
            }
            cetakLangsung();
        }

        /** cetak langsung ke printer (dialog cetak sistem, kertas A4) tanpa report Jasper */
        public void cetakLangsung() {
            if (data.kosong()) {
                JOptionPane.showMessageDialog(this, "Maaf, belum ada data TTV pada pasien ini yang bisa dicetak...!!!!");
                return;
            }
            GrafikTTV.cetak(this, data, lembar);
        }

        public void simpanGambar() {
            if (data.kosong()) {
                return;
            }
            JFileChooser fc = new JFileChooser();
            fc.setDialogTitle("Simpan Grafik TTV sebagai gambar");
            fc.setSelectedFile(new File("GrafikTTV_" + data.info.noRawat.replaceAll("[^0-9A-Za-z]", "") + "_lembar" + (lembar + 1) + ".png"));
            if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                File f = fc.getSelectedFile();
                if (!f.getName().toLowerCase().endsWith(".png")) {
                    f = new File(f.getPath() + ".png");
                }
                try {
                    ImageIO.write(render(data, lembar, LEBAR * 2), "png", f);
                    JOptionPane.showMessageDialog(this, "Gambar tersimpan : " + f.getAbsolutePath());
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Gagal menyimpan gambar : " + e);
                }
            }
        }
    }

    // ------------------------------------------------------------------ cetak (kertas A4)
    /** Printable untuk lembar dari..sampai (indeks lembar, inklusif). Satu halaman kertas per lembar. */
    static Printable buatPrintable(final Data d, final int dari, final int sampai) {
        return new Printable() {
            @Override
            public int print(Graphics g, PageFormat pf, int idx) throws PrinterException {
                if (idx > sampai - dari) {
                    return NO_SUCH_PAGE;
                }
                Graphics2D g2 = (Graphics2D) g.create();
                g2.translate(pf.getImageableX(), pf.getImageableY());
                double s = Math.min(pf.getImageableWidth() / LEBAR, pf.getImageableHeight() / TINGGI);
                g2.scale(s, s);
                g2.setClip(0, 0, LEBAR, TINGGI);
                gambar(g2, d, dari + idx, false);
                g2.dispose();
                return PAGE_EXISTS;
            }
        };
    }

    static PageFormat formatA4(PrinterJob job) {
        PageFormat pf = job.defaultPage();
        Paper p = new Paper();
        p.setSize(595.28, 841.89);
        p.setImageableArea(10, 10, 595.28 - 20, 841.89 - 20);
        pf.setPaper(p);
        pf.setOrientation(PageFormat.PORTRAIT);
        return pf;
    }

    /** Tampilkan dialog cetak sistem lalu cetak. Bila data lebih dari satu lembar, tanya semua lembar atau lembar yang tampil saja. */
    public static void cetak(Component induk, Data d, int lembarIni) {
        int n = d.jumlahLembar();
        int dari = 0, sampai = n - 1;
        if (n > 1) {
            int p = JOptionPane.showOptionDialog(induk,
                    "Data TTV pasien ini ada " + n + " lembar (1 lembar = " + HARI_PER_LEMBAR + " hari).\nYang mau dicetak ?",
                    "Cetak Grafik TTV", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null,
                    new Object[]{"Semua lembar", "Lembar yang tampil", "Batal"}, "Semua lembar");
            if (p == 1) {
                dari = lembarIni;
                sampai = lembarIni;
            } else if (p != 0) {
                return;
            }
        }
        try {
            PrinterJob job = PrinterJob.getPrinterJob();
            job.setJobName("Grafik TTV " + d.info.noRawat);
            job.setPrintable(buatPrintable(d, dari, sampai), formatA4(job));
            if (job.printDialog()) {
                job.print();
            }
        } catch (Exception e) {
            System.out.println("Notifikasi Grafik TTV (cetak) : " + e);
            JOptionPane.showMessageDialog(induk, "Gagal mencetak : " + e);
        }
    }

    // ------------------------------------------------------------------ riwayat pasien (HTML)
    /**
     * Baris HTML untuk riwayat perawatan : gambar tiap lembar (disimpan sebagai berkas PNG sementara dan dipanggil lewat file:).
     * Mengembalikan "" bila pasien belum punya data TTV.
     */
    public static String htmlRiwayat(Connection k, String noRawat) {
        try {
            Data d = muat(k, noRawat);
            if (d.kosong()) {
                return "";
            }
            int n = d.jumlahLembar();
            StringBuilder sb = new StringBuilder();
            int lebarTampil = 720;
            int tinggiTampil = (int) Math.round(TINGGI * (lebarTampil / (double) LEBAR));
            String bersih = noRawat.replaceAll("[^0-9A-Za-z]", "");
            for (int i = 0; i < n; i++) {
                File f = File.createTempFile("grafikttv_" + bersih + "_" + (i + 1) + "_", ".png");
                f.deleteOnExit();
                ImageIO.write(render(d, i, 1190), "png", f);
                sb.append("<img width='").append(lebarTampil).append("' height='").append(tinggiTampil).append("' src='")
                        .append(f.toURI().toString()).append("'/><br>");
            }
            return sb.toString();
        } catch (Exception e) {
            System.out.println("Notifikasi Grafik TTV (riwayat) : " + e);
            return "";
        }
    }
}
