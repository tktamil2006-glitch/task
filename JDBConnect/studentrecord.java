import java.sql.*;
import java.util.Scanner;

public class studentrecord{
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/stud_db";
        String username = "root";
        String password = "Papa@143";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected");

            String query = "INSERT INTO students VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            try (Scanner sc = new Scanner(System.in)) {
                for (int i = 1; i <= 5; i++) {
                    String name = sc.nextLine();
                    String email = sc.nextLine();
                    String dept = sc.nextLine();
                    double marks = sc.nextDouble();
                    sc.nextLine();

                    ps.setString(1, name);
                    ps.setString(2, email);
                    ps.setString(3, dept);
                    ps.setDouble(4, marks);

                    ps.executeUpdate();
                    System.out.println("Student inserted");
                }
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error " + e);
        }
    }
}
