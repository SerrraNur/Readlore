package org.example.dao;

import org.example.model.Book;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {
    private final DBConnection dbConnection = new DBConnection();

    public void addBook(Book book) {
        String sql = "INSERT INTO books (book_name, author_id, category_id, publisher_id, " +
                "page_count, stock_quantity, price, description, seller_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, book.getBookName());
            pstmt.setObject(2, book.getAuthorId());
            pstmt.setObject(3, book.getCategoryId());
            pstmt.setObject(4, book.getPublisherId());
            pstmt.setObject(5, book.getPageCount());
            pstmt.setObject(6, book.getStockQuantity());
            pstmt.setDouble(7, book.getPrice());
            pstmt.setString(8, book.getDescription());
            pstmt.setObject(9, book.getSellerId());

            pstmt.executeUpdate();

            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int newId = generatedKeys.getInt(1);
                    System.out.println("Başarılı: Yeni kitap eklendi. ID: " + newId);
                }
            }

        } catch (SQLException e) {
            System.out.println("Ekleme hatası: " + e.getMessage());
        }
    }

    // 2. GÜNCELLEME
    public void updateBook(Book book) {
        String sql = "UPDATE books SET book_name = ?, author_id = ?, category_id = ?, " +
                "publisher_id = ?, page_count = ?, stock_quantity = ?, price = ?, description = ?, seller_id = ? " +
                "WHERE book_id = ?";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, book.getBookName());
            pstmt.setObject(2, book.getAuthorId());
            pstmt.setObject(3, book.getCategoryId());
            pstmt.setObject(4, book.getPublisherId());
            pstmt.setObject(5, book.getPageCount());
            pstmt.setObject(6, book.getStockQuantity());
            pstmt.setDouble(7, book.getPrice());
            pstmt.setString(8, book.getDescription());
            pstmt.setObject(9, book.getSellerId());
            pstmt.setInt(10, book.getBookId());

            int sonuc = pstmt.executeUpdate();
            if (sonuc > 0) {
                System.out.println("Başarılı: Kitap güncellendi.");
            } else {
                System.out.println("Uyarı: Güncellenecek ID bulunamadı.");
            }

        } catch (SQLException e) {
            System.out.println("Güncelleme hatası: " + e.getMessage());
        }
    }

    // 3. SİLME
    public void deleteBook(int bookId) {
        String sql = "DELETE FROM books WHERE book_id = ?";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, bookId);

            int sonuc = pstmt.executeUpdate();
            if (sonuc > 0) {
                System.out.println("Başarılı: Kitap silindi.");
            } else {
                System.out.println("Uyarı: Silinecek ID bulunamadı.");
            }

        } catch (SQLException e) {
            System.out.println("Silme hatası: " + e.getMessage());
        }
    }

    // 4. LİSTELEME (ve MAPLEME)
    public List<Book> getAllBooks() {
        List<Book> bookList = new ArrayList<>();
        String sql = "SELECT * FROM books";

        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Book book = new Book();
                book.setBookId(rs.getInt("book_id"));
                book.setBookName(rs.getString("book_name"));
                book.setAuthorId((Integer) rs.getObject("author_id"));
                book.setCategoryId((Integer) rs.getObject("category_id"));
                book.setPublisherId((Integer) rs.getObject("publisher_id"));
                book.setPageCount((Integer) rs.getObject("page_count"));
                book.setStockQuantity((Integer) rs.getObject("stock_quantity"));
                book.setPrice(rs.getDouble("price"));
                book.setDescription(rs.getString("description"));
                book.setSellerId((Integer) rs.getObject("seller_id"));

                bookList.add(book);
            }

        } catch (SQLException e) {
            System.out.println("Listeleme hatası: " + e.getMessage());
        }

        return bookList;
    }

    // 5. TEK KİTAP GETİR
    public Book getBookById(int bookId) {
        String sql = "SELECT * FROM books WHERE book_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, bookId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Book book = new Book();
                    book.setBookId(rs.getInt("book_id"));
                    book.setBookName(rs.getString("book_name"));
                    book.setAuthorId((Integer) rs.getObject("author_id"));
                    book.setCategoryId((Integer) rs.getObject("category_id"));
                    book.setPublisherId((Integer) rs.getObject("publisher_id"));
                    book.setPageCount((Integer) rs.getObject("page_count"));
                    book.setStockQuantity((Integer) rs.getObject("stock_quantity"));
                    book.setPrice(rs.getDouble("price"));
                    book.setDescription(rs.getString("description"));
                    book.setSellerId((Integer) rs.getObject("seller_id"));
                    return book;
                }
            }
        } catch (SQLException e) {
            System.out.println("Getirme hatası: " + e.getMessage());
        }
        return null;
    }

    // 6. SATICIYA GÖRE LİSTELEME (satıcı sadece kendi kitaplarını görsün diye)
    public List<Book> getBooksBySeller(int sellerId) {
        List<Book> bookList = new ArrayList<>();
        String sql = "SELECT * FROM books WHERE seller_id = ?";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, sellerId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Book book = new Book();
                    book.setBookId(rs.getInt("book_id"));
                    book.setBookName(rs.getString("book_name"));
                    book.setAuthorId((Integer) rs.getObject("author_id"));
                    book.setCategoryId((Integer) rs.getObject("category_id"));
                    book.setPublisherId((Integer) rs.getObject("publisher_id"));
                    book.setPageCount((Integer) rs.getObject("page_count"));
                    book.setStockQuantity((Integer) rs.getObject("stock_quantity"));
                    book.setPrice(rs.getDouble("price"));
                    book.setDescription(rs.getString("description"));
                    book.setSellerId((Integer) rs.getObject("seller_id"));
                    bookList.add(book);
                }
            }

        } catch (SQLException e) {
            System.out.println("Listeleme hatası: " + e.getMessage());
        }

        return bookList;
    }
    public List<Book> getBestSellers(int limit) {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT b.*, SUM(od.quantity) AS total_sold FROM books b " +
                "JOIN order_details od ON b.book_id = od.book_id " +
                "GROUP BY b.book_id ORDER BY total_sold DESC LIMIT ?";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, limit);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Book book = new Book();
                    book.setBookId(rs.getInt("book_id"));
                    book.setBookName(rs.getString("book_name"));
                    book.setAuthorId((Integer) rs.getObject("author_id"));
                    book.setCategoryId((Integer) rs.getObject("category_id"));
                    book.setPublisherId((Integer) rs.getObject("publisher_id"));
                    book.setPageCount((Integer) rs.getObject("page_count"));
                    book.setStockQuantity((Integer) rs.getObject("stock_quantity"));
                    book.setPrice(rs.getDouble("price"));
                    book.setDescription(rs.getString("description"));
                    book.setSellerId((Integer) rs.getObject("seller_id"));
                    list.add(book);
                }
            }
        } catch (SQLException e) {
            System.out.println("Çok satanlar hatası: " + e.getMessage());
        }
        return list;
    }
    public void decreaseStock(int bookId, int quantity) {
        String sql = "UPDATE books SET stock_quantity = stock_quantity - ? WHERE book_id = ? AND stock_quantity >= ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, quantity);
            pstmt.setInt(2, bookId);
            pstmt.setInt(3, quantity);

            int sonuc = pstmt.executeUpdate();
            if (sonuc > 0) {
                System.out.println("Başarılı: Stok düşürüldü. Kitap ID: " + bookId + ", Miktar: " + quantity);
            } else {
                System.out.println("Uyarı: Stok yetersiz veya kitap bulunamadı. Kitap ID: " + bookId);
            }

        } catch (SQLException e) {
            System.out.println("Stok güncelleme hatası: " + e.getMessage());
        }
    }
}