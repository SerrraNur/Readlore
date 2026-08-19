package org.example.dao;

import org.example.model.Admin;
import java.sql.*;

public class AdminDAO {
    private final DBConnection dbConnection = new DBConnection();

    public Admin login(String username, String password) {
        String sql = "SELECT * FROM admins WHERE username = ? AND password = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Admin admin = new Admin();
                    admin.setAdminId(rs.getInt("admin_id"));
                    admin.setUsername(rs.getString("username"));
                    admin.setPassword(rs.getString("password"));
                    return admin;
                }
            }

        } catch (SQLException e) {
            System.out.println("Giriş hatası: " + e.getMessage());
        }
        return null;
    }
}