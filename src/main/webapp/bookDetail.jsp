<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Book" %>
<%@ page import="org.example.model.Review" %>
<%@ page import="org.example.model.Question" %>
<%
    Book book = (Book) request.getAttribute("book");
    List<Review> reviews = (List<Review>) request.getAttribute("reviews");
    double avgRating = (double) request.getAttribute("avgRating");
    boolean canReview = (boolean) request.getAttribute("canReview");
    List<Question> questions = (List<Question>) request.getAttribute("questions");

    String stockError = (String) session.getAttribute("stockError");
    if (stockError != null) {
        session.removeAttribute("stockError");
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title><%= book.getBookName() %></title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="header.jsp" %>

<div class="page-wrap" style="max-width: 800px;">
    <p><a href="catalog">&larr; Kataloğa Dön</a></p>

    <div class="product-detail">
        <div class="book-cover-large"><%= book.getBookName().substring(0, Math.min(2, book.getBookName().length())).toUpperCase() %></div>
        <div class="info">
            <h1><%= book.getBookName() %></h1>
            <div class="rating-stars">
                <%= avgRating > 0 ? "⭐ " + String.format("%.1f", avgRating) + " / 5" : "Henüz puanlanmadı" %>
            </div>
            <p style="color:#b3b6c2; font-size:14px;"><%= book.getDescription() != null ? book.getDescription() : "" %></p>
            <div class="price-tag"><%= book.getPrice() %> ₺</div>
            <p style="font-size:13px; color:#a0a4ae;">Stok: <%= book.getStockQuantity() %> adet</p>

            <% if (stockError != null) { %>
                <p class="error"><%= stockError %></p>
            <% } %>

            <form action="cart" method="post" class="add-to-cart-row">
                <input type="hidden" name="bookId" value="<%= book.getBookId() %>">
                <input type="number" name="quantity" value="1" min="1">
                <button type="submit">Sepete Ekle</button>
            </form>
        </div>
    </div>

    <div class="card-box" style="margin-top:28px;">
        <h3>Yorumlar</h3>
        <% if (reviews.isEmpty()) { %>
            <p>Henüz yorum yapılmamış.</p>
        <% } else { %>
            <% for (Review r : reviews) { %>
                <div style="margin-bottom:14px; padding:10px; background:rgba(255,255,255,0.03); border-radius:8px;">
                    <b><%= r.getCustomerName() %></b> — <%= r.getRating() %>/5 ⭐<br>
                    <span style="font-size:13px; color:#a0a4ae;"><%= r.getReviewDate() %></span>
                    <p style="margin:6px 0 0;"><%= r.getComment() != null ? r.getComment() : "" %></p>
                </div>
            <% } %>
        <% } %>

        <% if (canReview) { %>
            <h3>Yorum Yap</h3>
            <form action="bookDetail" method="post">
                <input type="hidden" name="formType" value="review">
                <input type="hidden" name="bookId" value="<%= book.getBookId() %>">
                <label>Puan (1-5):</label>
                <select name="rating">
                    <option value="5">5 - Mükemmel</option>
                    <option value="4">4 - İyi</option>
                    <option value="3">3 - Orta</option>
                    <option value="2">2 - Zayıf</option>
                    <option value="1">1 - Kötü</option>
                </select>
                <label>Yorumunuz:</label>
                <textarea name="comment" rows="3"></textarea>
                <button type="submit">Yorumu Gönder</button>
            </form>
        <% } %>

        <hr style="margin:24px 0; border-color:rgba(255,255,255,0.1);">

        <h3>Sorular & Cevaplar</h3>
        <% if (questions.isEmpty()) { %>
            <p>Henüz soru sorulmamış.</p>
        <% } else { %>
            <% for (Question q : questions) { %>
                <div style="margin-bottom:14px; padding:10px; background:rgba(255,255,255,0.03); border-radius:8px;">
                    <b><%= q.getCustomerName() %> sordu:</b>
                    <p style="margin:4px 0;"><%= q.getQuestionText() %></p>
                    <% if (q.getAnswerText() != null) { %>
                        <div style="margin-top:8px; padding-left:12px; border-left:2px solid #6c8cff;">
                            <b style="color:#8ea2ff;">Satıcı cevabı:</b>
                            <p style="margin:4px 0;"><%= q.getAnswerText() %></p>
                        </div>
                    <% } else { %>
                        <p style="color:#a0a4ae; font-size:13px;">Henüz cevaplanmadı.</p>
                    <% } %>
                </div>
            <% } %>
        <% } %>

        <h3>Satıcıya Soru Sor</h3>
        <form action="bookDetail" method="post">
            <input type="hidden" name="formType" value="question">
            <input type="hidden" name="bookId" value="<%= book.getBookId() %>">
            <label>Sorunuz:</label>
            <textarea name="questionText" rows="3" required></textarea>
            <button type="submit">Soruyu Gönder</button>
        </form>
    </div>
</div>
</body>
</html>