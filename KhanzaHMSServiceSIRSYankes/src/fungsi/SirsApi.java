package fungsi;

import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Properties;
import javax.net.ssl.SSLContext;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

public class SirsApi {        
    private RestTemplate rest;
    private static final Properties prop = new Properties();
    private String Key,pass;
    public SirsApi(){
        try {            
            prop.loadFromXML(new FileInputStream("setting/database.xml"));   
            pass = koneksiDB.PASSSIRS();
        } catch (Exception ex) {
            System.out.println("Notifikasi : "+ex);
        }
    }
    public String getHmac() {        
        try {                    
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashInBytes = md.digest(pass.getBytes(StandardCharsets.UTF_8));

            StringBuilder sb = new StringBuilder();
            for (byte b : hashInBytes) {
                sb.append(String.format("%02x", b));
            }
            Key=sb.toString();            
        } catch (Exception ex) {
            System.out.println("Notifikasi : "+ex);
        }
	return Key;
    }

    
    
    //koneksi dipakai ulang, sebelumnya setiap permintaan membuat HttpClient baru yang tidak pernah ditutup
    public synchronized RestTemplate getRest() throws NoSuchAlgorithmException, KeyManagementException {
        if(rest==null){
            SSLContext sslContext = SSLContext.getInstance("SSL");
            javax.net.ssl.TrustManager[] trustManagers= {
                new X509TrustManager() {
                    public X509Certificate[] getAcceptedIssuers() {return null;}
                    public void checkServerTrusted(X509Certificate[] arg0, String arg1)throws CertificateException {}
                    public void checkClientTrusted(X509Certificate[] arg0, String arg1)throws CertificateException {}
                }
            };
            sslContext.init(null,trustManagers , new SecureRandom());
            SSLSocketFactory sslFactory=new SSLSocketFactory(sslContext,SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
            Scheme scheme=new Scheme("https",443,sslFactory);
            HttpComponentsClientHttpRequestFactory factory=new HttpComponentsClientHttpRequestFactory();
            factory.getHttpClient().getConnectionManager().getSchemeRegistry().register(scheme);
            factory.getHttpClient().getParams().setParameter("http.protocol.cookie-policy","ignoreCookies");
            rest=new RestTemplate(factory);
        }
        return rest;
    }

}
