package org.example.dao;

import org.example.model.Author;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuthorDAO {
    private final DBConnection dbConnection = new DBConnection();

    public void addAuthor(Author author) {
        String sql = "INSERT INTO authors (author_id, author_name) VALUES (?, ?)";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, author.getAuthorId());
            pstmt.setString(2, author.getAuthorName());
            pstmt.executeUpdate();
            System.out.println("Başarılı: Yeni yazar eklendi.");

        } catch (SQLException e) {
            System.out.println("Ekleme hatası: " + e.getMessage());
        }
    }

    public void updateAuthor(Author author) {
        String sql = "UPDATE authors SET author_name = ? WHERE author_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, author.getAuthorName());
            pstmt.setInt(2, author.getAuthorId());

            int sonuc = pstmt.executeUpdate();
            System.out.println(sonuc > 0 ? "Başarılı: Yazar güncellendi." : "Uyarı: Güncellenecek ID bulunamadı.");

        } catch (SQLException e) {
            System.out.println("Güncelleme hatası: " + e.getMessage());
        }
    }

    public void deleteAuthor(int authorId) {
        String sql = "DELETE FROM authors WHERE author_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, authorId);
            int sonuc = pstmt.executeUpdate();
            System.out.println(sonuc > 0 ? "Başarılı: Yazar silindi." : "Uyarı: Silinecek ID bulunamadı.");

        } catch (SQLException e) {
            System.out.println("Silme hatası: " + e.getMessage());
        }
    }

    public List<Author> getAllAuthors() {
        List<Author> list = new ArrayList<>();
        String sql = "SELECT * FROM authors";
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Author author = new Author();
                author.setAuthorId(rs.getInt("author_id"));
                author.setAuthorName(rs.getString("author_name"));
                list.add(author);
            }

        } catch (SQLException e) {
            System.out.println("Listeleme hatası: " + e.getMessage());
        }
        return list;
    }
}