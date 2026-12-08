import java.sql.*;
import java.util.Scanner;

class search {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "Papa@143";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter student ID: ");
            int id = sc.nextInt();

            String query = "SELECT * FROM students WHERE student_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(rs.getInt("student_id"));
                System.out.println(rs.getString("student_name"));
                System.out.println(rs.getString("email"));
                System.out.println(rs.getString("department"));
                System.out.println(rs.getDouble("marks"));
            } else {
                System.out.println("Student not found");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error " + e);
        }
    }
}


