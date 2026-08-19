package org.example.dao;

import org.example.model.Seller;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SellerDAO {
    private final DBConnection dbConnection = new DBConnection();

    public Seller login(String username, String password) {
        // sadece onaylı (APPROVED) satıcılar giriş yapabilir
        String sql = "SELECT * FROM sellers WHERE username = ? AND password = ? AND status = 'APPROVED'";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Giriş hatası: " + e.getMessage());
        }
        return null;
    }

    // kayıt olurken şifre doğruysa ama onay bekliyorsa ayırt etmek için
    public Seller findByUsernameAndPassword(String username, String password) {
        String sql = "SELECT * FROM sellers WHERE username = ? AND password = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Arama hatası: " + e.getMessage());
        }
        return null;
    }

    public boolean usernameExists(String username) {
        String sql = "SELECT 1 FROM sellers WHERE username = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Kontrol hatası: " + e.getMessage());
        }
        return false;
    }

    public void register(Seller seller) {
        String sql = "INSERT INTO sellers (seller_name, username, password, company_name, tax_number, " +
                "phone_number, address, status) VALUES (?, ?, ?, ?, ?, ?, ?, 'PENDING')";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, seller.getSellerName());
            pstmt.setString(2, seller.getUsername());
            pstmt.setString(3, seller.getPassword());
            pstmt.setString(4, seller.getCompanyName());
            pstmt.setString(5, seller.getTaxNumber());
            pstmt.setString(6, seller.getPhoneNumber());
            pstmt.setString(7, seller.getAddress());
            pstmt.executeUpdate();
            System.out.println("Başarılı: Satıcı başvurusu alındı.");

        } catch (SQLException e) {
            System.out.println("Kayıt hatası: " + e.getMessage());
        }
    }

    public List<Seller> getPendingSellers() {
        return getSellersByStatus("PENDING");
    }

    public List<Seller> getAllSellers() {
        List<Seller> list = new ArrayList<>();
        String sql = "SELECT * FROM sellers";
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Listeleme hatası: " + e.getMessage());
        }
        return list;
    }

    private List<Seller> getSellersByStatus(String status) {
        List<Seller> list = new ArrayList<>();
        String sql = "SELECT * FROM sellers WHERE status = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, status);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Listeleme hatası: " + e.getMessage());
        }
        return list;
    }

    public void updateStatus(int sellerId, String status) {
        String sql = "UPDATE sellers SET status = ? WHERE seller_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, status);
            pstmt.setInt(2, sellerId);
            pstmt.executeUpdate();
            System.out.println("Başarılı: Satıcı durumu güncellendi -> " + status);

        } catch (SQLException e) {
            System.out.println("Güncelleme hatası: " + e.getMessage());
        }
    }

    private Seller mapRow(ResultSet rs) throws SQLException {
        Seller seller = new Seller();
        seller.setSellerId(rs.getInt("seller_id"));
        seller.setSellerName(rs.getString("seller_name"));
        seller.setUsername(rs.getString("username"));
        seller.setPassword(rs.getString("password"));
        seller.setCompanyName(rs.getString("company_name"));
        seller.setTaxNumber(rs.getString("tax_number"));
        seller.setPhoneNumber(rs.getString("phone_number"));
        seller.setAddress(rs.getString("address"));
        seller.setStatus(rs.getString("status"));
        return seller;
    }
}