package org.example.web;

import org.example.dao.BookDAO;
import org.example.model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/index.jsp")
public class IndexServlet extends HttpServlet {

    private final BookDAO bookDAO = new BookDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Book> bestSellers = bookDAO.getBestSellers(8);
        req.setAttribute("bestSellers", bestSellers); // boşsa boş kalır, sahte veri yok

        req.getRequestDispatcher("/indexView.jsp").forward(req, resp);
    }
}