package org.example.dao;

import org.example.model.OrderDetail;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDetailDAO {
    private final DBConnection dbConnection = new DBConnection();

    public void addOrderDetail(OrderDetail detail) {
        String sql = "INSERT INTO order_details (order_id, book_id, quantity, unit_price) VALUES (?, ?, ?, ?)";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, detail.getOrderId());
            pstmt.setInt(2, detail.getBookId());
            pstmt.setInt(3, detail.getQuantity());
            pstmt.setDouble(4, detail.getUnitPrice());
            pstmt.executeUpdate();
            System.out.println("Başarılı: Sipariş detayı eklendi.");

        } catch (SQLException e) {
            System.out.println("Ekleme hatası: " + e.getMessage());
        }
    }

    public void updateOrderDetail(OrderDetail detail) {
        String sql = "UPDATE order_details SET quantity = ?, unit_price = ? WHERE order_id = ? AND book_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, detail.getQuantity());
            pstmt.setDouble(2, detail.getUnitPrice());
            pstmt.setInt(3, detail.getOrderId());
            pstmt.setInt(4, detail.getBookId());

            int sonuc = pstmt.executeUpdate();
            System.out.println(sonuc > 0 ? "Başarılı: Sipariş detayı güncellendi." : "Uyarı: Güncellenecek kayıt bulunamadı.");

        } catch (SQLException e) {
            System.out.println("Güncelleme hatası: " + e.getMessage());
        }
    }

    public void deleteOrderDetail(int orderId, int bookId) {
        String sql = "DELETE FROM order_details WHERE order_id = ? AND book_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, orderId);
            pstmt.setInt(2, bookId);
            int sonuc = pstmt.executeUpdate();
            System.out.println(sonuc > 0 ? "Başarılı: Sipariş detayı silindi." : "Uyarı: Silinecek kayıt bulunamadı.");

        } catch (SQLException e) {
            System.out.println("Silme hatası: " + e.getMessage());
        }
    }

    public List<OrderDetail> getAllOrderDetails() {
        List<OrderDetail> list = new ArrayList<>();
        String sql = "SELECT * FROM order_details";
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                OrderDetail detail = new OrderDetail();
                detail.setOrderId(rs.getInt("order_id"));
                detail.setBookId(rs.getInt("book_id"));
                detail.setQuantity(rs.getInt("quantity"));
                detail.setUnitPrice(rs.getDouble("unit_price"));
                list.add(detail);
            }

        } catch (SQLException e) {
            System.out.println("Listeleme hatası: " + e.getMessage());
        }
        return list;
    }
}