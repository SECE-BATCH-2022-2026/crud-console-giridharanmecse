
import java.sql.Connection;
import java.sql.DriverManager;
public class StudentManagementSystem1 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentmanagementsystem";
        String user = "root";
        String password = "root@123";
        try{
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println(con);
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
