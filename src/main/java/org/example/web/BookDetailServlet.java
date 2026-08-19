package org.example.web;

import org.example.dao.BookDAO;
import org.example.dao.QuestionDAO;
import org.example.dao.ReviewDAO;
import org.example.model.Book;
import org.example.model.Customer;
import org.example.model.Question;
import org.example.model.Review;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/bookDetail")
public class BookDetailServlet extends HttpServlet {

    private final BookDAO bookDAO = new BookDAO();
    private final ReviewDAO reviewDAO = new ReviewDAO();
    private final QuestionDAO questionDAO = new QuestionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Customer customer = (Customer) session.getAttribute("customer");
        if (customer == null) {
            resp.sendRedirect("login");
            return;
        }

        int bookId = Integer.parseInt(req.getParameter("id"));
        Book book = bookDAO.getBookById(bookId);
        List<Review> reviews = reviewDAO.getReviewsByBook(bookId);
        double avgRating = reviewDAO.getAverageRating(bookId);
        List<Question> questions = questionDAO.getQuestionsByBook(bookId);

        boolean canReview = reviewDAO.hasPurchased(customer.getCustomerId(), bookId)
                && !reviewDAO.hasReviewed(customer.getCustomerId(), bookId);

        req.setAttribute("book", book);
        req.setAttribute("reviews", reviews);
        req.setAttribute("avgRating", avgRating);
        req.setAttribute("canReview", canReview);
        req.setAttribute("questions", questions);

        req.getRequestDispatcher("/bookDetail.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Customer customer = (Customer) session.getAttribute("customer");
        if (customer == null) {
            resp.sendRedirect("login");
            return;
        }

        String formType = req.getParameter("formType");
        int bookId = Integer.parseInt(req.getParameter("bookId"));

        if ("review".equals(formType)) {
            int rating = Integer.parseInt(req.getParameter("rating"));
            String comment = req.getParameter("comment");

            if (reviewDAO.hasPurchased(customer.getCustomerId(), bookId)
                    && !reviewDAO.hasReviewed(customer.getCustomerId(), bookId)
                    && rating >= 1 && rating <= 5) {

                Review review = new Review();
                review.setCustomerId(customer.getCustomerId());
                review.setBookId(bookId);
                review.setRating(rating);
                review.setComment(comment);
                review.setReviewDate(Date.valueOf(LocalDate.now()));
                reviewDAO.addReview(review);
            }

        } else if ("question".equals(formType)) {
            String questionText = req.getParameter("questionText");
            Book book = bookDAO.getBookById(bookId);

            if (book != null && questionText != null && !questionText.isBlank()) {
                Question q = new Question();
                q.setBookId(bookId);
                q.setCustomerId(customer.getCustomerId());
                q.setSellerId(book.getSellerId()); // kitabın satıcısına gidecek
                q.setQuestionText(questionText);
                q.setQuestionDate(Date.valueOf(LocalDate.now()));
                questionDAO.addQuestion(q);
            }
        }

        resp.sendRedirect("bookDetail?id=" + bookId);
    }
}