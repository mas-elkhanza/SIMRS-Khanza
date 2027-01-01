/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package bridging;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.koneksiDB;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPatch;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.StringEntity;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.util.EntityUtils;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;

/**
 *
 * @author perpustakaan
 */
public class ApiSatuSehatRujukan {
    //token dan ID dipakai bersama semua form rujukan supaya permintaan ke server tidak berulang
    private static final ApiSatuSehat api=new ApiSatuSehat();
    private static final Map<String,String> cacheID=new ConcurrentHashMap<>();
    private static String token="";
    private final ObjectMapper mapper=new ObjectMapper();
    private String link="",pesan="";
    private int kode=0;
    private boolean terputus=false;
    private volatile boolean catat=true;

    public ApiSatuSehatRujukan(){
        try {
            link=koneksiDB.URLFHIRSATUSEHAT();
            //permintaan yang menggantung dihentikan supaya form tidak terus menunggu
            HttpConnectionParams.setConnectionTimeout(((HttpComponentsClientHttpRequestFactory)api.getRest().getRequestFactory()).getHttpClient().getParams(),30000);
            HttpConnectionParams.setSoTimeout(((HttpComponentsClientHttpRequestFactory)api.getRest().getRequestFactory()).getHttpClient().getParams(),90000);
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }
    }

    public JsonNode get(String alamat) {
        return kirim(new HttpGet(link+alamat),"");
    }

    public JsonNode post(String alamat,String json) {
        return kirim(new HttpPost(link+alamat),json);
    }

    public JsonNode patch(String alamat,String json) {
        return kirim(new HttpPatch(link+alamat),json);
    }

    //hasil null berarti gagal, alasannya diambil dari getPesan()
    private JsonNode kirim(HttpUriRequest permintaan,String json) {
        JsonNode root=null;
        String isi="";
        kode=0;
        pesan="";
        terputus=false;
        long mulai;
        String kunci=getToken();
        if(kunci.equals("")){
            pesan="Token Satu Sehat gagal diambil, silahkan cek koneksi dan pengaturan Satu Sehat";
            return null;
        }
        mulai=System.currentTimeMillis();
        try {
            permintaan.setHeader("Authorization","Bearer "+kunci);
            permintaan.setHeader("Accept","application/json");
            if(!json.equals("")){
                permintaan.setHeader("Content-Type",(permintaan.getMethod().equals("PATCH")?"application/json-patch+json":"application/json"));
                ((HttpEntityEnclosingRequestBase)permintaan).setEntity(new StringEntity(json,StandardCharsets.UTF_8));
            }
            if(catat==true){
                System.out.println("URL : "+permintaan.getMethod()+" "+permintaan.getURI());
                System.out.println("JSON : "+json);
            }
            HttpResponse respon=((HttpComponentsClientHttpRequestFactory)api.getRest().getRequestFactory()).getHttpClient().execute(permintaan);
            kode=respon.getStatusLine().getStatusCode();
            isi=(respon.getEntity()==null?"":EntityUtils.toString(respon.getEntity(),StandardCharsets.UTF_8));
            if(catat==true){
                System.out.println("Kode : "+kode);
                System.out.println("Respon : "+isi);
            }
            root=(isi.trim().equals("")?mapper.createObjectNode():mapper.readTree(isi));
            //penolakan bisa datang dengan kode 200/201 tetapi isinya OperationOutcome
            if((kode<200)||(kode>299)||(!getPenolakan(root).equals(""))){
                pesan=getPenolakan(root);
                if(pesan.equals("")){
                    pesan=(kode==429?"Permintaan ke Satu Sehat terlalu sering, silahkan ulangi beberapa saat lagi":"Permintaan ditolak server Satu Sehat dengan kode "+kode);
                }
                root=null;
            }
        } catch (Exception e) {
            root=null;
            System.out.println("Notifikasi : "+e);
            terputus=(!e.toString().contains("UnknownHostException"))&&(!e.toString().contains("ConnectException"))&&(!e.toString().contains("ConnectTimeout"));
            pesan=(terputus==false?"Koneksi ke server Satu Sehat terputus":"Respon dari server Satu Sehat tidak bisa dibaca");
            if(isi.equals("")){
                isi=e.toString();
            }
        } finally {
            permintaan.abort();
        }
        if((catat==true)||(root==null)){
            BridgingLogAPI.catat("Satu Sehat",permintaan.getMethod(),permintaan.getURI().toString(),String.valueOf(kode),(root!=null),mulai,json,isi);
        }
        return root;
    }

    private String getPenolakan(JsonNode root) {
        if(root.path("resourceType").asText().equals("OperationOutcome")){
            for(JsonNode list:root.path("issue")){
                if(list.path("severity").asText().equals("error")||list.path("severity").asText().equals("fatal")){
                    if(!list.path("diagnostics").asText().equals("")){
                        return list.path("diagnostics").asText();
                    }
                    return (list.path("details").path("text").asText().equals("")?"Ditolak server Satu Sehat tanpa keterangan":list.path("details").path("text").asText());
                }
            }
        }
        return "";
    }

    private static String getToken() {
        synchronized (api) {
            long mulai=System.currentTimeMillis();
            String baru=api.TokenSatuSehat();
            if((baru==null)||baru.equals("")){
                BridgingLogAPI.catat("Satu Sehat","POST",koneksiDB.URLAUTHSATUSEHAT()+"/accesstoken","0",false,mulai,"","Token gagal diambil");
                return "";
            }
            if(!baru.equals(token)){
                token=baru;
                BridgingLogAPI.catat("Satu Sehat","POST",koneksiDB.URLAUTHSATUSEHAT()+"/accesstoken","200",true,mulai,"","Token baru diterima");
            }
            return token;
        }
    }

    //pembaruan otomatis tiap menit tidak dicatat supaya log API tidak penuh, yang gagal tetap dicatat
    public void setCatat(boolean catat) {
        this.catat=catat;
    }

    public String getPesan() {
        return pesan;
    }

    //permintaan sudah dikirim tetapi responnya tidak diterima, misalnya koneksi terputus di tengah jalan
    public boolean isTerputus() {
        return terputus;
    }

    public String tampilIDPasien(String nik) {
        return tampilID("Patient",nik);
    }

    public String tampilIDPraktisi(String nik) {
        return tampilID("Practitioner",nik);
    }

    private String tampilID(String resource,String nik) {
        if((nik==null)||(nik.trim().length()!=16)){
            return "";
        }
        String id=cacheID.get(resource+nik.trim());
        if(id!=null){
            return id;
        }
        id="";
        try {
            JsonNode root=get("/"+resource+"?identifier="+URLEncoder.encode("https://fhir.kemkes.go.id/id/nik|"+nik.trim(),"UTF-8"));
            if(root!=null){
                for(JsonNode list:root.path("entry")){
                    id=list.path("resource").path("id").asText();
                }
                if(!id.equals("")){
                    cacheID.put(resource+nik.trim(),id);
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }
        return id;
    }
}
