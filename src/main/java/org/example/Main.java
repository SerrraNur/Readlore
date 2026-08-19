package org.example;

import org.example.dao.BookDAO;
import org.example.dao.CategoryDAO;
import org.example.model.Book;
import org.example.model.Category;

import java.sql.*;
import java.util.List;

public class Main {

    private static final String URL = "jdbc:mysql://localhost:3306/e_book";
    private static final String USER = "root";
    private static final String PASSWORD = "Serra1967.";

    public static void main(String[] args) {
        // Eski test metodu, hâlâ kullanılabilir
        printTableData("categories");

        System.out.println("----------------------------------------");

        // BookDAO testi
        BookDAO bookDao = new BookDAO();

        // Listeleme testi
        List<Book> books = bookDao.getAllBooks();
        for (Book b : books) {
            System.out.println(b.getBookId() + " - " + b.getBookName() + " - " + b.getPrice() + "TL");
        }
    }

    public static void printTableData(String tableName) {
        String query = "SELECT * FROM " + tableName;

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();

            for (int i = 1; i <= columnCount; i++) {
                System.out.print(meta.getColumnName(i) + "\t");
            }
            System.out.println();

            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(rs.getString(i) + "\t");
                }
                System.out.println();
            }

        } catch (SQLException e) {
            System.out.println("Hata olustu: " + e.getMessage());
        }
    }
}