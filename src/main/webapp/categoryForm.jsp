<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.example.model.Category" %>
<%
    Category category = (Category) request.getAttribute("category");
%>
<!DOCTYPE html>
<html>
<head>
    <title><%= category == null ? "Yeni Kategori" : "Kategoriyi Düzenle" %></title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="adminHeader.jsp" %>

<div class="page-wrap" style="display:flex; justify-content:center;">
    <div class="form-container">
        <h2><%= category == null ? "Yeni Kategori" : "Kategoriyi Düzenle" %></h2>
        <form action="categories" method="post">
            <% if (category != null) { %>
                <input type="hidden" name="categoryId" value="<%= category.getCategoryId() %>">
            <% } %>
            <label>Kategori Adı:</label>
            <input type="text" name="categoryName" value="<%= category != null ? category.getCategoryName() : "" %>" required>
            <button type="submit">Kaydet</button>
        </form>
        <p><a href="categories">Kategori Listesine Dön</a></p>
    </div>
</div>
</body>
</html>