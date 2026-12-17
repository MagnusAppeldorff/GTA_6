package zealand.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/gta6_simple";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    // Forklar: Hvad betyder static? Hvad er en SQLException?
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}