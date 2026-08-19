package org.example.dao;

import org.example.model.Question;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuestionDAO {
    private final DBConnection dbConnection = new DBConnection();

    public void addQuestion(Question q) {
        String sql = "INSERT INTO questions (book_id, customer_id, seller_id, question_text, question_date) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, q.getBookId());
            pstmt.setInt(2, q.getCustomerId());
            pstmt.setObject(3, q.getSellerId());
            pstmt.setString(4, q.getQuestionText());
            pstmt.setDate(5, q.getQuestionDate());
            pstmt.executeUpdate();
            System.out.println("Başarılı: Soru eklendi.");

        } catch (SQLException e) {
            System.out.println("Ekleme hatası: " + e.getMessage());
        }
    }

    public void answerQuestion(int questionId, String answerText, Date answerDate) {
        String sql = "UPDATE questions SET answer_text = ?, answer_date = ? WHERE question_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, answerText);
            pstmt.setDate(2, answerDate);
            pstmt.setInt(3, questionId);
            pstmt.executeUpdate();
            System.out.println("Başarılı: Soru cevaplandı.");

        } catch (SQLException e) {
            System.out.println("Cevaplama hatası: " + e.getMessage());
        }
    }

    // bir kitabın tüm sorularını getir (kitap detay sayfası için)
    public List<Question> getQuestionsByBook(int bookId) {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT q.*, c.customer_name FROM questions q " +
                "JOIN customers c ON q.customer_id = c.customer_id " +
                "WHERE q.book_id = ? ORDER BY q.question_date DESC";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, bookId);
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

    // bir satıcıya gelen tüm soruları getir (satıcı paneli için)
    public List<Question> getQuestionsBySeller(int sellerId) {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT q.*, c.customer_name, b.book_name FROM questions q " +
                "JOIN customers c ON q.customer_id = c.customer_id " +
                "JOIN books b ON q.book_id = b.book_id " +
                "WHERE q.seller_id = ? ORDER BY q.question_date DESC";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, sellerId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Question q = mapRow(rs);
                    q.setBookName(rs.getString("book_name"));
                    list.add(q);
                }
            }
        } catch (SQLException e) {
            System.out.println("Listeleme hatası: " + e.getMessage());
        }
        return list;
    }

    public Question getQuestionById(int questionId) {
        String sql = "SELECT q.*, c.customer_name FROM questions q " +
                "JOIN customers c ON q.customer_id = c.customer_id " +
                "WHERE q.question_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, questionId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Getirme hatası: " + e.getMessage());
        }
        return null;
    }

    private Question mapRow(ResultSet rs) throws SQLException {
        Question q = new Question();
        q.setQuestionId(rs.getInt("question_id"));
        q.setBookId(rs.getInt("book_id"));
        q.setCustomerId(rs.getInt("customer_id"));
        q.setSellerId((Integer) rs.getObject("seller_id"));
        q.setQuestionText(rs.getString("question_text"));
        q.setAnswerText(rs.getString("answer_text"));
        q.setQuestionDate(rs.getDate("question_date"));
        q.setAnswerDate(rs.getDate("answer_date"));
        q.setCustomerName(rs.getString("customer_name"));
        return q;
    }
}