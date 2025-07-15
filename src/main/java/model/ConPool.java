package model;

import java.sql.*;

// DatabaseConnection.java
public class ConPool {
    private static final String URL = "jdbc:mysql://localhost:3306/buildify";
    private static final String USERNAME = "your_username";
    private static final String PASSWORD = "your_password";
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}