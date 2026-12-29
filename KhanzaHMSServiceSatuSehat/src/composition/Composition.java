package composition;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.ApiSatuSehat;
import fungsi.SatuSehatCekNIK;
import fungsi.koneksiDB;
import fungsi.sekuel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;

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
    protected HttpEntity requestEntity;
    protected JsonNode root,response;
    protected String[] arrSplit;
    protected String json="",iddokter="",iddikonsuli="",idpasien="",sistole="0",diastole="0",statuslanjut="",namapenyakit="";
    protected int i=0,cekada=0;

    protected abstract void tampil(String tanggal1,String tanggal2);

    protected abstract void kirim();

    //mengembalikan jumlah RME yang belum punya ID Composition
    public int jalankan(String tanggal1,String tanggal2) {
        tampil(tanggal1,tanggal2);
        int jumlah=tabMode.getRowCount();
        if(jumlah>0){
            kirim();
        }
        tabMode.setRowCount(0);
        return jumlah;
    }

    //tanpa pesan di layar supaya service tidak berhenti menunggu tombol OK
    protected boolean simpanID(String table,String acuan_field,String update,int jumlah,String[] a) {
        try (PreparedStatement pssimpan=koneksi.prepareStatement("update "+table+" set "+update+" where "+acuan_field)) {
            for(int angka=1;angka<=jumlah;angka++){
                pssimpan.setString(angka,a[angka-1]);
            }
            pssimpan.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Notifikasi Simpan ID "+table+" : "+e);
            return false;
        }
    }

    protected String nilaiNyeri(String nyeri) {
        if(nyeri.matches("[^0-9]*0*(10|[0-9])\\s*(/\\s*10)?[^0-9]*")){
            return "\"valueInteger\": "+Integer.parseInt(nyeri.replaceAll("/\\s*10","").replaceAll("[^0-9]",""));
        }
        return "\"valueString\": \""+(nyeri.trim().equals("")?"-":nyeri).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"";
    }
}
