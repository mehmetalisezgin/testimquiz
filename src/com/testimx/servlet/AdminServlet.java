package com.testimx.servlet;

import com.testimx.model.DataStore;
import com.testimx.model.Question;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * Administration panel for managing quiz questions. Provides a simple
 * CRUD interface to list existing questions and add or remove questions.
 */
@WebServlet(name = "AdminServlet", urlPatterns = {"/admin"})
public class AdminServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String username = session != null ? (String) session.getAttribute("username") : null;
        if (username == null || !username.equals("admin")) {
            // only admin user can access
            resp.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = resp.getWriter()) {
                out.println("<html><body><p style='color:red'>Access denied.</p><a href='login'>Login as admin</a></body></html>");
            }
            return;
        }
        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<html><head><title>Admin Panel</title>");
            out.println("<style>body{font-family:Arial;background:#000;color:#fff;padding:20px;}" +
                    "table{width:100%;border-collapse:collapse;margin-bottom:20px;}" +
                    "th,td{border:1px solid #fff;padding:8px;text-align:left;}" +
                    "form{background:#f16b22;padding:20px;border-radius:8px;margin-bottom:20px;}" +
                    "input[type=text],input[type=number]{width:100%;padding:6px;margin:4px 0;border:none;border-radius:4px;}" +
                    "button{background:#000;color:#f16b22;padding:8px 12px;border:none;border-radius:4px;cursor:pointer;margin-top:8px;}" +
                    "h2{margin-top:0;}");
            out.println("</head><body>");
            out.println("<h1>Admin Panel - Manage Questions</h1>");
            // Table of questions
            List<Question> qlist = DataStore.getQuestions();
            out.println("<h2>Existing Questions</h2>");
            out.println("<table><tr><th>#</th><th>Prompt</th><th>Options</th><th>Correct</th><th>Delete</th></tr>");
            for (int i = 0; i < qlist.size(); i++) {
                Question q = qlist.get(i);
                out.printf("<tr><td>%d</td><td>%s</td><td>%s</td><td>%d</td>" +
                        "<td><form method='post' action='admin' style='display:inline;'><input type='hidden' name='delete' value='%d'/><button type='submit'>Delete</button></form></td></tr>",
                        i + 1, escapeHtml(q.getPrompt()), escapeHtml(String.join(", ", q.getOptions())), q.getCorrectIndex(), i);
            }
            out.println("</table>");
            // Form to add question
            out.println("<h2>Add New Question</h2>");
            out.println("<form method='post' action='admin'>");
            out.println("<label>Prompt:</label><input type='text' name='prompt' required />");
            out.println("<label>Option 1:</label><input type='text' name='opt0' required />");
            out.println("<label>Option 2:</label><input type='text' name='opt1' required />");
            out.println("<label>Option 3:</label><input type='text' name='opt2' required />");
            out.println("<label>Option 4:</label><input type='text' name='opt3' required />");
            out.println("<label>Correct Option Index (0-3):</label><input type='number' name='correct' min='0' max='3' required />");
            out.println("<button type='submit'>Add Question</button>");
            out.println("</form>");
            out.println("</body></html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String username = session != null ? (String) session.getAttribute("username") : null;
        if (username == null || !username.equals("admin")) {
            resp.sendRedirect("admin");
            return;
        }
        // check if deletion
        String deleteIndex = req.getParameter("delete");
        if (deleteIndex != null) {
            try {
                int idx = Integer.parseInt(deleteIndex);
                DataStore.removeQuestion(idx);
            } catch (NumberFormatException e) {
                // ignore
            }
            resp.sendRedirect("admin");
            return;
        }
        // adding new question
        String prompt = req.getParameter("prompt");
        String opt0 = req.getParameter("opt0");
        String opt1 = req.getParameter("opt1");
        String opt2 = req.getParameter("opt2");
        String opt3 = req.getParameter("opt3");
        String correct = req.getParameter("correct");
        if (prompt != null && opt0 != null && opt1 != null && opt2 != null && opt3 != null && correct != null) {
            try {
                int correctIndex = Integer.parseInt(correct);
                List<String> options = new java.util.ArrayList<>();
                options.add(opt0);
                options.add(opt1);
                options.add(opt2);
                options.add(opt3);
                DataStore.addQuestion(new Question(prompt, options, correctIndex));
            } catch (NumberFormatException e) {
                // ignore invalid input
            }
        }
        resp.sendRedirect("admin");
    }

    private static String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}