<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Order" %>
<%@ page import="org.example.model.OrderDetail" %>
<%
    List<Order> orders = (List<Order>) request.getAttribute("orders");
    List<OrderDetail> allDetails = (List<OrderDetail>) request.getAttribute("details");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Siparişlerim</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
    <%@ include file="header.jsp" %>

    <div class="page-wrap" style="max-width: 700px;">
        <div class="section-title">Siparişlerim</div>

        <% if (orders.isEmpty()) { %>
            <p>Henüz bir siparişiniz yok.</p>
        <% } else { %>
            <% for (Order o : orders) { %>
                <div class="card-box">
                    <b>Sipariş #<%= o.getOrderId() %></b> — <%= o.getOrderDate() %>
                    <p style="color:#8ea2ff; font-weight:600;">Toplam: <%= o.getTotalPrice() %> ₺</p>
                    <% for (OrderDetail d : allDetails) {
                        if (d.getOrderId() == o.getOrderId()) { %>
                            <div style="font-size:13px; color:#c5c8d0;">
                                Kitap #<%= d.getBookId() %> — <%= d.getQuantity() %> adet x <%= d.getUnitPrice() %> ₺
                            </div>
                    <%  } } %>
                </div>
            <% } %>
        <% } %>
    </div>
</body>
</html>