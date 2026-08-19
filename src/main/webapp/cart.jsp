<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.Map" %>
<%@ page import="org.example.web.CartItem" %>
<%
    Map<Integer, CartItem> cart = (Map<Integer, CartItem>) request.getAttribute("cart");
    double total = 0;
    for (CartItem item : cart.values()) total += item.getSubtotal();
%>
<!DOCTYPE html>
<html>
<head>
    <title>Sepetim</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="header.jsp" %>

<div class="page-wrap" style="max-width: 700px;">
    <div class="section-title">Sepetim</div>

    <% if (request.getAttribute("checkoutError") != null) { %>
        <p class="error"><%= request.getAttribute("checkoutError") %></p>
    <% } %>

    <p><a href="catalog">Kataloğa Dön</a></p>

    <% if (cart.isEmpty()) { %>
        <div class="card-box"><p>Sepetiniz boş.</p></div>
    <% } else { %>
        <div class="card-box">
            <table>
                <tr><th>Kitap</th><th>Adet</th><th>Birim Fiyat</th><th>Ara Toplam</th><th></th></tr>
                <% for (CartItem item : cart.values()) { %>
                <tr>
                    <td><%= item.getBookName() %></td>
                    <td><%= item.getQuantity() %></td>
                    <td><%= item.getUnitPrice() %> ₺</td>
                    <td><%= item.getSubtotal() %> ₺</td>
                    <td><a href="cart?action=remove&bookId=<%= item.getBookId() %>">Kaldır</a></td>
                </tr>
                <% } %>
            </table>
            <h3 style="text-align:right; margin-top:16px;">Toplam: <%= total %> ₺</h3>
            <form action="cart" method="get">
                <input type="hidden" name="action" value="checkout">
                <button type="submit">Siparişi Onayla</button>
            </form>
        </div>
    <% } %>
</div>
</body>
</html>