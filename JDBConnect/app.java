import java.sql.*;
import java.util.Scanner;

class app{
    public static void main(String[] args){
        //url
       String url = "jdbc:mysql://localhost:3306/stud_db";
       String username="root";
       String password = "Papa@143";
       try{
       Connection con = DriverManager.getConnection(url,username,password);
       System.out.println("Database connected");

       //String query = "Insert into students values(1,'John',20,'cse')";
       //prepared query
       String query = "INSERT INTO students VALUES(?,?,?,?)";
       PreparedStatement ps = con.prepareStatement(query);
       Scanner sc = new Scanner(System.in);
       int a = sc.nextInt();

       String b = sc.next();
       int c = sc.nextInt();
       String d = sc.next();
    sc.close();

       ps.setInt(1,a);
       ps.setString(2,b);
       ps.setInt(3,c);
       ps.setString(4,d);

       ps.executeUpdate();

    }
    catch(Exception e)
    {
        System.out.println("Error" + e);
    }
}

}