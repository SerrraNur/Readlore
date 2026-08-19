package org.example.web;

import org.example.dao.*;
import org.example.model.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    private final BookDAO bookDAO = new BookDAO();
    private final AuthorDAO authorDAO = new AuthorDAO();
    private final PublisherDAO publisherDAO = new PublisherDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String query = req.getParameter("query");
        if (query == null) query = "";
        String lowerQuery = query.toLowerCase();

        List<Author> authors = authorDAO.getAllAuthors();
        List<Publisher> publishers = publisherDAO.getAllPublishers();

        List<Book> allBooks = bookDAO.getAllBooks();

        List<Book> results = allBooks.stream().filter(b -> {
            boolean nameMatch = b.getBookName() != null && b.getBookName().toLowerCase().contains(lowerQuery);

            boolean authorMatch = authors.stream().anyMatch(a ->
                    b.getAuthorId() != null && b.getAuthorId() == a.getAuthorId()
                            && a.getAuthorName().toLowerCase().contains(lowerQuery));

            boolean publisherMatch = publishers.stream().anyMatch(p ->
                    b.getPublisherId() != null && b.getPublisherId() == p.getPublisherId()
                            && p.getPublisherName().toLowerCase().contains(lowerQuery));

            return nameMatch || authorMatch || publisherMatch;
        }).collect(Collectors.toList());

        req.setAttribute("books", results);
        req.setAttribute("searchQuery", query);

        // login olan müşteri için normal catalog sayfası gibi göster
        if (req.getSession().getAttribute("customer") != null) {
            req.getRequestDispatcher("/searchResults.jsp").forward(req, resp);
        } else {
            req.getRequestDispatcher("/searchResultsPublic.jsp").forward(req, resp);
        }
    }
}