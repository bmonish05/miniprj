package servlet;

import model.*;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;

public class registerservlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if (user == null || pass == null || user.isEmpty() || pass.isEmpty()) {
            res.getWriter().println("Invalid Input");
            return;
        }

        datastore.user.put(user, new user(user, pass));
        res.sendRedirect("login.jsp");
    }
}