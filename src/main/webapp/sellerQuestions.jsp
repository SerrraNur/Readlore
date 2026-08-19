<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Question" %>
<%
    List<Question> questions = (List<Question>) request.getAttribute("questions");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Gelen Sorular</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="shop">
<%@ include file="sellerHeader.jsp" %>

<div class="page-wrap" style="max-width: 700px;">
    <div class="section-title">Gelen Sorular</div>

    <% if (questions.isEmpty()) { %>
        <div class="card-box">
            <p>Henüz size sorulmuş bir soru yok.</p>
        </div>
    <% } else { %>
        <% for (Question q : questions) { %>
            <div class="card-box">
                <b><%= q.getBookName() %></b> &mdash; <%= q.getCustomerName() %> sordu:
                <p style="margin:6px 0;"><%= q.getQuestionText() %></p>

                <% if (q.getAnswerText() != null) { %>
                    <div style="padding-left:12px; border-left:2px solid #6c8cff;">
                        <b style="color:#8ea2ff;">Cevabınız:</b>
                        <p style="margin:4px 0;"><%= q.getAnswerText() %></p>
                    </div>
                <% } else { %>
                    <form action="sellerQuestions" method="post">
                        <input type="hidden" name="questionId" value="<%= q.getQuestionId() %>">
                        <textarea name="answerText" rows="2" required placeholder="Cevabınızı yazın..."></textarea>
                        <button type="submit" style="width:auto; padding:6px 12px;">Cevapla</button>
                    </form>
                <% } %>
            </div>
        <% } %>
    <% } %>

    <p><a href="sellerHome.jsp">Satıcı Anasayfaya Dön</a></p>
</div>
</body>
</html>