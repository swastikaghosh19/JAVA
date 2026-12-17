import java.sql.*;

public class DisplayRecords {
    public static void main(String[] args) {

        try {

            
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb", "root", "swastika");

            
            Statement stmt = con.createStatement();

            
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            
            System.out.printf("%-10s %-20s %-10s\n", "ID", "Name", "Age");

            
            while (rs.next()) {
                System.out.printf("%-10d %-20s %-10d\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"));
            }

            
            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}