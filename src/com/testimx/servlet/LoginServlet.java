package com.testimx.servlet;

import com.testimx.model.DataStore;
import com.testimx.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Handles user login. On successful authentication stores the username
 * into the session and redirects to the quiz servlet.
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<html><head><title>Login</title>");
            out.println("<style>");
            out.println("body {font-family: Arial; background-color:#000; color:#fff;}");
            out.println("form {width:300px; margin:100px auto; padding:20px; background:#f16b22; border-radius:8px;}");
            out.println("input[type=text], input[type=password] {width:100%; padding:8px; margin:8px 0; border:none; border-radius:4px;}");
            out.println("button {width:100%; background:#000; color:#f16b22; padding:10px; border:none; border-radius:4px; cursor:pointer;}");
            out.println("a {color:#fff; text-decoration:underline;}");
            out.println("</style>");
            out.println("</head><body>");
            out.println("</head><body>");
            out.println("<form method='post' action='login'>");
            out.println("<h2>Login</h2>");
            out.println("<input type='text' name='username' placeholder='Username' required />");
            out.println("<input type='password' name='password' placeholder='Password' required />");
            out.println("<button type='submit'>Login</button>");
            out.println("<p>No account? <a href='signup'>Sign up</a></p>");
            out.println("</form>");
            out.println("</body></html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            User user = DataStore.getUser(username);
            if (user == null || !user.getPassword().equals(password)) {
                out.println("<html><body><p style='color:red'>Invalid credentials.</p><a href='login'>Try again</a></body></html>");
                return;
            }
            // store username in session
            HttpSession session = req.getSession(true);
            session.setAttribute("username", username);
            // redirect to quiz
            resp.sendRedirect("quiz");
        }
    }
}