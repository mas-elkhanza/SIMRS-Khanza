/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package bridging;

import fungsi.akses;
import fungsi.koneksiDB;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author perpustakaan
 */
public class BridgingLogAPI {
    //header tidak ikut dicatat karena berisi token, user key dan password
    public static void catat(String sistem,String method,String url,String kode,boolean berhasil,long mulai,String request,String response) {
        try {
            //koneksi diambil setiap mencatat karena koneksi lama bisa sudah terputus
            Connection koneksi=koneksiDB.condb();
            PreparedStatement ps=koneksi.prepareStatement(
                    "insert into bridging_log_api(waktu,sistem,method,url,kode,status,durasi,request,response,nip) values(now(),?,?,?,?,?,?,?,?,?)");
            try {
                ps.setString(1,sistem);
                ps.setString(2,method);
                ps.setString(3,(url.length()>700?url.substring(0,700):url));
                ps.setString(4,(kode.length()>10?kode.substring(0,10):kode));
                ps.setString(5,(berhasil==true?"Berhasil":"Gagal"));
                ps.setString(6,String.valueOf(System.currentTimeMillis()-mulai));
                ps.setString(7,(request==null?"":request.replaceAll("[^\\x09\\x0A\\x0D\\x20-\\xFF]","?")));
                ps.setString(8,(response==null?"":response.replaceAll("[^\\x09\\x0A\\x0D\\x20-\\xFF]","?")));
                ps.setString(9,akses.getkode());
                ps.executeUpdate();
            } finally{
                if(ps!=null){
                    ps.close();
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi Log API : "+e);
        }
    }
}
