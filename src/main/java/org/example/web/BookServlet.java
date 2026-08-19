package org.example.web;

import org.example.dao.*;
import org.example.model.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/books")
public class BookServlet extends HttpServlet {

    private final BookDAO bookDAO = new BookDAO();
    private final AuthorDAO authorDAO = new AuthorDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();
    private final PublisherDAO publisherDAO = new PublisherDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "new":
                // boş form için dropdown verilerini hazırla
                loadDropdowns(req);
                req.getRequestDispatcher("/bookForm.jsp").forward(req, resp);
                break;

            case "edit":
                int id = Integer.parseInt(req.getParameter("id"));
                Book book = bookDAO.getAllBooks().stream()
                        .filter(b -> b.getBookId() == id)
                        .findFirst()
                        .orElse(null);
                req.setAttribute("book", book);
                loadDropdowns(req);
                req.getRequestDispatcher("/bookForm.jsp").forward(req, resp);
                break;

            case "delete":
                int deleteId = Integer.parseInt(req.getParameter("id"));
                bookDAO.deleteBook(deleteId);
                resp.sendRedirect("books");
                break;

            default: // list
                List<Book> books = bookDAO.getAllBooks();
                req.setAttribute("books", books);
                req.getRequestDispatcher("/bookList.jsp").forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String bookIdParam = req.getParameter("bookId");
        String bookName = req.getParameter("bookName");
        String authorId = req.getParameter("authorId");
        String categoryId = req.getParameter("categoryId");
        String publisherId = req.getParameter("publisherId");
        String pageCount = req.getParameter("pageCount");
        String stockQuantity = req.getParameter("stockQuantity");
        String price = req.getParameter("price");
        String description = req.getParameter("description");

        Book book = new Book();
        book.setBookName(bookName);
        book.setAuthorId(authorId.isEmpty() ? null : Integer.parseInt(authorId));
        book.setCategoryId(categoryId.isEmpty() ? null : Integer.parseInt(categoryId));
        book.setPublisherId(publisherId.isEmpty() ? null : Integer.parseInt(publisherId));
        book.setPageCount(pageCount.isEmpty() ? null : Integer.parseInt(pageCount));
        book.setStockQuantity(stockQuantity.isEmpty() ? null : Integer.parseInt(stockQuantity));
        book.setPrice(price.isEmpty() ? 0 : Double.parseDouble(price));
        book.setDescription(description);

        if (bookIdParam == null || bookIdParam.isEmpty()) {
            // yeni kitap
            bookDAO.addBook(book);
        } else {
            // güncelleme
            book.setBookId(Integer.parseInt(bookIdParam));
            bookDAO.updateBook(book);
        }

        resp.sendRedirect("books");
    }

    private void loadDropdowns(HttpServletRequest req) {
        req.setAttribute("authors", authorDAO.getAllAuthors());
        req.setAttribute("categories", categoryDAO.getAllCategories());
        req.setAttribute("publishers", publisherDAO.getAllPublishers());
    }
}