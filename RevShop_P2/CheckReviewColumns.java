import java.sql.*;

public class CheckReviewColumns {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.OracleDriver");
        String url = "jdbc:oracle:thin:@localhost:1521:XE";
        String user = "Revshop2";
        String pass = "Hemanth@123";
        
        try (Connection conn = DriverManager.getConnection(url, user, pass)) {
            DatabaseMetaData dbmd = conn.getMetaData();
            System.out.println("Columns in REVIEW table:");
            ResultSet rs = dbmd.getColumns(null, "REVSHOP2", "REVIEW", null);
            while (rs.next()) {
                System.out.println(rs.getString("COLUMN_NAME"));
            }
            
            System.out.println("\nColumns in REVIEWS table:");
            rs = dbmd.getColumns(null, "REVSHOP2", "REVIEWS", null);
            while (rs.next()) {
                System.out.println(rs.getString("COLUMN_NAME"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
