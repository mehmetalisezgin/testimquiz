package com.testimx.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Shows the final score after completing the quiz.
 */
@WebServlet(name = "ResultServlet", urlPatterns = {"/result"})
public class ResultServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Integer finalScore = session != null ? (Integer) session.getAttribute("finalScore") : null;
        resp.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = resp.getWriter()) {
            out.println("<html><head><title>Quiz Result</title>");
            out.println("<style>");
            out.println("body { font-family: Arial; background: #000; color: #fff; padding: 20px; }");
            out.println("table { width: 100%; border-collapse: collapse; margin-bottom: 20px; }");
            out.println("th, td { border: 1px solid #fff; padding: 8px; text-align: left; }");
            out.println("form { background: #f16b22; padding: 20px; border-radius: 8px; margin-bottom: 20px; }");
            out.println("input[type=text], input[type=number] { width: 100%; padding: 6px; margin: 4px 0; border: none; border-radius: 4px; }");
            out.println("button { background: #000; color: #f16b22; padding: 8px 12px; border: none; border-radius: 4px; }");
            out.println("h2 { margin-top: 0; }");
            out.println("</style></head><body>");

            out.println("<div class='container'>");
            out.println("<h1>Quiz Completed</h1>");

            if (finalScore != null) {
                out.printf("<p>Your score: <strong>%d</strong></p>", finalScore);
            } else {
                out.println("<p>No score available.</p>");
            }

            out.println("<a href='quiz'>Take Quiz Again</a><br>");
            out.println("<a href='progress'>View Progress</a>");
            out.println("</div>");
            out.println("</body></html>");
        }
    }
}
