package org.example.web;

import org.example.dao.AdminDAO;
import org.example.dao.CustomerDAO;
import org.example.dao.SellerDAO;
import org.example.model.Admin;
import org.example.model.Customer;
import org.example.model.Seller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final AdminDAO adminDAO = new AdminDAO();
    private final CustomerDAO customerDAO = new CustomerDAO();
    private final SellerDAO sellerDAO = new SellerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // login sayfasını göster
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String usernameOrEmail = req.getParameter("usernameOrEmail");
        String password = req.getParameter("password");

        // önce admin tablosunda ara
        Admin admin = adminDAO.login(usernameOrEmail, password);
        if (admin != null) {
            HttpSession session = req.getSession();
            session.setAttribute("admin", admin);
            resp.sendRedirect("adminHome.jsp");
            return;
        }

        // admin değilse customer tablosunda ara
        Customer customer = customerDAO.login(usernameOrEmail, password);
        if (customer != null) {
            HttpSession session = req.getSession();
            session.setAttribute("customer", customer);
            resp.sendRedirect("index.jsp");
            return;
        }

        // customer da değilse seller tablosunda ara
        Seller sellerCheck = sellerDAO.findByUsernameAndPassword(usernameOrEmail, password);
        if (sellerCheck != null) {
            if ("APPROVED".equals(sellerCheck.getStatus())) {
                HttpSession session = req.getSession();
                session.setAttribute("seller", sellerCheck);
                resp.sendRedirect("sellerHome.jsp");
            } else if ("PENDING".equals(sellerCheck.getStatus())) {
                req.setAttribute("error", "Satıcı başvurunuz henüz onaylanmadı.");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
            } else {
                req.setAttribute("error", "Satıcı başvurunuz reddedildi.");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
            }
            return;
        }

        // üçünde de bulunamadıysa hata mesajıyla login sayfasına geri dön
        req.setAttribute("error", "Kullanıcı adı/email veya şifre hatalı.");
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }
}