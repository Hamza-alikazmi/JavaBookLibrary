package library;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/library_db",
                    "root", 
                    "1234" 
                    );
            
            System.out.println("Database Connected Successfully!");
            
        } catch(Exception e) {
            System.out.println("DB Connection Error: " + e.getMessage());
            e.printStackTrace();
        }
        return conn;
    }
}