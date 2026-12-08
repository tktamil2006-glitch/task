import java.sql.*;
import java.util.Scanner;

public class update {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "Papa@143";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter new salary: ");
            double salary = sc.nextDouble();

            String query = "UPDATE employees SET salary=? WHERE employee_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Salary updated");
            else
                System.out.println("Employee not found");

            con.close();
        } catch (Exception e) {
            System.out.println("Error " + e);
        }
    }
}


