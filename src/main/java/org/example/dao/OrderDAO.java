package org.example.dao;

import org.example.model.Order;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {
    private final DBConnection dbConnection = new DBConnection();

    public void addOrder(Order order) {
        String sql = "INSERT INTO orders (order_id, customer_id, order_date, total_price) VALUES (?, ?, ?, ?)";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, order.getOrderId());
            pstmt.setObject(2, order.getCustomerId());
            pstmt.setDate(3, order.getOrderDate());
            pstmt.setDouble(4, order.getTotalPrice());
            pstmt.executeUpdate();
            System.out.println("Başarılı: Yeni sipariş eklendi.");

        } catch (SQLException e) {
            System.out.println("Ekleme hatası: " + e.getMessage());
        }
    }

    public void updateOrder(Order order) {
        String sql = "UPDATE orders SET customer_id = ?, order_date = ?, total_price = ? WHERE order_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setObject(1, order.getCustomerId());
            pstmt.setDate(2, order.getOrderDate());
            pstmt.setDouble(3, order.getTotalPrice());
            pstmt.setInt(4, order.getOrderId());

            int sonuc = pstmt.executeUpdate();
            System.out.println(sonuc > 0 ? "Başarılı: Sipariş güncellendi." : "Uyarı: Güncellenecek ID bulunamadı.");

        } catch (SQLException e) {
            System.out.println("Güncelleme hatası: " + e.getMessage());
        }
    }

    public void deleteOrder(int orderId) {
        String sql = "DELETE FROM orders WHERE order_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, orderId);
            int sonuc = pstmt.executeUpdate();
            System.out.println(sonuc > 0 ? "Başarılı: Sipariş silindi." : "Uyarı: Silinecek ID bulunamadı.");

        } catch (SQLException e) {
            System.out.println("Silme hatası: " + e.getMessage());
        }
    }

    public List<Order> getAllOrders() {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT * FROM orders";
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Order order = new Order();
                order.setOrderId(rs.getInt("order_id"));
                order.setCustomerId((Integer) rs.getObject("customer_id"));
                order.setOrderDate(rs.getDate("order_date"));
                order.setTotalPrice(rs.getDouble("total_price"));
                list.add(order);
            }

        } catch (SQLException e) {
            System.out.println("Listeleme hatası: " + e.getMessage());
        }
        return list;
    }
}