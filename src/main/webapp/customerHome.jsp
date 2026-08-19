<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="org.example.model.Customer" %>
<%
    Customer customer = (Customer) session.getAttribute("customer");
    if (customer == null) {
        response.sendRedirect("login");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>E-Kitap | Anasayfa</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
    <%@ include file="header.jsp" %>

    <div class="page-wrap">
        <div class="hero">
            <h1>Hoş geldin, <%= customer.getCustomerName() %> &#128075;</h1>
            <p>Binlerce kitap arasından favorilerini keşfet, sepete ekle, kapına gelsin.</p>
            <a href="catalog" class="btn-primary">Kitaplara Göz At</a>
        </div>

        <div class="section-title">Neler Yapabilirsin?</div>
        <div class="product-grid">
            <a href="catalog" class="product-card">
                <div class="cover">&#128218;</div>
                <div class="name">Kitap Kataloğu</div>
                <div class="price">Göz At →</div>
            </a>
            <a href="cart" class="product-card">
                <div class="cover">&#128722;</div>
                <div class="name">Sepetim</div>
                <div class="price">Görüntüle →</div>
            </a>
            <a href="customerOrders" class="product-card">
                <div class="cover">&#128230;</div>
                <div class="name">Siparişlerim</div>
                <div class="price">Takip Et →</div>
            </a>
            <a href="customerProfile.jsp" class="product-card">
               <div class="cover">&#128100;</div>
               <div class="name">Hesabım</div>
                <div class="price">Düzenle →</div>
            </a>
        </div>
    </div>
</body>
</html>