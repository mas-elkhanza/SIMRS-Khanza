/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package bridging;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.koneksiDB;
import java.net.URI;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPatch;
import org.apache.http.entity.StringEntity;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.util.EntityUtils;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;

/**
 *
 * @author perpustakaan
 */
public class ApiSatuSehatRujukan {
    private ApiSatuSehat api=new ApiSatuSehat();
    private ObjectMapper mapper = new ObjectMapper();
    private HttpComponentsClientHttpRequestFactory factory;
    private String link="";
    public String pesan="";
    public boolean terputus=false;
    public volatile boolean catatlog=true;

    public ApiSatuSehatRujukan(){
        try {
            link=koneksiDB.URLFHIRSATUSEHAT();
            factory=(HttpComponentsClientHttpRequestFactory)api.getRest().getRequestFactory();
            HttpConnectionParams.setConnectionTimeout(factory.getHttpClient().getParams(),30000);
            HttpConnectionParams.setSoTimeout(factory.getHttpClient().getParams(),90000);
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }
    }

    public JsonNode kirim(String method,String alamat,String json) {
        JsonNode root=null;
        String respon="",kode="200";
        long mulai=System.currentTimeMillis();
        pesan="";
        terputus=false;
        try {
            if(method.equals("PATCH")){
                HttpPatch patch=new HttpPatch(link+alamat);
                patch.setHeader("Authorization","Bearer "+api.TokenSatuSehat());
                patch.setHeader("Content-Type","application/json-patch+json");
                patch.setEntity(new StringEntity(json,"UTF-8"));
                HttpResponse hasil=factory.getHttpClient().execute(patch);
                kode=""+hasil.getStatusLine().getStatusCode();
                if(hasil.getEntity()!=null){
                    respon=EntityUtils.toString(hasil.getEntity(),"UTF-8");
                }
            }else{
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add("Authorization","Bearer "+api.TokenSatuSehat());
                HttpEntity requestEntity = new HttpEntity(json,headers);
                try {
                    respon=new String(api.getRest().exchange(new URI(link+alamat),HttpMethod.valueOf(method),requestEntity,byte[].class).getBody(),"UTF-8");
                } catch (HttpClientErrorException | HttpServerErrorException e) {
                    kode=""+e.getStatusCode().value();
                    respon=new String(e.getResponseBodyAsByteArray(),"UTF-8");
                }
            }
            if(catatlog==true){
                System.out.println("URL : "+method+" "+link+alamat);
                System.out.println("JSON : "+json);
                System.out.println("Respon : "+respon);
            }
            if(respon.equals("")){
                respon="{}";
            }
            root=mapper.readTree(respon);
            for(JsonNode list:root.path("issue")){
                if(list.path("severity").asText().equals("error")||list.path("severity").asText().equals("fatal")){
                    pesan=pesan+list.path("diagnostics").asText()+" "+list.path("details").path("text").asText()+" ";
                }
            }
            pesan=pesan.trim();
            if((!kode.startsWith("2"))&&pesan.equals("")){
                pesan="Ditolak Satu Sehat dengan kode "+kode;
            }
            if(!pesan.equals("")){
                root=null;
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
            root=null;
            kode="0";
            respon=respon+e;
            if(e.toString().contains("UnknownHostException")||e.toString().contains("ConnectException")||e.toString().contains("ConnectTimeout")){
                pesan="Koneksi ke server Satu Sehat terputus";
            }else if(e.toString().contains("[429]")){
                pesan="Permintaan ke Satu Sehat terlalu sering, silahkan ulangi beberapa saat lagi";
            }else{
                pesan="Respon dari server Satu Sehat tidak bisa dibaca";
                terputus=true;
            }
        }
        if((catatlog==true)||(root==null)){
            BridgingLogAPI.catat("Satu Sehat",method,link+alamat,kode,(root!=null),mulai,json,respon);
        }
        return root;
    }
}
