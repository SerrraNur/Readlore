package org.example.web;

import org.example.dao.BookDAO;
import org.example.dao.OrderDAO;
import org.example.dao.OrderDetailDAO;
import org.example.model.Book;
import org.example.model.Customer;
import org.example.model.Order;
import org.example.model.OrderDetail;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private final BookDAO bookDAO = new BookDAO();
    private final OrderDAO orderDAO = new OrderDAO();
    private final OrderDetailDAO orderDetailDAO = new OrderDetailDAO();

    @SuppressWarnings("unchecked")
    private Map<Integer, CartItem> getCart(HttpSession session) {
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new LinkedHashMap<>();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Customer customer = (Customer) session.getAttribute("customer");
        if (customer == null) {
            resp.sendRedirect("login");
            return;
        }

        String action = req.getParameter("action");
        if (action == null) action = "view";
        Map<Integer, CartItem> cart = getCart(session);

        switch (action) {
            case "remove":
                int bookId = Integer.parseInt(req.getParameter("bookId"));
                cart.remove(bookId);
                resp.sendRedirect("cart");
                break;

            case "checkout":
                if (cart.isEmpty()) {
                    resp.sendRedirect("cart");
                    return;
                }

                // önce tüm ürünler için stok yeterli mi kontrol et
                for (CartItem item : cart.values()) {
                    Book b = bookDAO.getBookById(item.getBookId());
                    if (b == null || b.getStockQuantity() == null || b.getStockQuantity() < item.getQuantity()) {
                        req.setAttribute("checkoutError", "'" + item.getBookName() + "' için stok yetersiz. Sepetinizi güncelleyin.");
                        req.setAttribute("cart", cart);
                        req.getRequestDispatcher("/cart.jsp").forward(req, resp);
                        return;
                    }
                }

                double total = cart.values().stream().mapToDouble(CartItem::getSubtotal).sum();

                int newOrderId = orderDAO.getAllOrders().stream()
                        .mapToInt(Order::getOrderId).max().orElse(0) + 1;

                Order order = new Order();
                order.setOrderId(newOrderId);
                order.setCustomerId(customer.getCustomerId());
                order.setOrderDate(Date.valueOf(LocalDate.now()));
                order.setTotalPrice(total);
                orderDAO.addOrder(order);

                for (CartItem item : cart.values()) {
                    OrderDetail detail = new OrderDetail();
                    detail.setOrderId(newOrderId);
                    detail.setBookId(item.getBookId());
                    detail.setQuantity(item.getQuantity());
                    detail.setUnitPrice(item.getUnitPrice());
                    orderDetailDAO.addOrderDetail(detail);

                    // stoktan düş
                    bookDAO.decreaseStock(item.getBookId(), item.getQuantity());
                }

                cart.clear();
                req.setAttribute("orderId", newOrderId);
                req.setAttribute("total", total);
                req.getRequestDispatcher("/orderSuccess.jsp").forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        if (session.getAttribute("customer") == null) {
            resp.sendRedirect("login");
            return;
        }

        int bookId = Integer.parseInt(req.getParameter("bookId"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));

        Book book = bookDAO.getBookById(bookId);
        if (book == null || quantity < 1) {
            resp.sendRedirect("catalog");
            return;
        }

        Map<Integer, CartItem> cart = getCart(session);

        int alreadyInCart = cart.containsKey(bookId) ? cart.get(bookId).getQuantity() : 0;
        int totalRequested = alreadyInCart + quantity;

        // stoktan fazlasını sepete koyma
        Integer stock = book.getStockQuantity();
        if (stock != null && totalRequested > stock) {
            // NOT: redirect kullanıldığı için setAttribute yerine session'a koyuyoruz (flash message)
            session.setAttribute("stockError", "Yeterli stok yok. Mevcut stok: " + stock);
            resp.sendRedirect("bookDetail?id=" + bookId);
            return;
        }

        if (cart.containsKey(bookId)) {
            CartItem existing = cart.get(bookId);
            existing.setQuantity(existing.getQuantity() + quantity);
        } else {
            cart.put(bookId, new CartItem(book.getBookId(), book.getBookName(), book.getPrice(), quantity));
        }

        resp.sendRedirect("catalog");
    }
}