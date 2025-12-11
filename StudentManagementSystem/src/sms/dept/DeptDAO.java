
package sms.dept;
import java.sql.Connection;
import sms.connection.ConnectionDB;
import java.sql.Statement;


public class DeptDAO {
    
    public boolean addDept(Dept dept){
        Connection con = ConnectionDB.getConnection();
        try{
        Statement stm = con.createStatement();
        String query = "insert into dept (id,name) values ("+dept.getId()+",\" "+dept.getName()+"\")";
        stm.executeUpdate(query);
        } catch (Exception e){
            e.printStackTrace();
        }
        
        return true;
    }
    
}
