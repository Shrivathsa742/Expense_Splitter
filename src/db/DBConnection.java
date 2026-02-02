// Package declaration for database-related classes
package db;

// Import JDBC Connection interface
import java.sql.Connection;

// Import DriverManager to establish database connection
import java.sql.DriverManager;

// DBConnection class handles MySQL database connectivity
public class DBConnection {

    // Database URL (JDBC connection string)
    private static final String URL =
            "jdbc:mysql://localhost:3306/expensesdb";

    // Database username
    private static final String USER = "root";

    // Database password (change if required)
    private static final String PASSWORD = "Vathsa@8972";

    // Static method to establish and return database connection
    public static Connection getConnection() {

        // Declare Connection object
        Connection con = null;

        try {
            // Create connection using DriverManager
            con = DriverManager.getConnection(URL, USER, PASSWORD);
        } 
        // Handle any database or connection-related exceptions
        catch (Exception e) {
            e.printStackTrace();
        }

        // Return the connection object
        return con;
    }
}
