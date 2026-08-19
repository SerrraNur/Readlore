package org.example.dao;

import org.example.model.Publisher;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PublisherDAO {
    private final DBConnection dbConnection = new DBConnection();

    public void addPublisher(Publisher publisher) {
        String sql = "INSERT INTO publishers (publisher_id, publisher_name) VALUES (?, ?)";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, publisher.getPublisherId());
            pstmt.setString(2, publisher.getPublisherName());
            pstmt.executeUpdate();
            System.out.println("Başarılı: Yeni yayınevi eklendi.");

        } catch (SQLException e) {
            System.out.println("Ekleme hatası: " + e.getMessage());
        }
    }

    public void updatePublisher(Publisher publisher) {
        String sql = "UPDATE publishers SET publisher_name = ? WHERE publisher_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, publisher.getPublisherName());
            pstmt.setInt(2, publisher.getPublisherId());

            int sonuc = pstmt.executeUpdate();
            System.out.println(sonuc > 0 ? "Başarılı: Yayınevi güncellendi." : "Uyarı: Güncellenecek ID bulunamadı.");

        } catch (SQLException e) {
            System.out.println("Güncelleme hatası: " + e.getMessage());
        }
    }

    public void deletePublisher(int publisherId) {
        String sql = "DELETE FROM publishers WHERE publisher_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, publisherId);
            int sonuc = pstmt.executeUpdate();
            System.out.println(sonuc > 0 ? "Başarılı: Yayınevi silindi." : "Uyarı: Silinecek ID bulunamadı.");

        } catch (SQLException e) {
            System.out.println("Silme hatası: " + e.getMessage());
        }
    }

    public List<Publisher> getAllPublishers() {
        List<Publisher> list = new ArrayList<>();
        String sql = "SELECT * FROM publishers";
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Publisher publisher = new Publisher();
                publisher.setPublisherId(rs.getInt("publisher_id"));
                publisher.setPublisherName(rs.getString("publisher_name"));
                list.add(publisher);
            }

        } catch (SQLException e) {
            System.out.println("Listeleme hatası: " + e.getMessage());
        }
        return list;
    }
}