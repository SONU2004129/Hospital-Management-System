import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/hospital"; // ✅ your DB
            String user = "root"; // ✅ your MySQL user
            String password = "Meghnath2004#"; // ✅ your MySQL password

            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to MySQL successfully!");
            return conn;
        } catch (Exception e) {
            System.out.println("❌ Connection failed:");
            e.printStackTrace();
            return null;
        }
    }
}
