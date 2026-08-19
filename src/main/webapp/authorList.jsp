<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Author" %>
<%
    List<Author> authors = (List<Author>) request.getAttribute("authors");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Yazarlar</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="adminHeader.jsp" %>

<div class="page-wrap">
    <div class="section-title">Yazar Listesi</div>
    <p><a href="authors?action=new">+ Yeni Yazar Ekle</a></p>

    <div class="card-box">
        <table>
            <tr><th>ID</th><th>Ad</th><th>İşlemler</th></tr>
            <% for (Author a : authors) { %>
            <tr>
                <td><%= a.getAuthorId() %></td>
                <td><%= a.getAuthorName() %></td>
                <td>
                    <a href="authors?action=edit&id=<%= a.getAuthorId() %>">Düzenle</a>
                    <a href="authors?action=delete&id=<%= a.getAuthorId() %>"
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