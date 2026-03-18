package utils;

import java.sql.*;
import java.util.UUID;

public class DBUtil {

    private static final String URL = "jdbc:mysql://localhost:3306/users";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Sangramroot@123"; // change this

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, DB_USER, DB_PASSWORD);
    }

    // Generate unique username and insert into DB, then return user data
    public static String[] createUniqueUser() {
        String uniqueUsername = "user" + UUID.randomUUID().toString().substring(0, 5);
        String password = "Password123";

        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO test_users (firstname, lastname, address, city, state, zip, phone, ssn, username, password) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");

            ps.setString(1, "John");
            ps.setString(2, "Doe");
            ps.setString(3, "123 Street");
            ps.setString(4, "New York");
            ps.setString(5, "NY");
            ps.setString(6, "10001");
            ps.setString(7, "9876543210");
            ps.setString(8, "123456789");
            ps.setString(9, uniqueUsername);
            ps.setString(10, password);
            ps.executeUpdate();

            System.out.println("Unique user created in DB: " + uniqueUsername);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return new String[]{
            "John", "Doe", "123 Street", "New York", "NY",
            "10001", "9876543210", "123456789",
            uniqueUsername, password
        };
    }

    // Fetch existing user by username
    public static String[] getUserByUsername(String username) {
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM test_users WHERE username = ?");
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new String[]{
                    rs.getString("firstname"),
                    rs.getString("lastname"),
                    rs.getString("address"),
                    rs.getString("city"),
                    rs.getString("state"),
                    rs.getString("zip"),
                    rs.getString("phone"),
                    rs.getString("ssn"),
                    rs.getString("username"),
                    rs.getString("password")
                };
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}