/*
 * Membaca nilai angka dari isian teks bebas untuk resource Satu Sehat
 */
package bridging;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author khanzasoft
 */
public class SatuSehatNilai {
    private static final Pattern POLAANGKA=Pattern.compile("\\d+(\\.\\d+)?");
    private static final Pattern POLARIBUAN=Pattern.compile("(?<![\\d.])\\d{1,3}(\\.\\d{3})+(?![\\d.])");

    //angka pertama, 98 % 3 lpm = 98, 20-24 = 20, kosong bila tidak ada angka
    public static String angka(String teks) {
        teks=teks.replace(",",".").trim();
        if(teks.startsWith(".")){
            teks="0"+teks;
        }
        Matcher cocok=POLAANGKA.matcher(teks);
        return cocok.find()?cocok.group().replaceAll("^0+(?=\\d)",""):"";
    }

    //untuk mL, gram dan /uL, titik 3 angka adalah pemisah ribuan, 150.000 = 150000
    public static String ribuan(String teks) {
        Matcher cocok=POLARIBUAN.matcher(teks.replace(",","."));
        return cocok.find()?cocok.group().replace(".","").replaceAll("^0+(?=\\d)",""):angka(teks);
    }

    public static String bulat(String teks) {
        return angka(teks).replaceAll("\\..*$","");
    }

    //sistole dan diastole harus ada dua-duanya
    public static boolean tensi(String teks) {
        String[] bagian=teks.split("/");
        return (bagian.length>1)&&(!bulat(bagian[0]).equals(""))&&(!bulat(bagian[1]).equals(""));
    }

    //total GCS 3 sampai 15, 4,5,6 atau E4V5M6 = 15, kosong bila tidak terbaca
    public static String gcs(String teks) {
        String angka=teks.replaceAll("[^0-9]","");
        if(angka.matches("[1-4][1-5][1-6]")){
            return ""+((angka.charAt(0)-'0')+(angka.charAt(1)-'0')+(angka.charAt(2)-'0'));
        }
        if(teks.trim().matches("0?[3-9]|1[0-5]")){
            return ""+Integer.parseInt(teks.trim());
        }
        for(String bagian:teks.split("[^0-9]+")){
            if(bagian.matches("1[0-5]")){
                return bagian;
            }
        }
        return "";
    }
}
