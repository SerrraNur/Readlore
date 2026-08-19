package org.example.web;

import org.example.dao.*;
import org.example.model.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/catalog")
public class CatalogServlet extends HttpServlet {

    private final BookDAO bookDAO = new BookDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();
    private final AuthorDAO authorDAO = new AuthorDAO();
    private final PublisherDAO publisherDAO = new PublisherDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        if (req.getSession().getAttribute("customer") == null) {
            resp.sendRedirect("login");
            return;
        }

        String categoryParam = req.getParameter("categoryId");
        String authorParam = req.getParameter("authorId");
        String publisherParam = req.getParameter("publisherId");
        String minPriceParam = req.getParameter("minPrice");
        String maxPriceParam = req.getParameter("maxPrice");
        String sort = req.getParameter("sort");

        List<Book> books = bookDAO.getAllBooks();

        if (categoryParam != null && !categoryParam.isEmpty()) {
            int categoryId = Integer.parseInt(categoryParam);
            books = books.stream()
                    .filter(b -> b.getCategoryId() != null && b.getCategoryId() == categoryId)
                    .collect(Collectors.toList());
        }

        if (authorParam != null && !authorParam.isEmpty()) {
            int authorId = Integer.parseInt(authorParam);
            books = books.stream()
                    .filter(b -> b.getAuthorId() != null && b.getAuthorId() == authorId)
                    .collect(Collectors.toList());
        }

        if (publisherParam != null && !publisherParam.isEmpty()) {
            int publisherId = Integer.parseInt(publisherParam);
            books = books.stream()
                    .filter(b -> b.getPublisherId() != null && b.getPublisherId() == publisherId)
                    .collect(Collectors.toList());
        }

        if (minPriceParam != null && !minPriceParam.isEmpty()) {
            double minPrice = Double.parseDouble(minPriceParam);
            books = books.stream().filter(b -> b.getPrice() >= minPrice).collect(Collectors.toList());
        }

        if (maxPriceParam != null && !maxPriceParam.isEmpty()) {
            double maxPrice = Double.parseDouble(maxPriceParam);
            books = books.stream().filter(b -> b.getPrice() <= maxPrice).collect(Collectors.toList());
        }

        if (sort != null) {
            switch (sort) {
                case "priceAsc":
                    books.sort(Comparator.comparingDouble(Book::getPrice));
                    break;
                case "priceDesc":
                    books.sort(Comparator.comparingDouble(Book::getPrice).reversed());
                    break;
                case "nameAsc":
                    books.sort(Comparator.comparing(Book::getBookName, String.CASE_INSENSITIVE_ORDER));
                    break;
            }
        }

        req.setAttribute("books", books);
        req.setAttribute("categories", categoryDAO.getAllCategories());
        req.setAttribute("authors", authorDAO.getAllAuthors());
        req.setAttribute("publishers", publisherDAO.getAllPublishers());

        // seçili filtreleri forma geri basmak için
        req.setAttribute("selectedCategory", categoryParam);
        req.setAttribute("selectedAuthor", authorParam);
        req.setAttribute("selectedPublisher", publisherParam);
        req.setAttribute("selectedMinPrice", minPriceParam);
        req.setAttribute("selectedMaxPrice", maxPriceParam);
        req.setAttribute("selectedSort", sort);

        req.getRequestDispatcher("/catalog.jsp").forward(req, resp);
    }
}