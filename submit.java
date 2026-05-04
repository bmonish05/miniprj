package servlet;

import model.*;
import java.io.IOException;
import java.util.*;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;

public class submit extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        List<questions> quiz = (List<questions>) session.getAttribute("quiz");

        int correct = 0;

        for(int i=0;i<quiz.size();i++){
            String ans = req.getParameter("q"+i);

            if(ans != null && Integer.parseInt(ans) == quiz.get(i).getCorrectAnswer()){
                correct++;
            }
        }

        int incorrect = quiz.size() - correct;

        String user = (String) session.getAttribute("user");
        datastore.result.add(new result(user, correct, incorrect));

        req.setAttribute("correct", correct);
        req.setAttribute("incorrect", incorrect);

        req.getRequestDispatcher("result.jsp").forward(req, res);
    }
}