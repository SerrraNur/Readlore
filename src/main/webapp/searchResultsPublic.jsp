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
    <nav class="topbar">
        <a href="index.jsp" class="topbar-logo">E-Kitap</a>
        <form action="search" method="get" class="topbar-search">
            <input type="text" name="query" value="<%= searchQuery %>" placeholder="Kitap, yazar veya yayınevi ara...">
            <button type="submit">Ara</button>
        </form>
        <div class="topbar-auth">
            <a href="login" class="btn-login">Giriş Yap</a>
            <a href="registerChoice.jsp" class="btn-register">Kayıt Ol</a>
        </div>
    </nav>

    <div class="page-wrap" style="max-width: 1200px;">
        <div class="section-title">"<%= searchQuery %>" için <%= books.size() %> sonuç bulundu</div>

        <% if (books.isEmpty()) { %>
            <div class="card-box"><p>Sonuç bulunamadı.</p></div>
        <% } else { %>
            <div class="product-grid">
                <% for (Book b : books) { %>
                <a href="login" class="product-card">
                    <div class="book-cover-mini"><%= b.getBookName().substring(0, Math.min(2, b.getBookName().length())).toUpperCase() %></div>
                    <div class="name"><%= b.getBookName() %></div>
                    <div class="price"><%= b.getPrice() %> ₺</div>
                </a>
                <% } %>
            </div>
            <p style="text-align:center; color:#a0a4ae; font-size:13px; margin-top:16px;">
                Satın almak için <a href="login">giriş yapın</a>.
            </p>
        <% } %>
    </div>
</body>
</html>