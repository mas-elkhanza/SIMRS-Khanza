package composition;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.ApiSatuSehat;
import fungsi.SatuSehatCekNIK;
import fungsi.SatuSehatRiwayatKirim;
import fungsi.koneksiDB;
import fungsi.sekuel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;

/**
 * Induk pengiriman Composition RME, satu kelas turunan untuk satu RME.
 * Hanya dijalankan satu per satu dari KirimComposition.
 *
 * @author khanzasoft
 */
public abstract class Composition {
    protected static final sekuel Sequel=new sekuel();
    protected static final ApiSatuSehat api=new ApiSatuSehat();
    protected static final SatuSehatCekNIK cekViaSatuSehat=new SatuSehatCekNIK();
    protected static final ObjectMapper mapper=new ObjectMapper();
    protected final Connection koneksi=koneksiDB.condb();
    protected final String link=koneksiDB.URLFHIRSATUSEHAT();
    protected DefaultTableModel tabMode;
    protected PreparedStatement ps,ps2;
    protected ResultSet rs,rs2;
    protected HttpHeaders headers;
    protected JsonNode root,response;
    protected String[] arrSplit;
    private String resourceterakhir="",isiterakhir="";
    protected String saring="=''",json="",iddokter="",iddikonsuli="",idpasien="",sistole="0",diastole="0",statuslanjut="",namapenyakit="";
    protected int i=0,cekada=0;

    protected abstract void tampil(String tanggal1,String tanggal2);

    protected abstract void kirim();

    protected abstract void ubah();

    //RME yang belum punya ID Composition
    public int jalankan(String tanggal1,String tanggal2) {
        saring="=''";
        tampil(tanggal1,tanggal2);
        int jumlah=tabMode.getRowCount();
        if(jumlah>0){
            kirim();
        }
        tabMode.setRowCount(0);
        return jumlah;
    }

    //RME yang sudah punya ID Composition, yang dikirim hanya yang isinya berubah
    public int jalankanUpdate(String tanggal1,String tanggal2) {
        saring="<>''";
        tampil(tanggal1,tanggal2);
        int jumlah=tabMode.getRowCount();
        if(jumlah>0){
            ubah();
        }
        tabMode.setRowCount(0);
        return jumlah;
    }

    protected String kirimBaru(String resource) throws Exception {
        SatuSehatRiwayatKirim.cekRujukan(json);
        String id=SatuSehatRiwayatKirim.idTerkirim(resource,json);
        if(!id.equals("")){
            return "{\"id\":\""+id+"\"}";
        }
        String hasil=api.getRest().exchange(link+"/"+resource,HttpMethod.POST,new HttpEntity(json,headers),String.class).getBody();
        id=mapper.readTree(hasil).path("id").asText();
        System.out.println("Kirim "+resource+" : "+(id.equals("")?hasil:id));
        if(!id.equals("")){
            SatuSehatRiwayatKirim.catat(resource+"/"+id,json);
            resourceterakhir=resource;
            isiterakhir=json;
        }
        return hasil;
    }

    protected String kirimUbah(String resource,String id) throws Exception {
        SatuSehatRiwayatKirim.cekRujukan(json);
        if(SatuSehatRiwayatKirim.berubah(resource+"/"+id,json)){
            String hasil=api.getRest().exchange(link+"/"+resource+"/"+id,HttpMethod.PUT,new HttpEntity(json,headers),String.class).getBody();
            System.out.println("Update "+resource+" : "+id);
            SatuSehatRiwayatKirim.catat(resource+"/"+id,json);
            return hasil;
        }
        return "{\"id\":\""+id+"\"}";
    }

    //tanpa pesan di layar supaya service tidak berhenti menunggu tombol OK
    protected boolean simpanID(String table,String acuan_field,String update,int jumlah,String[] a) throws Exception {
        try (PreparedStatement pssimpan=koneksi.prepareStatement("update "+table+" set "+update+" where "+acuan_field)) {
            for(int angka=1;angka<=jumlah;angka++){
                pssimpan.setString(angka,a[angka-1]);
            }
            if(pssimpan.executeUpdate()>0){
                return true;
            }
            System.out.println("Notifikasi Simpan ID "+table+" : data tidak ditemukan");
        } catch (Exception e) {
            System.out.println("Notifikasi Simpan ID "+table+" : "+e);
        }
        //sudah diterima Satu Sehat tetapi gagal disimpan, ID dipakai lagi pada putaran berikutnya supaya tidak terkirim dobel
        SatuSehatRiwayatKirim.catatBaru(resourceterakhir,a[0],isiterakhir);
        return false;
    }

    protected String nilaiNyeri(String nyeri) {
        if(nyeri.matches("[^0-9]*0*(10|[0-9])\\s*(/\\s*10)?[^0-9]*")){
            return "\"valueInteger\": "+Integer.parseInt(nyeri.replaceAll("/\\s*10","").replaceAll("[^0-9]",""));
        }
        return "\"valueString\": \""+(nyeri.trim().equals("")?"-":nyeri).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"";
    }
}
