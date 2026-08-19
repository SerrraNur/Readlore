<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.example.model.Seller" %>
<%
    Seller __seller = (Seller) session.getAttribute("seller");
%>
<nav class="navbar">
    <a href="sellerHome.jsp" class="navbar-logo">&#128218; E-Kitap Satıcı</a>
    <div class="navbar-links">
        <a href="sellerBooks">Kitaplarım</a>
        <a href="sellerQuestions">Gelen Sorular</a>
    </div>
    <div class="navbar-right">
        <span class="navbar-user"><%= __seller != null ? __seller.getSellerName() : "Satıcı" %></span>
        <a href="logout" class="navbar-logout">Çıkış</a>
    </div>
</nav>