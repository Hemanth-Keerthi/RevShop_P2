import java.sql.*;

public class CheckCartColumns {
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
                String columnName = rs.getString("COLUMN_NAME");
                String columnType = rs.getString("TYPE_NAME");
                int nullable = rs.getInt("NULLABLE");
                System.out.println(columnName + " (" + columnType + ") - Nullable: " + (nullable == DatabaseMetaData.columnNullable));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
