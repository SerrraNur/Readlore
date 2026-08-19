<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.example.model.Seller" %>
<%
    Seller seller = (Seller) session.getAttribute("seller");
    if (seller == null) {
        response.sendRedirect("login");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Satıcı Paneli</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="sellerHeader.jsp" %>

<div class="page-wrap">
    <div class="hero">
        <h1>Satıcı Paneli &mdash; <%= seller.getSellerName() %></h1>
        <p><%= seller.getCompanyName() != null ? seller.getCompanyName() : "" %></p>
    </div>

    <div class="section-title">Yönetim</div>
    <div class="product-grid">
        <a href="sellerBooks" class="product-card">
            <div class="cover"></div>
            <div class="name">Kitaplarım</div>
            <div class="price">Yönet &rarr;</div>
        </a>
        <a href="sellerQuestions" class="product-card">
            <div class="cover"></div>
            <div class="name">Gelen Sorular</div>
            <div class="price">Cevapla &rarr;</div>
        </a>
    </div>
</div>
</body>
</html>