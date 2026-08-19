package org.example.web;

import org.example.dao.AuthorDAO;
import org.example.model.Author;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/authors")
public class AuthorServlet extends HttpServlet {

    private final AuthorDAO authorDAO = new AuthorDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "new":
                req.getRequestDispatcher("/authorForm.jsp").forward(req, resp);
                break;

            case "edit":
                int id = Integer.parseInt(req.getParameter("id"));
                Author author = authorDAO.getAllAuthors().stream()
                        .filter(a -> a.getAuthorId() == id)
                        .findFirst().orElse(null);
                req.setAttribute("author", author);
                req.getRequestDispatcher("/authorForm.jsp").forward(req, resp);
                break;

            case "delete":
                authorDAO.deleteAuthor(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect("authors");
                break;

            default:
                req.setAttribute("authors", authorDAO.getAllAuthors());
                req.getRequestDispatcher("/authorList.jsp").forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("authorId");
        String name = req.getParameter("authorName");

        Author author = new Author();
        author.setAuthorName(name);

        if (idParam == null || idParam.isEmpty()) {
            author.setAuthorId(authorDAO.getAllAuthors().stream()
                    .mapToInt(Author::getAuthorId).max().orElse(0) + 1);
            authorDAO.addAuthor(author);
        } else {
            author.setAuthorId(Integer.parseInt(idParam));
            authorDAO.updateAuthor(author);
        }

        resp.sendRedirect("authors");
    }
}