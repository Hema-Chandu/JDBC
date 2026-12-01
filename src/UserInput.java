import java.sql.*;
import java.util.Scanner;

public class UserInput {
    static void main(String[] args) throws Exception {
        String url="jdbc:postgresql://localhost:5432/jdbcdemo";
        String user="postgres";
        String password="3324";
        Connection con = DriverManager.getConnection(url,user,password);
        Statement statement = con.createStatement();
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the id");
        int id = sc.nextInt();
        System.out.print("Enter name: ");
        String name = sc.next();
        System.out.println("Enter salary: ");
        int salary = sc.nextInt();
        System.out.println("Enter age: ");
        int age = sc.nextInt();
//        boolean b3=statement.execute("insert into employee values("+id+","+"'name'"+","+salary+","+age+")");
//        System.out.println(b3);
        PreparedStatement pr = con.prepareStatement("insert into employee values (?,?,?,?)");
        pr.setInt(1,id);
        pr.setString(2,name);
        pr.setInt(3,salary);
        pr.setInt(4,age);

        boolean b4 = pr.execute();
        System.out.println(b4);

    }
}
