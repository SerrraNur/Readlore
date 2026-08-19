<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Giriş Yap</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="form-container">
        <h2>Giriş Yap</h2>

        <% if (request.getAttribute("error") != null) { %>
            <p class="error"><%= request.getAttribute("error") %></p>
        <% } %>
        <% if (request.getAttribute("success") != null) { %>
            <p class="success"><%= request.getAttribute("success") %></p>
        <% } %>

        <form action="login" method="post">
            <label>Kullanıcı Adı / Email:</label>
            <input type="text" name="usernameOrEmail" required>

            <label>Şifre:</label>
            <input type="password" name="password" required>

            <button type="submit">Giriş Yap</button>
        </form>

        <p><a href="registerChoice.jsp">Hesabınız yok mu? Kayıt olun</a></p>
        <p><a href="forgotPassword">Şifremi unuttum</a></p>
    </div>
</body>
</html>