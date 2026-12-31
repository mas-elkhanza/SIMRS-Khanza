package fungsi;
import java.io.ByteArrayInputStream;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author windiartonugroho
 */
public class cachelogo {
    private static byte[] Logo=null,LogoBPJS=null,LogoInhealth=null,GambarNyeri=null;
    
    public static synchronized ByteArrayInputStream getLogo(){
        if(Logo==null){
            Logo=ambil("select setting.logo from setting");
        }
        return Logo==null?null:new ByteArrayInputStream(Logo);
    }
    
    public static synchronized ByteArrayInputStream getLogoBPJS(){
        if(LogoBPJS==null){
            LogoBPJS=ambil("select gambar.bpjs from gambar");
        }
        return LogoBPJS==null?null:new ByteArrayInputStream(LogoBPJS);
    }
    
    public static synchronized ByteArrayInputStream getLogoInhealth(){
        if(LogoInhealth==null){
            LogoInhealth=ambil("select gambar.inhealth from gambar");
        }
        return LogoInhealth==null?null:new ByteArrayInputStream(LogoInhealth);
    }
    
    public static synchronized ByteArrayInputStream getGambarNyeri(){
        if(GambarNyeri==null){
            GambarNyeri=ambil("select gambar.nyeri from gambar");
        }
        return GambarNyeri==null?null:new ByteArrayInputStream(GambarNyeri);
    }
    
    public static synchronized void reset() {
        Logo=null;
    }
    
    private static byte[] ambil(String sql){
        byte[] hasil=null;
        PreparedStatement ps=null;
        ResultSet rs=null;
        try {
            ps=koneksiDB.condb().prepareStatement(sql);
            rs=ps.executeQuery();
            if(rs.next()){
                hasil=rs.getBytes(1);
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        } finally{
            try {
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }
        }
        return hasil;
    }
}
