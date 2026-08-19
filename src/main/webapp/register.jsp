<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Kayıt Ol</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="form-container">
        <h2>Kayıt Ol</h2>
        <% if (request.getAttribute("error") != null) { %>
            <p class="error"><%= request.getAttribute("error") %></p>
        <% } %>
        <form action="register" method="post">
            <label>Ad:</label>
            <input type="text" name="customerName" required>

            <label>Soyad:</label>
            <input type="text" name="customerSurname" required>

            <label>Telefon:</label>
            <input type="text" name="phoneNumber" required>

            <label>Email:</label>
            <input type="email" name="email" required>

            <label>Adres:</label>
            <input type="text" name="address">

            <label>Şifre:</label>
            <input type="password" name="password" required>

            <button type="submit">Kayıt Ol</button>
        </form>
        <p><a href="login">Zaten hesabınız var mı? Giriş yapın</a></p>
        <p><a href="registerChoice.jsp">Geri dön</a></p>
    </div>
</body>
</html>