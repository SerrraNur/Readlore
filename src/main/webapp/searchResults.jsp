<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Book" %>
<%
    List<Book> books = (List<Book>) request.getAttribute("books");
    String searchQuery = (String) request.getAttribute("searchQuery");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Arama Sonuçları</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="header.jsp" %>

<div class="page-wrap" style="max-width: 1200px;">
    <div class="section-title">"<%= searchQuery %>" için <%= books.size() %> sonuç bulundu</div>

    <% if (books.isEmpty()) { %>
        <div class="card-box"><p>Sonuç bulunamadı.</p></div>
    <% } else { %>
        <div class="product-grid">
            <% for (Book b : books) { %>
            <a href="bookDetail?id=<%= b.getBookId() %>" class="product-card">
                <div class="book-cover-mini"><%= b.getBookName().substring(0, Math.min(2, b.getBookName().length())).toUpperCase() %></div>
                <div class="name"><%= b.getBookName() %></div>
                <div class="price"><%= b.getPrice() %> ₺</div>
            </a>
            <% } %>
        </div>
    <% } %>
</div>
</body>
</html>