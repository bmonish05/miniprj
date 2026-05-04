package servlet;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.*;

import model.*;

public class quizservlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        List<Question> quiz = QuestionBank.getRandom25();

        session.setAttribute("quiz", quiz);

        req.getRequestDispatcher("quiz.jsp").forward(req, res);
    }
}