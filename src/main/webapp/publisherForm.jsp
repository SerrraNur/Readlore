<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.example.model.Publisher" %>
<%
    Publisher publisher = (Publisher) request.getAttribute("publisher");
%>
<!DOCTYPE html>
<html>
<head>
    <title><%= publisher == null ? "Yeni Yayınevi" : "Yayınevini Düzenle" %></title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="adminHeader.jsp" %>

<div class="page-wrap" style="display:flex; justify-content:center;">
    <div class="form-container">
        <h2><%= publisher == null ? "Yeni Yayınevi" : "Yayınevini Düzenle" %></h2>
        <form action="publishers" method="post">
            <% if (publisher != null) { %>
                <input type="hidden" name="publisherId" value="<%= publisher.getPublisherId() %>">
            <% } %>
            <label>Yayınevi Adı:</label>
            <input type="text" name="publisherName" value="<%= publisher != null ? publisher.getPublisherName() : "" %>" required>
            <button type="submit">Kaydet</button>
        </form>
        <p><a href="publishers">Yayınevi Listesine Dön</a></p>
    </div>
</div>
</body>
</html>