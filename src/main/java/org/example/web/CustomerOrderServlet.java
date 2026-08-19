package org.example.web;

import org.example.dao.OrderDAO;
import org.example.dao.OrderDetailDAO;
import org.example.model.Customer;
import org.example.model.Order;
import org.example.model.OrderDetail;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/customerOrders")
public class CustomerOrderServlet extends HttpServlet {

    private final OrderDAO orderDAO = new OrderDAO();
    private final OrderDetailDAO orderDetailDAO = new OrderDetailDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Customer customer = (Customer) req.getSession().getAttribute("customer");
        if (customer == null) {
            resp.sendRedirect("login");
            return;
        }

        List<Order> myOrders = orderDAO.getAllOrders().stream()
                .filter(o -> o.getCustomerId() != null && o.getCustomerId() == customer.getCustomerId())
                .collect(Collectors.toList());

        List<OrderDetail> allDetails = orderDetailDAO.getAllOrderDetails();

        req.setAttribute("orders", myOrders);
        req.setAttribute("details", allDetails);
        req.getRequestDispatcher("/customerOrders.jsp").forward(req, resp);
    }
}