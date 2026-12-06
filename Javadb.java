
	import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Javadb {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Employee";
        String username = "xyz";
        String password = "userpassword";

        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("Connected to MySQL successfully!");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Employee");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("profile") + " | " +
                    rs.getInt("salary") + " | " +
                    rs.getInt("age") + " | " +
                    rs.getString("Exp")
                );
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



