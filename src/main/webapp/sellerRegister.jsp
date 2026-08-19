<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Satıcı Başvurusu</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="form-container">
        <h2>Satıcı Başvurusu</h2>
        <% if (request.getAttribute("error") != null) { %>
            <p class="error"><%= request.getAttribute("error") %></p>
        <% } %>
        <form action="sellerRegister" method="post">
            <label>Yetkili Ad Soyad:</label>
            <input type="text" name="sellerName" required>

            <label>Şirket Adı:</label>
            <input type="text" name="companyName" required>

            <label>Vergi Numarası:</label>
            <input type="text" name="taxNumber" required>

            <label>Telefon:</label>
            <input type="text" name="phoneNumber" required>

            <label>Adres:</label>
            <input type="text" name="address">

            <label>Kullanıcı Adı:</label>
            <input type="text" name="username" required>

            <label>Şifre:</label>
            <input type="password" name="password" required>

            <button type="submit">Başvuruyu Gönder</button>
        </form>
        <p><a href="login">Giriş sayfasına dön</a></p>
        <p><a href="registerChoice.jsp">Geri dön</a></p>
    </div>
</body>
</html>