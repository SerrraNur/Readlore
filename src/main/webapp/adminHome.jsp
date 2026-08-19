<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.example.model.Admin" %>
<%
    Admin admin = (Admin) session.getAttribute("admin");
    if (admin == null) {
        response.sendRedirect("login");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Paneli</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
    <%@ include file="adminHeader.jsp" %>

    <div class="page-wrap">
        <div class="hero">
            <h1>Admin Paneline Hoş Geldiniz, <%= admin.getUsername() %></h1>
            <p>Kitapları, kategorileri, yazarları ve satıcı başvurularını buradan yönetebilirsiniz.</p>
        </div>

        <div class="section-title">Yönetim Panelleri</div>
        <div class="product-grid">
            <a href="books" class="product-card">
                <div class="cover"></div>
                <div class="name">Kitaplar</div>
                <div class="price">Yönet &rarr;</div>
            </a>
            <a href="categories" class="product-card">
                <div class="cover"></div>
                <div class="name">Kategoriler</div>
                <div class="price">Yönet &rarr;</div>
            </a>
            <a href="authors" class="product-card">
                <div class="cover"></div>
                <div class="name">Yazarlar</div>
                <div class="price">Yönet &rarr;</div>
            </a>
            <a href="publishers" class="product-card">
                <div class="cover"></div>
                <div class="name">Yayınevleri</div>
                <div class="price">Yönet &rarr;</div>
            </a>
            <a href="adminSellers" class="product-card">
                <div class="cover"></div>
                <div class="name">Satıcı Başvuruları</div>
                <div class="price">İncele &rarr;</div>
            </a>
        </div>
    </div>
</body>
</html>