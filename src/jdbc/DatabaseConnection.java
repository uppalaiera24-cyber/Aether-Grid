
package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class DatabaseConnection {

    private static String url;
    private static String username;
    private static String password;

    static {
        // Try to load from db.properties file
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("db.properties")) {
            props.load(fis);
            url = props.getProperty("db.url", "jdbc:mysql://localhost:3306/aethergrid_db");
            username = props.getProperty("db.username", "root");
            password = props.getProperty("db.password", "");
        } catch (IOException e) {
            // Fall back to default values if properties file not found
            url = "jdbc:mysql://localhost:3306/aethergrid_db";
            username = "root";
            password = ""; // User must configure db.properties
            System.out.println("Warning: db.properties not found. Using default database configuration.");
            System.out.println("Please create db.properties with your database credentials.");
        }
    }

    public static Connection getConnection() throws SQLException {

        Connection con = DriverManager.getConnection(
                url, username, password
        );

        return con;
    }
}
