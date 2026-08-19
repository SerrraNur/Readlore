<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.example.model.Author" %>
<%
    Author author = (Author) request.getAttribute("author");
%>
<!DOCTYPE html>
<html>
<head>
    <title><%= author == null ? "Yeni Yazar" : "Yazarı Düzenle" %></title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="adminHeader.jsp" %>

<div class="page-wrap" style="display:flex; justify-content:center;">
    <div class="form-container">
        <h2><%= author == null ? "Yeni Yazar" : "Yazarı Düzenle" %></h2>
        <form action="authors" method="post">
            <% if (author != null) { %>
                <input type="hidden" name="authorId" value="<%= author.getAuthorId() %>">
            <% } %>
            <label>Yazar Adı:</label>
            <input type="text" name="authorName" value="<%= author != null ? author.getAuthorName() : "" %>" required>
            <button type="submit">Kaydet</button>
        </form>
        <p><a href="authors">Yazar Listesine Dön</a></p>
    </div>
</div>
</body>
</html>