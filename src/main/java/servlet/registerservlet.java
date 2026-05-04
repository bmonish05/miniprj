package servlet;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import model.*;

public class registerservlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if (user == null || user.isEmpty() || pass == null || pass.isEmpty()) {
            req.setAttribute("error", "All fields required");
            req.getRequestDispatcher("register.jsp").forward(req, res);
            return;
        }

        DataStore.users.put(user, new User(user, pass));

        res.sendRedirect("login.jsp");
    }
}