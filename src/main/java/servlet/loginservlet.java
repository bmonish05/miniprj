package servlet;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import model.*;

public class loginservlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        User u = DataStore.users.get(user);

        if (u != null && u.getPassword().equals(pass)) {

            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            res.sendRedirect("quiz");

        } else {
            // ✅ FIXED: send error back to JSP
            req.setAttribute("error", "Invalid Username or Password");
            req.getRequestDispatcher("login.jsp").forward(req, res);
        }
    }
}