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
                ps.setString(3,teks(url,700));
                ps.setString(4,teks(kode,10));
                ps.setString(5,(berhasil==true?"Berhasil":"Gagal"));
                ps.setString(6,String.valueOf(System.currentTimeMillis()-mulai));
                ps.setString(7,teks(request,16000000));
                ps.setString(8,teks(response,16000000));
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

    //isian hasil tempel bisa lebih panjang dari kolom atau berisi karakter yang tidak dikenal latin1, database menolak menyimpannya padahal data sudah terkirim
    public static String teks(String isi,int panjang) {
        if(isi==null){
            return "";
        }
        isi=isi.replace("\u2265",">=").replace("\u2264","<=").replaceAll("[^\\x09\\x0A\\x0D\\x20-\\x7E\\xA0-\\xFF\\u2013\\u2014\\u2018\\u2019\\u201C\\u201D\\u2022\\u2026]"," ");
        return (isi.length()>panjang?isi.substring(0,panjang):isi);
    }
}
