import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateData {
    static void main(String [] args) throws Exception {
        String url="jdbc:postgresql://localhost:5432/jdbcdemo";
        String user="postgres";
        String password="3324";
        Connection con = DriverManager.getConnection(url,user,password);
        Statement statement = con.createStatement();
        boolean b = statement.execute("update employee set name='hemachandu' where id=1");
        System.out.println(b);
    }
}
