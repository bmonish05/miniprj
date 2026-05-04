package servlet;

import model.*;
import java.io.IOException;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServlet;

public class loginservlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        user u = datastore.user.get(user);

        if(u != null && u.getPassword().equals(pass)){
            HttpSession session = req.getSession();
            session.setAttribute("user", user);
            res.sendRedirect("quiz");
        } else {
            res.getWriter().println("Invalid Login");
        }
    }
}