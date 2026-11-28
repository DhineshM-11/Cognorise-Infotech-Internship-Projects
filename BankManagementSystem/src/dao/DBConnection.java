package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3307/bank_management";
    private static final String USER = "root";
    // Change this to your local MySQL password. For real applications, use environment variables.
    private static final String PASSWORD = "root@123";

    private DBConnection() {}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
