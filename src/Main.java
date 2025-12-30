import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.*;
import java.util.*;
import java.sql.*;
class Main{
    public static void main(String args[])throws ClassNotFoundException,SQLException, IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        System.out.println("Enter the rno : ");
        String rno = br.readLine();

        System.out.println("Enter the username : ");
        String name = br.readLine();


        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/school","root","Balarithik#1234");

        String query = "insert into students values(?,?)";

        PreparedStatement stmt = con.prepareStatement(query);

        stmt.setString(1,rno);
        stmt.setString(2,name);


        stmt.executeUpdate();

        con.close();


    }
}