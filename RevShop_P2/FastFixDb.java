import java.sql.*;

public class FastFixDb {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.OracleDriver");
        String url = "jdbc:oracle:thin:@localhost:1521:XE";
        String user = "Revshop2";
        String pass = "Hemanth@123";
        
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             Statement stmt = conn.createStatement()) {
            
            System.out.println("Making BUYER_ID nullable in CARTS table...");
            stmt.execute("ALTER TABLE CARTS MODIFY BUYER_ID NULL");
            
            System.out.println("Making BUYER_ID nullable in REVIEWS table...");
            try {
                stmt.execute("ALTER TABLE REVIEWS MODIFY BUYER_ID NULL");
            } catch (Exception e) {
                System.out.println("REVIEWS table update failed or not needed: " + e.getMessage());
            }
            
            System.out.println("Fast fix completed!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
