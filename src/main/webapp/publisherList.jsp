<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Publisher" %>
<%
    List<Publisher> publishers = (List<Publisher>) request.getAttribute("publishers");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Yayınevleri</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="adminHeader.jsp" %>

<div class="page-wrap">
    <div class="section-title">Yayınevi Listesi</div>
    <p><a href="publishers?action=new">+ Yeni Yayınevi Ekle</a></p>

    <div class="card-box">
        <table>
            <tr><th>ID</th><th>Ad</th><th>İşlemler</th></tr>
            <% for (Publisher p : publishers) { %>
            <tr>
                <td><%= p.getPublisherId() %></td>
                <td><%= p.getPublisherName() %></td>
                <td>
                    <a href="publishers?action=edit&id=<%= p.getPublisherId() %>">Düzenle</a>
                    <a href="publishers?action=delete&id=<%= p.getPublisherId() %>"
                       onclick="return confirm('Silmek istediğinize emin misiniz?')">Sil</a>
                </td>
            </tr>
            <% } %>
        </table>
    </div>

    <p><a href="adminHome.jsp">Admin Anasayfaya Dön</a></p>
</div>
</body>
</html>