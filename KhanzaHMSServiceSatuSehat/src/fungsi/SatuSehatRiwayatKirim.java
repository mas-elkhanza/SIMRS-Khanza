/*
 * Mengingat isi terakhir yang diterima Satu Sehat supaya update hanya dikirim bila datanya berubah
 */
package fungsi;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author khanzasoft
 */
public class SatuSehatRiwayatKirim {
    private static final int BATAS=100000;
    private static final Map<String,Long> RIWAYAT=Collections.synchronizedMap(new LinkedHashMap<String,Long>(1024,0.75f,true){
        @Override
        protected boolean removeEldestEntry(Map.Entry<String,Long> terlama) {
            return size()>BATAS;
        }
    });

    private static final Pattern RUJUKANKOSONG=Pattern.compile("\"reference\"\\s*:\\s*\"(\\w+)/\"");

    //NIK yang tidak ditemukan membuat rujukan kosong, tidak perlu dikirim karena pasti ditolak
    public static void cekRujukan(String json) throws Exception {
        Matcher cocok=RUJUKANKOSONG.matcher(json);
        if(cocok.find()){
            throw new Exception("ID "+cocok.group(1)+" kosong, data tidak dikirim");
        }
    }

    //isi tanpa id, supaya isi saat kirim pertama dan saat update bisa dibandingkan
    private static String tanpaID(String json) {
        return json.replaceFirst("(\\{\\s*\"resourceType\" ?: ?\"\\w+\"\\s*,)\\s*\"id\" ?: ?\"[^\"]*\"\\s*,","$1");
    }

    private static Long sidik(String json) throws Exception {
        return ByteBuffer.wrap(MessageDigest.getInstance("MD5").digest(tanpaID(json).getBytes(StandardCharsets.UTF_8))).getLong();
    }

    public static String denganID(String json,String id) {
        return tanpaID(json).replaceFirst("(\\{\\s*\"resourceType\" ?: ?\"\\w+\"\\s*,)","$1\"id\": \""+id+"\",");
    }

    //kunci berisi resource/id, misalnya Observation/123
    public static boolean berubah(String kunci,String json) throws Exception {
        return !sidik(json).equals(RIWAYAT.get(kunci));
    }

    public static void catat(String kunci,String json) throws Exception {
        RIWAYAT.put(kunci,sidik(json));
    }
}
