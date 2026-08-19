<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Seller" %>
<%
    List<Seller> sellers = (List<Seller>) request.getAttribute("sellers");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Satıcı Başvuruları</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="adminHeader.jsp" %>

<div class="page-wrap">
    <div class="section-title">Satıcı Başvuruları</div>

    <div class="card-box">
        <table>
            <tr>
                <th>Ad</th><th>Şirket</th><th>Vergi No</th><th>Kullanıcı Adı</th><th>Durum</th><th>İşlem</th>
            </tr>
            <% for (Seller s : sellers) { %>
            <tr>
                <td><%= s.getSellerName() %></td>
                <td><%= s.getCompanyName() %></td>
                <td><%= s.getTaxNumber() %></td>
                <td><%= s.getUsername() %></td>
                <td><%= s.getStatus() %></td>
                <td>
                    <% if ("PENDING".equals(s.getStatus())) { %>
                        <a href="adminSellers?action=approve&id=<%= s.getSellerId() %>">Onayla</a>
                        <a href="adminSellers?action=reject&id=<%= s.getSellerId() %>">Reddet</a>
                    <% } %>
                </td>
            </tr>
            <% } %>
        </table>
    </div>

    <p><a href="adminHome.jsp">Admin Anasayfaya Dön</a></p>
</div>
</body>
</html>