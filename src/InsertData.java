import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;

public class InsertData {
    static void main(String[] args) throws Exception{
        String url="jdbc:postgresql://localhost:5432/jdbcdemo";
        String user="postgres";
        String password="3324";
//        org.postgresql.Driver driver=new org.postgresql.Driver();
//        DriverManager.registerDriver(driver);
//        System.out.println("successfully registered");

        Connection con=DriverManager.getConnection(url,user,password);
        System.out.println("connected database");
        Statement statement = con.createStatement();
//        boolean b = statement.execute("insert into employee values(1,'Chandu',34400,23)");
//        System.out.println(b);
        boolean c = statement.execute("insert into employee values(2,'Hema',45000,24)");
        System.out.println(c);





    }
}
