<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Book" %>
<%
    List<Book> books = (List<Book>) request.getAttribute("books");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Kitaplar</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="adminHeader.jsp" %>

<div class="page-wrap">
    <div class="section-title">Kitap Listesi</div>
    <p><a href="books?action=new">+ Yeni Kitap Ekle</a></p>

    <div class="card-box">
        <table>
            <tr>
                <th>ID</th>
                <th>Ad</th>
                <th>Stok</th>
                <th>Fiyat</th>
                <th>İşlemler</th>
            </tr>
            <% for (Book b : books) { %>
            <tr>
                <td><%= b.getBookId() %></td>
                <td><%= b.getBookName() %></td>
                <td><%= b.getStockQuantity() %></td>
                <td><%= b.getPrice() %> ₺</td>
                <td>
                    <a href="books?action=edit&id=<%= b.getBookId() %>">Düzenle</a> |
                    <a href="books?action=delete&id=<%= b.getBookId() %>"
                       onclick="return confirm('Silmek istediğinize emin misiniz?')">Sil</a>
                </td>
            </tr>
            <% } %>
        </table>
    </div>

    <p><a href="adminHome.jsp">Admin Anasayfaya Dön</a></p>
</div>
</body>
</html>