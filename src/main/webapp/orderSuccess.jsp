<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Sipariş Tamamlandı</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="form-container">
        <h2>Siparişiniz Alındı!</h2>
        <p class="success">Sipariş No: #<%= request.getAttribute("orderId") %></p>
        <p>Toplam: <%= request.getAttribute("total") %> ₺</p>
        <p><a href="catalog">Alışverişe Devam Et</a></p>
        <p><a href="index.jsp">Anasayfa</a></p>
    </div>
</body>
</html>