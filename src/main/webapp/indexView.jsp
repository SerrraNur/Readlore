<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="org.example.model.Book" %>
<%@ page import="org.example.model.Customer" %>
<%
    List<Book> bestSellers = (List<Book>) request.getAttribute("bestSellers");
    Customer customer = (Customer) session.getAttribute("customer");

    int cartCount = 0;
    Object cartObj = session.getAttribute("cart");
    if (cartObj instanceof Map) {
        for (Object v : ((Map<?,?>) cartObj).values()) {
            cartCount += ((org.example.web.CartItem) v).getQuantity();
        }
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>E-Kitap</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
    <nav class="topbar">
        <a href="index.jsp" class="topbar-logo">E-Kitap</a>

        <form action="search" method="get" class="topbar-search">
            <input type="text" name="query" placeholder="Kitap, yazar veya yayınevi ara...">
            <button type="submit">Ara</button>
        </form>

        <div class="topbar-auth">
            <% if (customer != null) { %>
                <a href="cart" class="btn-login">
                    Sepetim<% if (cartCount > 0) { %> (<%= cartCount %>)<% } %>
                </a>
                <a href="customerProfile.jsp" class="btn-login">Hesabım</a>
                <a href="logout" class="btn-register">Çıkış</a>
            <% } else { %>
                <a href="login" class="btn-login">Giriş Yap</a>
                <a href="registerChoice.jsp" class="btn-register">Kayıt Ol</a>
            <% } %>
        </div>
    </nav>

    <div class="page-wrap" style="max-width: 1200px;">
        <div class="hero">
            <% if (customer != null) { %>
                <h1>Hoş geldin, <%= customer.getCustomerName() %></h1>
                <p>Favori kitaplarını keşfet, sepetine ekle, kapına gelsin.</p>
            <% } else { %>
                <h1>Binlerce Kitap, Tek Adreste</h1>
                <p>Favori kitaplarını keşfet, en uygun fiyatlarla sepetine ekle.</p>
            <% } %>
            <a href="catalog" class="btn-primary">Kitaplara Göz At</a>
        </div>

        <% if (!bestSellers.isEmpty()) { %>
            <div class="section-title">Çok Satan Kitaplar</div>
            <div class="product-grid">
                <% for (Book b : bestSellers) { %>
                <a href="<%= customer != null ? "bookDetail?id=" + b.getBookId() : "login" %>" class="product-card">
                    <span class="bestseller-badge">Çok Satan</span>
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