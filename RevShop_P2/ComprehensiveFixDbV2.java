import java.sql.*;
import java.util.*;

public class ComprehensiveFixDbV2 {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.OracleDriver");
        String url = "jdbc:oracle:thin:@localhost:1521:XE";
        String user = "Revshop2";
        String pass = "Hemanth@123";
        
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             Statement stmt = conn.createStatement()) {
            
            Map<String, Set<String>> knownColumns = new HashMap<>();
            knownColumns.put("ORDERS", new HashSet<>(Arrays.asList("ID", "USER_ID", "TOTAL_AMOUNT", "SHIPPING_ADDRESS_ID", "BILLING_ADDRESS_ID", "CREATED_AT", "UPDATED_AT")));
            knownColumns.put("ORDER_ITEM", new HashSet<>(Arrays.asList("ID", "ORDER_ID", "PRODUCT_ID", "QUANTITY", "PRICE", "STATUS")));
            knownColumns.put("CARTS", new HashSet<>(Arrays.asList("ID", "USER_ID", "CREATED_AT", "UPDATED_AT")));
            knownColumns.put("CART_ITEM", new HashSet<>(Arrays.asList("ID", "CART_ID", "PRODUCT_ID", "QUANTITY")));
            knownColumns.put("REVIEW", new HashSet<>(Arrays.asList("ID", "REVIEW_COMMENT", "CREATED_AT", "RATING", "PRODUCT_ID", "USER_ID")));

            DatabaseMetaData dbmd = conn.getMetaData();
            
            for (String tableName : knownColumns.keySet()) {
                System.out.println("Processing table: " + tableName);
                ResultSet rs = dbmd.getColumns(null, "REVSHOP2", tableName, null);
                Set<String> tableKnown = knownColumns.get(tableName);
                
                while (rs.next()) {
                    String columnName = rs.getString("COLUMN_NAME");
                    int nullable = rs.getInt("NULLABLE");
                    
                    System.out.println("  Column: " + columnName + " | Nullable: " + (nullable == DatabaseMetaData.columnNullable));
                    
                    if (!tableKnown.contains(columnName.toUpperCase()) && nullable == DatabaseMetaData.columnNoNulls) {
                        System.out.println("    => Making redundant NOT NULL column nullable: " + columnName);
                        try {
                            stmt.execute("ALTER TABLE " + tableName + " MODIFY " + columnName + " NULL");
                            System.out.println("    => Successfully modified " + columnName);
                        } catch (Exception e) {
                            System.out.println("    => Failed to modify " + columnName + ": " + e.getMessage());
                        }
                    }
                }
            }
            
            System.out.println("Comprehensive fix V2 completed!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
