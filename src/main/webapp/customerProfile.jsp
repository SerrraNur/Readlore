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
    <title>Hesabım</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
    <%@ include file="header.jsp" %>

    <div class="page-wrap" style="max-width: 600px;">
        <div class="card-box">
            <div class="profile-header">
                <div class="profile-avatar"><%= customer.getCustomerName().substring(0,1).toUpperCase() %></div>
                <div class="profile-info">
                    <h2><%= customer.getCustomerName() %> <%= customer.getCustomerSurname() %></h2>
                    <p><%= customer.getEmail() %></p>
                </div>
            </div>

            <div class="info-row"><span>Telefon</span><span><%= customer.getPhoneNumber() != null ? customer.getPhoneNumber() : "-" %></span></div>
            <div class="info-row"><span>Adres</span><span><%= customer.getAddress() != null ? customer.getAddress() : "-" %></span></div>
            <div class="info-row"><span>Müşteri No</span><span>#<%= customer.getCustomerId() %></span></div>
        </div>

        <p><a href="customerOrders">Siparişlerimi Görüntüle</a></p>
    </div>
</body>
</html>