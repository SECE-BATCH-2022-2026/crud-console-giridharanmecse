
package sms.connection;
import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionDB {
    
    public static Connection getConnection(){
        String url = "jdbc:mysql://localhost:3306/studentmanagementsystem";
        String user = "root";
        String password = "root@123";
        Connection con = null;
        try{
            con = DriverManager.getConnection(url, user, password);
            
        } catch(Exception e){
            e.printStackTrace();
        }
        return con;
        
    }
    
}
