package org.example.web;

import org.example.dao.SellerDAO;
import org.example.model.Admin;
import org.example.model.Seller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/adminSellers")
public class AdminSellerServlet extends HttpServlet {

    private final SellerDAO sellerDAO = new SellerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Admin admin = (Admin) session.getAttribute("admin");
        if (admin == null) {
            resp.sendRedirect("login");
            return;
        }

        String action = req.getParameter("action");

        if ("approve".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            sellerDAO.updateStatus(id, "APPROVED");
            resp.sendRedirect("adminSellers");
            return;
        }

        if ("reject".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            sellerDAO.updateStatus(id, "REJECTED");
            resp.sendRedirect("adminSellers");
            return;
        }

        List<Seller> sellers = sellerDAO.getAllSellers();
        req.setAttribute("sellers", sellers);
        req.getRequestDispatcher("/adminSellers.jsp").forward(req, resp);
    }
}