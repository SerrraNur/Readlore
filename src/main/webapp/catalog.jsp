<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.*" %>
<%
    List<Book> books = (List<Book>) request.getAttribute("books");
    List<Category> categories = (List<Category>) request.getAttribute("categories");
    List<Author> authors = (List<Author>) request.getAttribute("authors");
    List<Publisher> publishers = (List<Publisher>) request.getAttribute("publishers");

    String selCategory = (String) request.getAttribute("selectedCategory");
    String selAuthor = (String) request.getAttribute("selectedAuthor");
    String selPublisher = (String) request.getAttribute("selectedPublisher");
    String selMinPrice = (String) request.getAttribute("selectedMinPrice");
    String selMaxPrice = (String) request.getAttribute("selectedMaxPrice");
    String selSort = (String) request.getAttribute("selectedSort");

    if (selCategory == null) selCategory = "";
    if (selAuthor == null) selAuthor = "";
    if (selPublisher == null) selPublisher = "";
    if (selMinPrice == null) selMinPrice = "";
    if (selMaxPrice == null) selMaxPrice = "";
    if (selSort == null) selSort = "";
%>
<!DOCTYPE html>
<html>
<head>
    <title>Kitap Kataloğu</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="header.jsp" %>

<div class="page-wrap" style="max-width: 1200px;">
    <div class="section-title">Kitap Kataloğu</div>

    <div class="catalog-layout">
        <!-- FİLTRE PANELİ -->
        <aside class="filter-sidebar">
            <form action="catalog" method="get">
                <h4>Kategori</h4>
                <div class="filter-group">
                    <label>
                        <input type="radio" name="categoryId" value="" <%= selCategory.isEmpty() ? "checked" : "" %>>
                        Tümü
                    </label>
                    <% for (Category c : categories) { %>
                        <label>
                            <input type="radio" name="categoryId" value="<%= c.getCategoryId() %>"
                                <%= selCategory.equals(String.valueOf(c.getCategoryId())) ? "checked" : "" %>>
                            <%= c.getCategoryName() %>
                        </label>
                    <% } %>
                </div>

                <h4>Yazar</h4>
                <div class="filter-group">
                    <select name="authorId">
                        <option value="">Tüm Yazarlar</option>
                        <% for (Author a : authors) { %>
                            <option value="<%= a.getAuthorId() %>" <%= selAuthor.equals(String.valueOf(a.getAuthorId())) ? "selected" : "" %>>
                                <%= a.getAuthorName() %>
                            </option>
                        <% } %>
                    </select>
                </div>

                <h4>Yayınevi</h4>
                <div class="filter-group">
                    <select name="publisherId">
                        <option value="">Tüm Yayınevleri</option>
                        <% for (Publisher p : publishers) { %>
                            <option value="<%= p.getPublisherId() %>" <%= selPublisher.equals(String.valueOf(p.getPublisherId())) ? "selected" : "" %>>
                                <%= p.getPublisherName() %>
                            </option>
                        <% } %>
                    </select>
                </div>

                <h4>Fiyat Aralığı</h4>
                <div class="filter-group">
                    <div class="filter-price-row">
                        <input type="number" name="minPrice" placeholder="Min" value="<%= selMinPrice %>">
                        <input type="number" name="maxPrice" placeholder="Max" value="<%= selMaxPrice %>">
                    </div>
                </div>

                <input type="hidden" name="sort" value="<%= selSort %>">
                <button type="submit" class="filter-apply-btn">Filtrele</button>
                <a href="catalog" class="filter-clear">Filtreleri Temizle</a>
            </form>
        </aside>

        <!-- ÜRÜN LİSTESİ -->
        <div class="catalog-main">
            <div class="catalog-toolbar">
                <span><%= books.size() %> ürün bulundu</span>
                <form action="catalog" method="get" id="sortForm">
                    <input type="hidden" name="categoryId" value="<%= selCategory %>">
                    <input type="hidden" name="authorId" value="<%= selAuthor %>">
                    <input type="hidden" name="publisherId" value="<%= selPublisher %>">
                    <input type="hidden" name="minPrice" value="<%= selMinPrice %>">
                    <input type="hidden" name="maxPrice" value="<%= selMaxPrice %>">
                    <select name="sort" onchange="document.getElementById('sortForm').submit()">
                        <option value="" <%= selSort.isEmpty() ? "selected" : "" %>>Varsayılan Sıralama</option>
                        <option value="priceAsc" <%= selSort.equals("priceAsc") ? "selected" : "" %>>Fiyat: Düşükten Yükseğe</option>
                        <option value="priceDesc" <%= selSort.equals("priceDesc") ? "selected" : "" %>>Fiyat: Yüksekten Düşüğe</option>
                        <option value="nameAsc" <%= selSort.equals("nameAsc") ? "selected" : "" %>>İsme Göre (A-Z)</option>
                    </select>
                </form>
            </div>

            <% if (books.isEmpty()) { %>
                <div class="card-box"><p>Bu filtrelere uyan kitap bulunamadı.</p></div>
            <% } else { %>
                <div class="product-grid">
                    <% for (Book b : books) {
                        boolean lowStock = b.getStockQuantity() != null && b.getStockQuantity() < 5;
                    %>
                    <a href="bookDetail?id=<%= b.getBookId() %>" class="product-card">
                        <div class="book-cover-mini"><%= b.getBookName().substring(0, Math.min(2, b.getBookName().length())).toUpperCase() %></div>
                        <div class="name"><%= b.getBookName() %></div>
                        <div class="stock <%= lowStock ? "low" : "" %>">
                            <%= b.getStockQuantity() != null ? "Stok: " + b.getStockQuantity() : "Stok bilgisi yok" %>
                        </div>
                        <div class="price"><%= b.getPrice() %> ₺</div>
                    </a>
                    <% } %>
                </div>
            <% } %>
        </div>
    </div>
</div>
</body>
</html>