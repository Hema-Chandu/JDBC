import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ReadData {
    static void main(String[] args) throws Exception{
        String url="jdbc:postgresql://localhost:5432/jdbcdemo";
        String user="postgres";
        String password="3324";
        Connection con = DriverManager.getConnection(url,user,password);
        Statement statement = con.createStatement();
        ResultSet set = statement.executeQuery("select * from  employee");
        while(set.next()){
            System.out.print(set.getInt("id") + " - ");
            System.out.print(set.getString("name") + " - ");
            System.out.print(set.getInt("salary") + " - ");
            System.out.print(set.getInt("age"));
            System.out.println();
        }

    }
}
