import java.sql.*;

public class display {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/stud_db";
        String username = "root";
        String password = "Papa@143";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM employees");

            while (rs.next()) {
                System.out.println(rs.getInt("employee_id"));
                System.out.println(rs.getString("employee_name"));
                System.out.println(rs.getString("designation"));
                System.out.println(rs.getString("department"));
                System.out.println(rs.getDouble("salary"));
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error " + e);
        }
    }
}
