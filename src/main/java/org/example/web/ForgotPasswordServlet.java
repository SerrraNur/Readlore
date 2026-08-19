package org.example.web;

import org.example.dao.CustomerDAO;
import org.example.model.Customer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/forgotPassword")
public class ForgotPasswordServlet extends HttpServlet {

    private final CustomerDAO customerDAO = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/forgotPassword.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String step = req.getParameter("step");
        String email = req.getParameter("email");
        String phone = req.getParameter("phoneNumber");

        Customer customer = customerDAO.findByEmailAndPhone(email, phone);

        if (customer == null) {
            req.setAttribute("error", "Email ve telefon numarası eşleşmiyor.");
            req.getRequestDispatcher("/forgotPassword.jsp").forward(req, resp);
            return;
        }

        if ("verify".equals(step)) {
            // eşleşme doğru, şimdi yeni şifre alanını göster
            req.setAttribute("verified", true);
            req.setAttribute("email", email);
            req.setAttribute("phoneNumber", phone);
            req.getRequestDispatcher("/forgotPassword.jsp").forward(req, resp);
            return;
        }

        if ("reset".equals(step)) {
            String newPassword = req.getParameter("newPassword");
            customerDAO.updatePassword(customer.getCustomerId(), newPassword);
            req.setAttribute("success", "Şifreniz güncellendi. Giriş yapabilirsiniz.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }
}