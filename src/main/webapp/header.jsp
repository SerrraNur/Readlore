<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" import="org.example.model.Customer" %>
<%
    Customer __customer = (Customer) session.getAttribute("customer");
    Object __cart = session.getAttribute("cart");
    int __cartCount = 0;
    if (__cart instanceof java.util.Map) {
        for (Object v : ((java.util.Map<?,?>) __cart).values()) {
            __cartCount += ((org.example.web.CartItem) v).getQuantity();
        }
    }
%>
<nav class="navbar">
    <a href="index.jsp" class="navbar-logo">E-Kitap</a>
    <div class="navbar-links">
        <a href="catalog">Kitaplar</a>
        <a href="customerOrders">Siparişlerim</a>
    </div>
    <div class="navbar-right">
        <a href="cart" class="navbar-cart">
            &#128722; Sepetim
            <% if (__cartCount > 0) { %>
                <span class="cart-badge"><%= __cartCount %></span>
            <% } %>
        </a>
        <a href="customerProfile.jsp" class="navbar-user"><%= __customer != null ? __customer.getCustomerName() : "Hesabım" %></a>
        <a href="logout" class="navbar-logout">Çıkış</a>
    </div>
</nav>