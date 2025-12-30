import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.*;
import java.util.*;
import java.sql.*;
public class Executing{
        public static void main(String args[])throws ClassNotFoundException,SQLException, IOException {

            InputStreamReader isr = new InputStreamReader(System.in);
            BufferedReader br = new BufferedReader(isr);

            System.out.println("Enter the username : ");
            String username = br.readLine();

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/school","root","Balarithik#1234");

            String query = "select rno from students where name = ?";

            PreparedStatement stmt = con.prepareStatement(query);

            stmt.setString(1,username);

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                System.out.println("The roll_no is : "+rs.getString(1));
            }

            con.close();
        }
}