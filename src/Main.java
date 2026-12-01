import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

class Main{
    /*
    - Import Package
   - Load and Register Driver
   - Create Connection
   - Create Statement
   - Execute Statement
   - Process Result
   - Close Connection

     */
    static void main(String[] args) throws Exception{
        String url="jdbc:postgresql://localhost:5432/jdbcdemo";
        String user="postgres";
        String password="3324";
        org.postgresql.Driver driver=new org.postgresql.Driver();
        DriverManager.registerDriver(driver);
        System.out.println("successfully registered");

        Connection con=DriverManager.getConnection(url,user,password);
        System.out.println("connected database");

        Statement statement=con.createStatement();
        System.out.println("statement created");

        ResultSet set=statement.executeQuery("select name from  laptop where id=1");
        set.next();
        System.out.println(set.getString(1));


        ResultSet set2=statement.executeQuery("select * from  laptop");
        while(set2.next()) {
            System.out.println(set2.getInt(1));
            System.out.println(set2.getString(2));
            System.out.println(set2.getInt(3));
            System.out.println("1 row printed");
            }

//        boolean b = statement.execute("insert into product values(3,'cream',4000)");
//        System.out.println(b);
        ResultSet set3 = statement.executeQuery("select * from product");
            while(set3.next()){
                System.out.println(set3.getInt(1));
                System.out.println(set3.getString(2));
                System.out.println(set3.getInt(3));
            }
            System.out.println("1 row printed");

        }
    }
