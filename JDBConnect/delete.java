import java.sql.*;
import java.util.Scanner;

public class delete {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String username = "root";
        String password = "Papa@143";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter product ID: ");
            int id = sc.nextInt();

            String query = "DELETE FROM products WHERE product_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            System.out.println("Deleted rows: " + rows);

            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM products");

            while (rs.next()) {
                System.out.println(rs.getInt("product_id") + " "
                    + rs.getString("product_name") + " "
                    + rs.getString("category") + " "
                    + rs.getDouble("price") + " "
                    + rs.getInt("quantity"));
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error " + e);
        }
    }
}
