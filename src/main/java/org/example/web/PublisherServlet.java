package org.example.web;

import org.example.dao.PublisherDAO;
import org.example.model.Publisher;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/publishers")
public class PublisherServlet extends HttpServlet {

    private final PublisherDAO publisherDAO = new PublisherDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "new":
                req.getRequestDispatcher("/publisherForm.jsp").forward(req, resp);
                break;

            case "edit":
                int id = Integer.parseInt(req.getParameter("id"));
                Publisher publisher = publisherDAO.getAllPublishers().stream()
                        .filter(p -> p.getPublisherId() == id)
                        .findFirst().orElse(null);
                req.setAttribute("publisher", publisher);
                req.getRequestDispatcher("/publisherForm.jsp").forward(req, resp);
                break;

            case "delete":
                publisherDAO.deletePublisher(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect("publishers");
                break;

            default:
                req.setAttribute("publishers", publisherDAO.getAllPublishers());
                req.getRequestDispatcher("/publisherList.jsp").forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("publisherId");
        String name = req.getParameter("publisherName");

        Publisher publisher = new Publisher();
        publisher.setPublisherName(name);

        if (idParam == null || idParam.isEmpty()) {
            publisher.setPublisherId(publisherDAO.getAllPublishers().stream()
                    .mapToInt(Publisher::getPublisherId).max().orElse(0) + 1);
            publisherDAO.addPublisher(publisher);
        } else {
            publisher.setPublisherId(Integer.parseInt(idParam));
            publisherDAO.updatePublisher(publisher);
        }

        resp.sendRedirect("publishers");
    }
}