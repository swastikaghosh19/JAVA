import java.sql.*;
import java.util.Scanner;

public class StudentOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "swastika");

            
            System.out.print("Enter rollno to be inserted: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter marks: ");
            float marks = sc.nextFloat();

            String insertQuery = "INSERT INTO student VALUES (?, ?, ?)";
            PreparedStatement pst1 = con.prepareStatement(insertQuery);
            pst1.setInt(1, roll);
            pst1.setString(2, name);
            pst1.setFloat(3, marks);

            int i = pst1.executeUpdate();
            if (i > 0)
                System.out.println(i + " record inserted");

           
            System.out.print("\nEnter rollno to update marks: ");
            int uroll = sc.nextInt();

            System.out.print("Enter new marks: ");
            float newMarks = sc.nextFloat();

            String updateQuery = "UPDATE student SET marks = ? WHERE rollno = ?";
            PreparedStatement pst2 = con.prepareStatement(updateQuery);
            pst2.setFloat(1, newMarks);
            pst2.setInt(2, uroll);

            int j = pst2.executeUpdate();
            if (j > 0)
                System.out.println(j + " record updated");
            else
                System.out.println("No record found to update");

            
            System.out.print("\nEnter rollno to delete: ");
            int droll = sc.nextInt();

            String deleteQuery = "DELETE FROM student WHERE rollno = ?";
            PreparedStatement pst3 = con.prepareStatement(deleteQuery);
            pst3.setInt(1, droll);

            int k = pst3.executeUpdate();
            if (k > 0)
                System.out.println(k + " record deleted");
            else
                System.out.println("No record found to delete");

            
            pst1.close();
            pst2.close();
            pst3.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}