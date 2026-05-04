package servlet;

import model.*;
import java.io.IOException;
import java.util.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class submitservlet extends HttpServlet {
	
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

	    System.out.println("SUBMIT SERVLET HIT");

	    HttpSession session = req.getSession(false);

	    if (session == null) {
	        res.sendRedirect("login.jsp");
	        return;
	    }

	    List<Question> quiz = (List<Question>) session.getAttribute("quiz");

	    if (quiz == null) {
	        res.sendRedirect("login.jsp");
	        return;
	    }

	    int correct = 0;

	    for(int i=0;i<quiz.size();i++){
	        String ans = req.getParameter("q"+i);

	        if(ans != null &&
	           Integer.parseInt(ans) == quiz.get(i).getCorrectAnswer()){
	            correct++;
	        }
	    }

	    int incorrect = quiz.size() - correct;

	    String user = (String) session.getAttribute("user");
	    DataStore.results.add(new Result(user, correct, incorrect));

	    req.setAttribute("correct", correct);
	    req.setAttribute("incorrect", incorrect);

	    req.getRequestDispatcher("result.jsp").forward(req, res);
	}
	}
