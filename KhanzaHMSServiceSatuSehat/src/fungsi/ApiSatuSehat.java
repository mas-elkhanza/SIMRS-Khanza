package fungsi;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.net.URI;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

public class ApiSatuSehat {        
    private String key,clientid,urlauth,token;
    private long millis,tokenKadaluarsa=0;
    //bila 3 kali berturut-turut tidak ada jawaban, pengiriman ditunda 5 menit supaya service tidak tertahan 60 detik di setiap data
    private static final AtomicInteger gagalBeruntun=new AtomicInteger(0);
    private static volatile long tungguSampai=0;
    private SSLContext sslContext;
    private SSLSocketFactory sslFactory;
    private Scheme scheme;
    private HttpComponentsClientHttpRequestFactory factory;
    private RestTemplate rest;
    private ApiBPJSAesKeySpec mykey;
    private HttpHeaders header ;
    private JsonNode root;
    private HttpEntity requestEntity;
    private ObjectMapper mapper = new ObjectMapper();
    
    public ApiSatuSehat(){
        try {
            key = koneksiDB.SECRETKEYSATUSEHAT();
            clientid = koneksiDB.CLIENTIDSATUSEHAT();
            urlauth = koneksiDB.URLAUTHSATUSEHAT();
        } catch (Exception ex) {
            System.out.println("Notifikasi : "+ex);
        }
    }

    public synchronized String TokenSatuSehat(){
        if((token!=null)&&(!token.equals(""))&&(System.currentTimeMillis()<tokenKadaluarsa)){
            return token;
        }
        try {    
            header = new HttpHeaders();
            header.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
            requestEntity = new HttpEntity("client_id="+clientid+"&client_secret="+key,header);
            root = mapper.readTree(getRest().exchange(urlauth+"/accesstoken?grant_type=client_credentials", HttpMethod.POST, requestEntity, String.class).getBody());
            token=root.path("access_token").asText();
            tokenKadaluarsa=System.currentTimeMillis()+((root.path("expires_in").asLong(0)-120)*1000);
        } catch (Exception ex) {
            System.out.println("Notifikasi : "+ex);
        }
        return token;
    }
        
    public long GetUTCdatetimeAsString(){    
        millis = System.currentTimeMillis();   
        return millis/1000;
    }
    
    public String Decrypt(String data,String utc)throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidAlgorithmParameterException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException {
        System.out.println(data);
        mykey = ApiBPJSEnc.generateKey(clientid+key+utc);
        data=ApiBPJSEnc.decrypt(data, mykey.getKey(), mykey.getIv());
        data=ApiBPJSLZString.decompressFromEncodedURIComponent(data);
        System.out.println(data);
        return data;
    }
    
    public synchronized RestTemplate getRest() throws NoSuchAlgorithmException, KeyManagementException {
        if(rest==null){
            sslContext = SSLContext.getInstance("TLSv1.2");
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
            factory=new HttpComponentsClientHttpRequestFactory();
            factory.getHttpClient().getConnectionManager().getSchemeRegistry().register(scheme);
            rest=new RestTemplate(factory){
                @Override
                protected <T> T doExecute(URI url,HttpMethod method,RequestCallback permintaan,ResponseExtractor<T> pembaca) {
                    if(System.currentTimeMillis()<tungguSampai){
                        throw new ResourceAccessException("Server Satu Sehat tidak merespon, pengiriman ditunda sebentar",new IOException());
                    }
                    try {
                        T hasil=super.doExecute(url,method,permintaan,pembaca);
                        gagalBeruntun.set(0);
                        return hasil;
                    } catch (ResourceAccessException e) {
                        if(gagalBeruntun.incrementAndGet()>=3){
                            gagalBeruntun.set(0);
                            tungguSampai=System.currentTimeMillis()+300000;
                        }
                        throw e;
                    } catch (RestClientException e) {
                        gagalBeruntun.set(0);
                        throw e;
                    }
                }
            };
            //JSON dikirim UTF-8, bawaan Spring memakai ISO-8859-1 sehingga simbol seperti derajat rusak
            rest.getMessageConverters().add(0,new StringHttpMessageConverter(){
                @Override
                protected Long getContentLength(String isi,MediaType tipe) {
                    return (long)isi.getBytes(StandardCharsets.UTF_8).length;
                }
                @Override
                protected void writeInternal(String isi,HttpOutputMessage output) throws IOException {
                    output.getBody().write(isi.getBytes(StandardCharsets.UTF_8));
                    output.getBody().flush();
                }
            });
        }
        return rest;
    }

}
