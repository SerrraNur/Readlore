package org.example.web;

import org.example.dao.SellerDAO;
import org.example.model.Seller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/sellerRegister")
public class SellerRegisterServlet extends HttpServlet {

    private final SellerDAO sellerDAO = new SellerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/sellerRegister.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String sellerName = req.getParameter("sellerName");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String companyName = req.getParameter("companyName");
        String taxNumber = req.getParameter("taxNumber");
        String phoneNumber = req.getParameter("phoneNumber");
        String address = req.getParameter("address");

        if (sellerDAO.usernameExists(username)) {
            req.setAttribute("error", "Bu kullanıcı adı zaten kullanılıyor.");
            req.getRequestDispatcher("/sellerRegister.jsp").forward(req, resp);
            return;
        }

        Seller seller = new Seller();
        seller.setSellerName(sellerName);
        seller.setUsername(username);
        seller.setPassword(password);
        seller.setCompanyName(companyName);
        seller.setTaxNumber(taxNumber);
        seller.setPhoneNumber(phoneNumber);
        seller.setAddress(address);

        sellerDAO.register(seller);

        req.setAttribute("success", "Başvurunuz alındı. Admin onayından sonra giriş yapabileceksiniz.");
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }
}