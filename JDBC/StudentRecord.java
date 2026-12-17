import java.sql.*;
import java.util.Scanner;

public class StudentRecord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        try {
           
            Class.forName("com.mysql.cj.jdbc.Driver");

                        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "swastika");

            
            String query = "SELECT * FROM student WHERE rollno = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, roll);

            
            ResultSet rs = pst.executeQuery();

            
            if (rs.next()) {
                
                System.out.println("Roll No: " + rs.getInt("rollno"));
                System.out.println("Name   : " + rs.getString("name"));
                System.out.println("Marks  : " + rs.getFloat("marks"));
            } else {
                System.out.println("No record found!");
            }

            
            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}