
import sms.dept.Department;
import sms.dept.Dept;
import java.sql.Connection;
import java.sql.DriverManager;
import sms.dept.DeptDAO;
public class Main {
    public static void main(String args[]){
        Dept d = new Dept(3,"CCE");
        Department d1 = new Department(2, "AI-ML");
        System.out.println("Dept ID :"+ d.getId());
        System.out.println("Dept Name : "+d.getName());
        System.out.println("Department id : "+d1.id());
        System.out.println("Department name : "+d1.name());
        DeptDAO ddao = new DeptDAO();
        ddao.addDept(d);
        
    }
    
}
