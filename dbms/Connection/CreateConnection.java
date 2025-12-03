package Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CreateConnection {

    // Database credentials
    static String dbPass = "";
    static String dbUser = null;
    static String dbUrl = null;

    // Static Connection object to use throughout the project
    public static Connection con;

    // Method to establish database connection
    public static void connectDatabase() throws SQLException {

        // URL of the MySQL database
        dbUrl = "jdbc:mysql://localhost:3307/real_estate";

        // Database username
        dbUser = "root";

        // Database password (empty in this case)
        dbPass = "";

        try {
            // Establishing connection using JDBC DriverManager
            con = DriverManager.getConnection(dbUrl, dbUser, dbPass);
            System.out.println("Database connected successfully!");
        } catch (SQLException e) {
            // Handles failure in case the connection cannot be established
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
