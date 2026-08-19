<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.example.model.Admin" %>
<%
    Admin __admin = (Admin) session.getAttribute("admin");
%>
<nav class="navbar">
    <a href="adminHome.jsp" class="navbar-logo">&#128218; E-Kitap Admin</a>
    <div class="navbar-links">
        <a href="books">Kitaplar</a>
        <a href="categories">Kategoriler</a>
        <a href="authors">Yazarlar</a>
        <a href="publishers">Yayınevleri</a>
        <a href="adminSellers">Satıcılar</a>
    </div>
    <div class="navbar-right">
        <span class="navbar-user"><%= __admin != null ? __admin.getUsername() : "Admin" %></span>
        <a href="logout" class="navbar-logout">Çıkış</a>
    </div>
</nav>