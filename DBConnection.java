package quiz;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Update these as per your local MySQL setup
    private static final String URL = "jdbc:mysql://localhost:3306/quizdb?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "root123";  // Your password here!

    private DBConnection() {}

    public static Connection getConnection() throws SQLException {
        // Ensure MySQL JDBC driver (mysql-connector-j) is on the classpath
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
