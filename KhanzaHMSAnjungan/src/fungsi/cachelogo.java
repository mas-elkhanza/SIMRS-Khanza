package fungsi;
import java.io.ByteArrayInputStream;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author windiartonugroho
 */
public class cachelogo {
    private static byte[] Logo=null;
    
    public static synchronized ByteArrayInputStream getLogo(){
        if(Logo==null){
            PreparedStatement ps=null;
            ResultSet rs=null;
            try {
                ps=koneksiDB.condb().prepareStatement("select setting.logo from setting");
                rs=ps.executeQuery();
                if(rs.next()){
                    Logo=rs.getBytes(1);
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
        }
        if(Logo==null){
            return null;
        }
        return new ByteArrayInputStream(Logo);
    }
    
    public static synchronized void reset() {
        Logo=null;
    }
}
