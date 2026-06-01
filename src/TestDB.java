import java.sql.Connection;

public class TestDB {
    public static void main(String[] args) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            if (conn != null) {
                System.out.println("✅ Connected to MySQL database!");
            } else {
                System.out.println("❌ Failed to connect.");
            }
        } catch (Exception e) {
            System.out.println("❌ Connection error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                    System.out.println("✅ Connection closed.");
                } catch (Exception e) {
                    System.out.println("❌ Failed to close connection: " + e.getMessage());
                }
            }
        }
    }
}