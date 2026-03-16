import java.sql.*;

public class FastFixOrderDb {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.OracleDriver");
        String url = "jdbc:oracle:thin:@localhost:1521:XE";
        String user = "Revshop2";
        String pass = "Hemanth@123";
        
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             Statement stmt = conn.createStatement()) {
            
            System.out.println("Making ORDER_STATUS nullable in ORDERS table...");
            stmt.execute("ALTER TABLE ORDERS MODIFY ORDER_STATUS NULL");
            
            System.out.println("Checking for BUYER_ID in ORDERS table too...");
            try {
                stmt.execute("ALTER TABLE ORDERS MODIFY BUYER_ID NULL");
            } catch (Exception e) {
                System.out.println("BUYER_ID not found or already nullable: " + e.getMessage());
            }

            System.out.println("Order status fix completed!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
