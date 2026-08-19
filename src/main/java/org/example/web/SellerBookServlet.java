package org.example.web;

import org.example.dao.*;
import org.example.model.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/sellerBooks")
public class SellerBookServlet extends HttpServlet {

    private final BookDAO bookDAO = new BookDAO();
    private final AuthorDAO authorDAO = new AuthorDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();
    private final PublisherDAO publisherDAO = new PublisherDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Seller seller = (Seller) session.getAttribute("seller");
        if (seller == null) {
            resp.sendRedirect("login");
            return;
        }

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "new":
                loadDropdowns(req);
                req.getRequestDispatcher("/sellerBookForm.jsp").forward(req, resp);
                break;

            case "edit":
                int id = Integer.parseInt(req.getParameter("id"));
                Book book = bookDAO.getBookById(id);

                // güvenlik: bu kitap gerçekten bu satıcıya mı ait?
                if (book == null || book.getSellerId() == null || book.getSellerId() != seller.getSellerId()) {
                    resp.sendRedirect("sellerBooks");
                    return;
                }

                req.setAttribute("book", book);
                loadDropdowns(req);
                req.getRequestDispatcher("/sellerBookForm.jsp").forward(req, resp);
                break;

            case "delete":
                int deleteId = Integer.parseInt(req.getParameter("id"));
                Book toDelete = bookDAO.getBookById(deleteId);

                if (toDelete != null && toDelete.getSellerId() != null
                        && toDelete.getSellerId() == seller.getSellerId()) {
                    bookDAO.deleteBook(deleteId);
                }
                resp.sendRedirect("sellerBooks");
                break;

            default: // list
                List<Book> books = bookDAO.getBooksBySeller(seller.getSellerId());
                req.setAttribute("books", books);
                req.getRequestDispatcher("/sellerBookList.jsp").forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Seller seller = (Seller) session.getAttribute("seller");
        if (seller == null) {
            resp.sendRedirect("login");
            return;
        }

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
        book.setSellerId(seller.getSellerId());

        if (bookIdParam == null || bookIdParam.isEmpty()) {
            // yeni kitap
            bookDAO.addBook(book);
        } else {
            // güncelleme — önce bu kitabın gerçekten bu satıcıya ait olduğunu doğrula
            int bookId = Integer.parseInt(bookIdParam);
            Book existing = bookDAO.getBookById(bookId);
            if (existing != null && existing.getSellerId() != null
                    && existing.getSellerId() == seller.getSellerId()) {
                book.setBookId(bookId);
                bookDAO.updateBook(book);
            }
        }

        resp.sendRedirect("sellerBooks");
    }

    private void loadDropdowns(HttpServletRequest req) {
        req.setAttribute("authors", authorDAO.getAllAuthors());
        req.setAttribute("categories", categoryDAO.getAllCategories());
        req.setAttribute("publishers", publisherDAO.getAllPublishers());
    }
}