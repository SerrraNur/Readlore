<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Category" %>
<%
    List<Category> categories = (List<Category>) request.getAttribute("categories");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Kategoriler</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="adminHeader.jsp" %>

<div class="page-wrap">
    <div class="section-title">Kategori Listesi</div>
    <p><a href="categories?action=new">+ Yeni Kategori Ekle</a></p>

    <div class="card-box">
        <table>
            <tr><th>ID</th><th>Ad</th><th>İşlemler</th></tr>
            <% for (Category c : categories) { %>
            <tr>
                <td><%= c.getCategoryId() %></td>
                <td><%= c.getCategoryName() %></td>
                <td>
                    <a href="categories?action=edit&id=<%= c.getCategoryId() %>">Düzenle</a>
                    <a href="categories?action=delete&id=<%= c.getCategoryId() %>"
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