package org.example.dao;

import org.example.model.Category;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {
    private final DBConnection dbConnection = new DBConnection();

    public void addCategory(Category category) {
        String sql = "INSERT INTO categories (category_id, category_name) VALUES (?, ?)";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, category.getCategoryId());
            pstmt.setString(2, category.getCategoryName());

            pstmt.executeUpdate();
            System.out.println("Başarılı: Yeni kategori eklendi.");

        } catch (SQLException e) {
            System.out.println("Ekleme hatası: " + e.getMessage());
        }
    }

    public void updateCategory(Category category) {
        String sql = "UPDATE categories SET category_name = ? WHERE category_id = ?";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, category.getCategoryName());
            pstmt.setInt(2, category.getCategoryId());

            int sonuc = pstmt.executeUpdate();
            if (sonuc > 0) {
                System.out.println("Başarılı: Kategori güncellendi.");
            } else {
                System.out.println("Uyarı: Güncellenecek ID bulunamadı.");
            }

        } catch (SQLException e) {
            System.out.println("Güncelleme hatası: " + e.getMessage());
        }
    }

    public void deleteCategory(int categoryId) {
        String sql = "DELETE FROM categories WHERE category_id = ?";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, categoryId);

            int sonuc = pstmt.executeUpdate();
            if (sonuc > 0) {
                System.out.println("Başarılı: Kategori silindi.");
            } else {
                System.out.println("Uyarı: Silinecek ID bulunamadı.");
            }

        } catch (SQLException e) {
            System.out.println("Silme hatası: " + e.getMessage());
        }
    }

    public List<Category> getAllCategories() {
        List<Category> categoryList = new ArrayList<>();
        String sql = "SELECT * FROM categories";

        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // Mapleme: her satırı bir Category nesnesine çeviriyoruz
                Category category = new Category();
                category.setCategoryId(rs.getInt("category_id"));
                category.setCategoryName(rs.getString("category_name"));

                categoryList.add(category);
            }

        } catch (SQLException e) {
            System.out.println("Listeleme hatası: " + e.getMessage());
        }

        return categoryList;
    }
}