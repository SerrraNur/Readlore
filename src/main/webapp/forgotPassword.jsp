<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Şifremi Unuttum</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="form-container">
        <h2>Şifremi Unuttum</h2>

        <% if (request.getAttribute("error") != null) { %>
            <p class="error"><%= request.getAttribute("error") %></p>
        <% } %>

        <% if (request.getAttribute("verified") == null) { %>
            <!-- 1. adım: email + telefon gir -->
            <form action="forgotPassword" method="post">
                <input type="hidden" name="step" value="verify">
                <label>Email:</label>
                <input type="email" name="email" required>

                <label>Telefon Numarası:</label>
                <input type="text" name="phoneNumber" required>

                <button type="submit">Doğrula</button>
            </form>
        <% } else { %>
            <!-- 2. adım: doğrulandı, yeni şifre belirle -->
            <p style="color:green;">Doğrulama başarılı, yeni şifrenizi belirleyin.</p>
            <form action="forgotPassword" method="post">
                <input type="hidden" name="step" value="reset">
                <input type="hidden" name="email" value="<%= request.getAttribute("email") %>">
                <input type="hidden" name="phoneNumber" value="<%= request.getAttribute("phoneNumber") %>">

                <label>Yeni Şifre:</label>
                <input type="password" name="newPassword" required>

                <button type="submit">Şifreyi Güncelle</button>
            </form>
        <% } %>

        <p><a href="login">Giriş sayfasına dön</a></p>
    </div>
</body>
</html>