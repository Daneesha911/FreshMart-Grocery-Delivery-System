package lk.freshmart.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class K2703185DatabaseConnection {
    private static final String URL =
            "jdbc:mysql://localhost:3306/freshmart_db";

    private static final String USER = "root";

    private static final String PASSWORD =
            System.getenv("FRESHMART_DB_PASSWORD");

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
