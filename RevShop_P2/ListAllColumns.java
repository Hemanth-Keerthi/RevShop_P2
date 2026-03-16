import java.sql.*;

public class ListAllColumns {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.OracleDriver");
        String url = "jdbc:oracle:thin:@localhost:1521:XE";
        String user = "Revshop2";
        String pass = "Hemanth@123";
        
        try (Connection conn = DriverManager.getConnection(url, user, pass)) {
            DatabaseMetaData dbmd = conn.getMetaData();
            ResultSet rs = dbmd.getColumns(null, "REVSHOP2", null, null);
            while (rs.next()) {
                String tableName = rs.getString("TABLE_NAME");
                String columnName = rs.getString("COLUMN_NAME");
                System.out.println(tableName + "." + columnName);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
