package com.testimx.servlet;

import com.testimx.model.DataStore;
import com.testimx.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Handles user sign‑up. Presents a form to create a new account and
 * registers the user in the DataStore when submitted.
 */
@WebServlet(name = "SignupServlet", urlPatterns = {"/signup"})
public class SignupServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<html><head><title>Sign Up</title>");
            out.println("<style>body {font-family: Arial;background-color:#000;color:#fff;}" +
                    "form {width:300px;margin:100px auto;padding:20px;background:#f16b22;border-radius:8px;}" +
                    "input[type=text], input[type=password] {width:100%;padding:8px;margin:8px 0;border:none;border-radius:4px;}" +
                    "button {width:100%;background:#000;color:#f16b22;padding:10px;border:none;border-radius:4px;cursor:pointer;}" +
                    "a {color:#fff;text-decoration:underline;}");
            out.println("</head><body>");
            out.println("<form method='post' action='signup'>");
            out.println("<h2>Create Account</h2>");
            out.println("<input type='text' name='username' placeholder='Username' required />");
            out.println("<input type='password' name='password' placeholder='Password' required />");
            out.println("<button type='submit'>Sign Up</button>");
            out.println("<p>Already have an account? <a href='login'>Login</a></p>");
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
            if (DataStore.userExists(username)) {
                // user already exists
                out.println("<html><body><p style='color:red'>Username already exists.</p><a href='signup'>Try again</a></body></html>");
                return;
            }
            DataStore.addUser(new User(username, password));
            out.println("<html><body><p>Account created successfully!</p><a href='login'>Go to Login</a></body></html>");
        }
    }
}