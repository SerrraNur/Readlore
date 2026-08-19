package org.example.dao;

import org.example.model.Customer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {
    private final DBConnection dbConnection = new DBConnection();

    public void addCustomer(Customer customer) {
        String sql = "INSERT INTO customers (customer_id, customer_name, customer_surname, " +
                "phone_number, email, address) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, customer.getCustomerId());
            pstmt.setString(2, customer.getCustomerName());
            pstmt.setString(3, customer.getCustomerSurname());
            pstmt.setString(4, customer.getPhoneNumber());
            pstmt.setString(5, customer.getEmail());
            pstmt.setString(6, customer.getAddress());
            pstmt.executeUpdate();
            System.out.println("Başarılı: Yeni müşteri eklendi.");

        } catch (SQLException e) {
            System.out.println("Ekleme hatası: " + e.getMessage());
        }
    }

    public void updateCustomer(Customer customer) {
        String sql = "UPDATE customers SET customer_name = ?, customer_surname = ?, " +
                "phone_number = ?, email = ?, address = ? WHERE customer_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, customer.getCustomerName());
            pstmt.setString(2, customer.getCustomerSurname());
            pstmt.setString(3, customer.getPhoneNumber());
            pstmt.setString(4, customer.getEmail());
            pstmt.setString(5, customer.getAddress());
            pstmt.setInt(6, customer.getCustomerId());

            int sonuc = pstmt.executeUpdate();
            System.out.println(sonuc > 0 ? "Başarılı: Müşteri güncellendi." : "Uyarı: Güncellenecek ID bulunamadı.");

        } catch (SQLException e) {
            System.out.println("Güncelleme hatası: " + e.getMessage());
        }
    }

    public void deleteCustomer(int customerId) {
        String sql = "DELETE FROM customers WHERE customer_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, customerId);
            int sonuc = pstmt.executeUpdate();
            System.out.println(sonuc > 0 ? "Başarılı: Müşteri silindi." : "Uyarı: Silinecek ID bulunamadı.");

        } catch (SQLException e) {
            System.out.println("Silme hatası: " + e.getMessage());
        }
    }

    public List<Customer> getAllCustomers() {
        List<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM customers";
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Customer customer = new Customer();
                customer.setCustomerId(rs.getInt("customer_id"));
                customer.setCustomerName(rs.getString("customer_name"));
                customer.setCustomerSurname(rs.getString("customer_surname"));
                customer.setPhoneNumber(rs.getString("phone_number"));
                customer.setEmail(rs.getString("email"));
                customer.setAddress(rs.getString("address"));
                list.add(customer);
            }

        } catch (SQLException e) {
            System.out.println("Listeleme hatası: " + e.getMessage());
        }
        return list;
    }
    public Customer login(String email, String password) {
        String sql = "SELECT * FROM customers WHERE email = ? AND password = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Customer customer = new Customer();
                    customer.setCustomerId(rs.getInt("customer_id"));
                    customer.setCustomerName(rs.getString("customer_name"));
                    customer.setCustomerSurname(rs.getString("customer_surname"));
                    customer.setPhoneNumber(rs.getString("phone_number"));
                    customer.setEmail(rs.getString("email"));
                    customer.setAddress(rs.getString("address"));
                    customer.setPassword(rs.getString("password"));
                    return customer;
                }
            }

        } catch (SQLException e) {
            System.out.println("Giriş hatası: " + e.getMessage());
        }
        return null;
    }
    // Kayıt ol için: sıradaki customer_id'yi bul (AUTO_INCREMENT olmadığı için elle üretiyoruz)
    public int getNextCustomerId() {
        String sql = "SELECT MAX(customer_id) AS maxId FROM customers";
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                int maxId = rs.getInt("maxId");
                return maxId + 1; // tablo boşsa maxId 0 gelir, sonuç 1 olur
            }
        } catch (SQLException e) {
            System.out.println("ID üretme hatası: " + e.getMessage());
        }
        return 1;
    }

    // Kayıt ol sırasında email zaten kullanılıyor mu kontrolü
    public boolean emailExists(String email) {
        String sql = "SELECT 1 FROM customers WHERE email = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Kontrol hatası: " + e.getMessage());
        }
        return false;
    }

    // Şifremi unuttum: email + telefon eşleşiyor mu
    public Customer findByEmailAndPhone(String email, String phoneNumber) {
        String sql = "SELECT * FROM customers WHERE email = ? AND phone_number = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, phoneNumber);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Customer c = new Customer();
                    c.setCustomerId(rs.getInt("customer_id"));
                    c.setCustomerName(rs.getString("customer_name"));
                    c.setCustomerSurname(rs.getString("customer_surname"));
                    c.setPhoneNumber(rs.getString("phone_number"));
                    c.setEmail(rs.getString("email"));
                    c.setAddress(rs.getString("address"));
                    return c;
                }
            }
        } catch (SQLException e) {
            System.out.println("Arama hatası: " + e.getMessage());
        }
        return null;
    }

    // Şifre güncelleme
    public void updatePassword(int customerId, String newPassword) {
        String sql = "UPDATE customers SET password = ? WHERE customer_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newPassword);
            pstmt.setInt(2, customerId);
            pstmt.executeUpdate();
            System.out.println("Başarılı: Şifre güncellendi.");

        } catch (SQLException e) {
            System.out.println("Şifre güncelleme hatası: " + e.getMessage());
        }
    }
}