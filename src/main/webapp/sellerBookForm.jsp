<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.*" %>
<%
    Book book = (Book) request.getAttribute("book");
    List<Author> authors = (List<Author>) request.getAttribute("authors");
    List<Category> categories = (List<Category>) request.getAttribute("categories");
    List<Publisher> publishers = (List<Publisher>) request.getAttribute("publishers");
%>
<!DOCTYPE html>
<html>
<head>
    <title><%= book == null ? "Yeni Kitap" : "Kitabı Düzenle" %></title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="sellerHeader.jsp" %>

<div class="page-wrap" style="display:flex; justify-content:center;">
    <div class="form-container">
        <h2><%= book == null ? "Yeni Kitap Ekle" : "Kitabı Düzenle" %></h2>

        <form action="sellerBooks" method="post">
            <% if (book != null) { %>
                <input type="hidden" name="bookId" value="<%= book.getBookId() %>">
            <% } %>

            <label>Kitap Adı:</label>
            <input type="text" name="bookName" value="<%= book != null ? book.getBookName() : "" %>" required>

            <label>Yazar:</label>
            <select name="authorId">
                <option value="">-- Seçiniz --</option>
                <% for (Author a : authors) { %>
                    <option value="<%= a.getAuthorId() %>"
                        <%= (book != null && book.getAuthorId() != null && book.getAuthorId() == a.getAuthorId()) ? "selected" : "" %>>
                        <%= a.getAuthorName() %>
                    </option>
                <% } %>
            </select>

            <label>Kategori:</label>
            <select name="categoryId">
                <option value="">-- Seçiniz --</option>
                <% for (Category c : categories) { %>
                    <option value="<%= c.getCategoryId() %>"
                        <%= (book != null && book.getCategoryId() != null && book.getCategoryId() == c.getCategoryId()) ? "selected" : "" %>>
                        <%= c.getCategoryName() %>
                    </option>
                <% } %>
            </select>

            <label>Yayınevi:</label>
            <select name="publisherId">
                <option value="">-- Seçiniz --</option>
                <% for (Publisher p : publishers) { %>
                    <option value="<%= p.getPublisherId() %>"
                        <%= (book != null && book.getPublisherId() != null && book.getPublisherId() == p.getPublisherId()) ? "selected" : "" %>>
                        <%= p.getPublisherName() %>
                    </option>
                <% } %>
            </select>

            <label>Sayfa Sayısı:</label>
            <input type="number" name="pageCount" value="<%= book != null && book.getPageCount() != null ? book.getPageCount() : "" %>">

            <label>Stok Miktarı:</label>
            <input type="number" name="stockQuantity" value="<%= book != null && book.getStockQuantity() != null ? book.getStockQuantity() : "" %>">

            <label>Fiyat:</label>
            <input type="number" step="0.01" name="price" value="<%= book != null ? book.getPrice() : "" %>">

            <label>Açıklama:</label>
            <textarea name="description"><%= book != null && book.getDescription() != null ? book.getDescription() : "" %></textarea>

            <button type="submit">Kaydet</button>
        </form>

        <p><a href="sellerBooks">Kitap Listesine Dön</a></p>
    </div>
</div>
</body>
</html>