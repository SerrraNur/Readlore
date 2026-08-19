package org.example.web;

import org.example.dao.QuestionDAO;
import org.example.model.Question;
import org.example.model.Seller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/sellerQuestions")
public class SellerQuestionServlet extends HttpServlet {

    private final QuestionDAO questionDAO = new QuestionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Seller seller = (Seller) session.getAttribute("seller");
        if (seller == null) {
            resp.sendRedirect("login");
            return;
        }

        List<Question> questions = questionDAO.getQuestionsBySeller(seller.getSellerId());
        req.setAttribute("questions", questions);
        req.getRequestDispatcher("/sellerQuestions.jsp").forward(req, resp);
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

        int questionId = Integer.parseInt(req.getParameter("questionId"));
        String answerText = req.getParameter("answerText");

        // güvenlik: bu soru gerçekten bu satıcıya mı sorulmuş?
        Question q = questionDAO.getQuestionById(questionId);
        if (q != null && q.getSellerId() != null && q.getSellerId() == seller.getSellerId()) {
            questionDAO.answerQuestion(questionId, answerText, Date.valueOf(LocalDate.now()));
        }

        resp.sendRedirect("sellerQuestions");
    }
}