package bridging;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.koneksiDB;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.zip.GZIPInputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.security.crypto.codec.Base64;
import org.springframework.web.client.DefaultResponseErrorHandler;
import org.springframework.web.client.RestTemplate;

public class ApiBPJSSisrute {
    private String Key,Consid;
    private String salt;
    private String generateHmacSHA256Signature;
    private byte[] hmacData;
    private Mac mac;
    private long millis;
    private SSLContext sslContext;
    private SSLSocketFactory sslFactory;
    private SecretKeySpec secretKey;
    private Scheme scheme;
    private HttpComponentsClientHttpRequestFactory factory;
    private RestTemplate rest;
    private ApiBPJSAesKeySpec mykey;
    private final ObjectMapper mapper=new ObjectMapper();
    private String sistem="BPJS";

    public ApiBPJSSisrute(){
        try {
            Key = koneksiDB.SECRETKEYAPIBPJSRUJUKANSISRUTE();
            Consid = koneksiDB.CONSIDAPIBPJSRUJUKANSISRUTE();
        } catch (Exception ex) {
            System.out.println("Notifikasi : "+ex);
        }
    }

    //rujukan FKTP memakai secret key dan cons id PCare
    public ApiBPJSSisrute(String secretkey,String consid){
        Key = secretkey;
        Consid = consid;
        sistem="PCare";
    }

    public String getHmac(String utc) {
        salt = Consid +"&"+utc;
	generateHmacSHA256Signature = null;
	try {
	    generateHmacSHA256Signature = generateHmacSHA256Signature(salt,Key);
	} catch (GeneralSecurityException e) {
	    // TODO Auto-generated catch block
            System.out.println("Error Signature : "+e);
	    e.printStackTrace();
	}
	return generateHmacSHA256Signature;
    }

    public String generateHmacSHA256Signature(String data, String key)throws GeneralSecurityException {
        hmacData = null;
	try {
            secretKey = new SecretKeySpec(key.getBytes("UTF-8"),"HmacSHA256");
	    mac = Mac.getInstance("HmacSHA256");
	    mac.init(secretKey);
	    hmacData = mac.doFinal(data.getBytes("UTF-8"));
	    return new String(Base64.encode(hmacData), "UTF-8");
	} catch (UnsupportedEncodingException e) {
            System.out.println("Error Generate HMac: e");
	    throw new GeneralSecurityException(e);
	}
    }

    public long GetUTCdatetimeAsString(){
        millis = System.currentTimeMillis();
        return millis/1000;
    }

    public String Decrypt(String data,String utc)throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidAlgorithmParameterException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException {
        mykey = ApiBPJSEnc.generateKey(Consid+Key+utc);
        data=ApiBPJSEnc.decrypt(data, mykey.getKey(), mykey.getIv());
        data=ApiBPJSLZString.decompressFromEncodedURIComponent(data);
        return data;
    }

    //koneksi dipakai ulang, sebelumnya setiap permintaan membuat HttpClient baru yang tidak pernah ditutup
    public synchronized RestTemplate getRest() throws NoSuchAlgorithmException, KeyManagementException {
        if(rest==null){
            sslContext = SSLContext.getInstance("SSL");
            TrustManager[] trustManagers= {
                new X509TrustManager() {
                    public X509Certificate[] getAcceptedIssuers() {return null;}
                    public void checkServerTrusted(X509Certificate[] arg0, String arg1)throws CertificateException {}
                    public void checkClientTrusted(X509Certificate[] arg0, String arg1)throws CertificateException {}
                }
            };
            sslContext.init(null,trustManagers , new SecureRandom());
            sslFactory=new SSLSocketFactory(sslContext,SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
            scheme=new Scheme("https",443,sslFactory);
            //hapus rujukan mengirim data JSON, method DELETE bawaan tidak bisa membawa isi
            factory=new HttpComponentsClientHttpRequestFactory(){
                @Override
                protected HttpUriRequest createHttpUriRequest(HttpMethod httpMethod, URI uri) {
                    if(HttpMethod.DELETE==httpMethod){
                        return new BPJSRujukanKeluar.HttpEntityEnclosingDeleteRequest(uri);
                    }
                    return super.createHttpUriRequest(httpMethod, uri);
                }
            };
            factory.getHttpClient().getConnectionManager().getSchemeRegistry().register(scheme);
            factory.getHttpClient().getParams().setParameter("http.protocol.cookie-policy","ignoreCookies");
            rest=new RestTemplate(factory);
            //pesan penolakan dari BPJS ada di isi respon, jadi respon selain 200 tetap dibaca
            rest.setErrorHandler(new DefaultResponseErrorHandler(){
                @Override
                public boolean hasError(ClientHttpResponse respon) throws IOException {
                    return false;
                }
            });
        }
        return rest;
    }

    //semua permintaan dicatat ke monitoring API, isi respon dicatat setelah didekripsi
    public JsonNode kirim(HttpMethod method,String url,HttpEntity permintaan,String utc) throws Exception {
        long mulai=System.currentTimeMillis();
        String request=(permintaan.getBody()==null?"":permintaan.getBody().toString()),isi="",kode="0";
        boolean berhasil=false;
        try {
            byte[] respon=bacaRespon(getRest().exchange(url,method,permintaan,byte[].class).getBody());
            isi=new String(respon,"UTF-8");
            JsonNode root=mapper.readTree(respon);
            isi=root.toString();
            kode=root.path("metaData").path("code").asText();
            berhasil=kode.equals("200")||(kode.equals("201")&&(root.path("response").isTextual()||root.path("response").isObject()));
            if(root.path("response").isTextual()){
                try {
                    isi="{\"metaData\":"+root.path("metaData").toString()+",\"response\":"+Decrypt(root.path("response").asText(),utc)+"}";
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                }
            }
            return root;
        } catch (Exception e) {
            if(isi.equals("")){
                isi=e.toString();
            }
            throw e;
        } finally {
            BridgingLogAPI.catat(sistem,method.name(),url,kode,berhasil,mulai,request,isi);
        }
    }

    //respon bisa terkompres gzip, isinya dikembalikan dalam byte karena bisa UTF-8 atau UTF-16
    public byte[] bacaRespon(byte[] data) throws IOException {
        if(data==null){
            return new byte[0];
        }
        if((data.length>2)&&(data[0]==(byte)0x1f)&&(data[1]==(byte)0x8b)){
            try (
                GZIPInputStream gzip=new GZIPInputStream(new ByteArrayInputStream(data));
                ByteArrayOutputStream hasil=new ByteArrayOutputStream()
                ){
                byte[] buffer=new byte[4096];
                int panjang;
                while((panjang=gzip.read(buffer))>0){
                    hasil.write(buffer,0,panjang);
                }
                return hasil.toByteArray();
            }
        }
        return data;
    }
}
