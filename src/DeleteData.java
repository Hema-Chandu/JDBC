import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DeleteData {
    static void main(String[] args) throws Exception{
        String url="jdbc:postgresql://localhost:5432/jdbcdemo";
        String user="postgres";
        String password="3324";
        Connection con = DriverManager.getConnection(url,user,password);
        Statement statement = con.createStatement();
        boolean b = statement.execute("delete from employee where id=3");
        System.out.println(b);
    }
}
