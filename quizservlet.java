package servlet;

import model.*;
import java.io.IOException;
import java.util.*;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;

public class quizservlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if(session == null || session.getAttribute("user") == null){
            res.sendRedirect("login.jsp");
            return;
        }

        List<questions> quiz = questionbank.getRandom25();
        session.setAttribute("quiz", quiz);

        req.getRequestDispatcher("quiz.jsp").forward(req, res);
    }
}