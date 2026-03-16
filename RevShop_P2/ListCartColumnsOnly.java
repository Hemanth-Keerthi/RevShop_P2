import java.sql.*;

public class ListCartColumnsOnly {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.OracleDriver");
        String url = "jdbc:oracle:thin:@localhost:1521:XE";
        String user = "Revshop2";
        String pass = "Hemanth@123";
        
        try (Connection conn = DriverManager.getConnection(url, user, pass)) {
            DatabaseMetaData dbmd = conn.getMetaData();
            ResultSet rs = dbmd.getColumns(null, "REVSHOP2", "CARTS", null);
            System.out.println("Columns in CARTS table:");
            while (rs.next()) {
                String tableName = rs.getString("TABLE_NAME");
                String columnName = rs.getString("COLUMN_NAME");
                System.out.println(tableName + "." + columnName);
            }
            
            System.out.println("\nAll tables in REVSHOP2:");
            ResultSet rs2 = dbmd.getTables(null, "REVSHOP2", null, new String[]{"TABLE"});
            while (rs2.next()) {
                System.out.println(rs2.getString("TABLE_NAME"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
