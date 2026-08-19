package org.example.web;

import org.example.dao.CustomerDAO;
import org.example.model.Customer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final CustomerDAO customerDAO = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("customerName");
        String surname = req.getParameter("customerSurname");
        String phone = req.getParameter("phoneNumber");
        String email = req.getParameter("email");
        String address = req.getParameter("address");
        String password = req.getParameter("password");

        if (customerDAO.emailExists(email)) {
            req.setAttribute("error", "Bu email adresi zaten kayıtlı.");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }

        Customer customer = new Customer();
        customer.setCustomerId(customerDAO.getNextCustomerId());
        customer.setCustomerName(name);
        customer.setCustomerSurname(surname);
        customer.setPhoneNumber(phone);
        customer.setEmail(email);
        customer.setAddress(address);
        customer.setPassword(password);

        customerDAO.addCustomer(customer);

        req.setAttribute("success", "Kayıt başarılı! Şimdi giriş yapabilirsiniz.");
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }
}