/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cbu_groupproject;

/**
 *
 * @author batu
 */
import java.sql.*;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class DatabaseConnection {

    private static final String URL ="jdbc:h2:file:./database/e_commerce;IFEXISTS=FALSE";

    private static final String USER = "sa";
    private static final String PASSWORD = "";

    static {
        try {
            try {
                org.h2.tools.Server server = org.h2.tools.Server.createWebServer("-webPort", "8082");
                server.start();
                System.out.println("H2 Web Server started on port 8082");
            } catch (SQLException e) {
                System.err.println("Failed to start H2 Web Server: " + e.getMessage());
                e.printStackTrace();
            }

            try (Connection conn = getConnection()) {
              
                conn.createStatement().execute(
                        "CREATE TABLE IF NOT EXISTS users ("
                        + "username VARCHAR(50) PRIMARY KEY, "
                        + "name VARCHAR(50), "
                        + "surname VARCHAR(50), "
                        + "date_of_birth DATE, "
                        + "password VARCHAR(50), "
                        + "email VARCHAR(100), "
                        + "home_address VARCHAR(200), "
                        + "work_address VARCHAR(200), "
                        + "ccNum VARCHAR(20), "
                        + "ccExpDate VARCHAR(10), "
                        + "ccCvv VARCHAR(5))"
                );

                conn.createStatement().execute(
                        "CREATE TABLE IF NOT EXISTS favorite_products ("
                        + "username VARCHAR(50), "
                        + "product_name VARCHAR(100), "
                        + "PRIMARY KEY (username, product_name), "
                        + "FOREIGN KEY (username) REFERENCES users(username))"
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.h2.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("H2 Driver not found", e);
        }
    }

    public static boolean registerUser(User user) {
        String sql = "INSERT INTO users (username, name, surname, date_of_birth, password, email, home_address, work_address, ccNum,ccExpDate,ccCvv) VALUES (?, ?, ?, ?, ?, ?, ?, ?,?,?,?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getName());
            stmt.setString(3, user.getSurname());
            stmt.setDate(4, new java.sql.Date(user.getDateOfBirth().getTime()));
            stmt.setString(5, user.getPassword());
            stmt.setString(6, user.getEmail());
            stmt.setString(7, user.getHomeAddress());
            stmt.setString(8, user.getWorkAddress());
            stmt.setString(9, user.getCreditCard().getCardNumber());
            stmt.setString(10, user.getCreditCard().getExpiryDate());
            stmt.setString(11, user.getCreditCard().getCvv());

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean loginUser(String username, String password) {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            String query = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            boolean success = rs.next();
            rs.close();
            pstmt.close();
            conn.close();

            return success;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static User getUserByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";

        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String ccExpDateStr = rs.getString("ccExpDate");

                CreditCard creditCard = new CreditCard(
                        rs.getString("ccNum"),
                        rs.getString("name") + " " + rs.getString("surname"),
                        ccExpDateStr,
                        rs.getString("ccCvv")
                );

                return new User(
                        rs.getString("username"),
                        rs.getString("name"),
                        rs.getString("surname"),
                        rs.getDate("date_of_birth"),
                        rs.getString("password"),
                        rs.getString("email"),
                        rs.getString("home_address"),
                        rs.getString("work_address"),
                        creditCard
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static boolean addFavoriteProduct(String username, String productName) {
        String sql = "INSERT INTO favorite_products (username, product_name) VALUES (?, ?)";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, productName);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<String> getFavoriteProducts(String username) {
        List<String> favorites = new ArrayList<>();
        String sql = "SELECT product_name FROM favorite_products WHERE username = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                favorites.add(rs.getString("product_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return favorites;
    }

    public static boolean isProductInFavorites(String username, String productName) {
        String sql = "SELECT * FROM favorite_products WHERE username = ? AND product_name = ?";

        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, productName);

            ResultSet rs = stmt.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
