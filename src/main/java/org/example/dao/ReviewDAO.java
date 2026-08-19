package org.example.dao;

import org.example.model.Review;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReviewDAO {
    private final DBConnection dbConnection = new DBConnection();

    public void addReview(Review review) {
        String sql = "INSERT INTO reviews (customer_id, book_id, rating, comment, review_date) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, review.getCustomerId());
            pstmt.setInt(2, review.getBookId());
            pstmt.setInt(3, review.getRating());
            pstmt.setString(4, review.getComment());
            pstmt.setDate(5, review.getReviewDate());
            pstmt.executeUpdate();
            System.out.println("Başarılı: Yorum eklendi.");

        } catch (SQLException e) {
            System.out.println("Ekleme hatası: " + e.getMessage());
        }
    }

    // bir kitabın tüm yorumlarını, yazan müşterinin adıyla birlikte getir
    public List<Review> getReviewsByBook(int bookId) {
        List<Review> list = new ArrayList<>();
        String sql = "SELECT r.*, c.customer_name, c.customer_surname " +
                "FROM reviews r JOIN customers c ON r.customer_id = c.customer_id " +
                "WHERE r.book_id = ? ORDER BY r.review_date DESC";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, bookId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Review review = new Review();
                    review.setReviewId(rs.getInt("review_id"));
                    review.setCustomerId(rs.getInt("customer_id"));
                    review.setBookId(rs.getInt("book_id"));
                    review.setRating(rs.getInt("rating"));
                    review.setComment(rs.getString("comment"));
                    review.setReviewDate(rs.getDate("review_date"));
                    review.setCustomerName(rs.getString("customer_name") + " " + rs.getString("customer_surname"));
                    list.add(review);
                }
            }
        } catch (SQLException e) {
            System.out.println("Listeleme hatası: " + e.getMessage());
        }
        return list;
    }

    // müşteri bu kitabı satın almış mı (order_details + orders join)
    public boolean hasPurchased(int customerId, int bookId) {
        String sql = "SELECT 1 FROM orders o " +
                "JOIN order_details od ON o.order_id = od.order_id " +
                "WHERE o.customer_id = ? AND od.book_id = ? LIMIT 1";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, customerId);
            pstmt.setInt(2, bookId);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Kontrol hatası: " + e.getMessage());
        }
        return false;
    }

    // müşteri bu kitaba daha önce yorum yapmış mı
    public boolean hasReviewed(int customerId, int bookId) {
        String sql = "SELECT 1 FROM reviews WHERE customer_id = ? AND book_id = ? LIMIT 1";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, customerId);
            pstmt.setInt(2, bookId);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Kontrol hatası: " + e.getMessage());
        }
        return false;
    }

    // ortalama puan
    public double getAverageRating(int bookId) {
        String sql = "SELECT AVG(rating) AS avgRating FROM reviews WHERE book_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, bookId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("avgRating");
                }
            }
        } catch (SQLException e) {
            System.out.println("Ortalama hesaplama hatası: " + e.getMessage());
        }
        return 0;
    }
}