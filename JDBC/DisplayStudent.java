import java.sql.*;

public class DisplayStudent {
    public static void main(String[] args) {
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb",
                "root",
                "swastika"
            );

            
            Statement stmt = con.createStatement();

            
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            
            System.out.println("Student Records:");
            System.out.println("-----------------------------");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");

                System.out.println(id + " " + name + " " + age);
            }

            
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}