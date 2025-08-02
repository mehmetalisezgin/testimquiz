package com.testimx.servlet;

import com.testimx.model.DataStore;
import com.testimx.model.Question;
import com.testimx.model.QuizSession;
import com.testimx.model.User;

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
 * Core quiz engine servlet. Displays questions in random order without
 * repetition using QuizSession and processes user answers.
 */
@WebServlet(name = "QuizServlet", urlPatterns = {"/quiz"})
public class QuizServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            // user not logged in
            resp.sendRedirect("login");
            return;
        }
        QuizSession quizSession = (QuizSession) session.getAttribute("quizSession");
        if (quizSession == null) {
            // start new quiz session
            quizSession = new QuizSession(DataStore.getQuestions().size());
            session.setAttribute("quizSession", quizSession);
            int qIndex = quizSession.nextQuestion();
            session.setAttribute("currentQuestionIndex", qIndex);
        }
        Integer currentIndex = (Integer) session.getAttribute("currentQuestionIndex");
        if (currentIndex == null || currentIndex == -1) {
            // no more questions; redirect to result
            resp.sendRedirect("result");
            return;
        }
        List<Question> questions = DataStore.getQuestions();
        Question q = questions.get(currentIndex);
        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<html><head><title>Quiz</title>");
            out.println("<style>body{font-family:Arial;background:#000;color:#fff;padding:20px;}" +
                    "form{background:#f16b22;padding:20px;border-radius:8px;}" +
                    "h2{margin-top:0;}" +
                    "label{display:block;margin:8px 0;}" +
                    "button{background:#000;color:#f16b22;padding:10px;border:none;border-radius:4px;cursor:pointer;margin-top:10px;}</style>");
            out.println("</head><body>");
            out.println("<h1>TestimX Quiz</h1>");
            // progress
            int total = questions.size();
            int answered = quizSession == null ? 0 : quizSession.getScore() +  (quizSession == null ? 0 : Math.max(0, quizSession.getScore()));
            out.printf("<p>Question %d of %d</p>", (quizSession == null ? 1 : quizSession.getScore() + 1), total);
            out.println("<form method='post' action='quiz'>");
            out.println("<h2>" + escapeHtml(q.getPrompt()) + "</h2>");
            List<String> opts = q.getOptions();
            for (int i = 0; i < opts.size(); i++) {
                String option = opts.get(i);
                out.println("<label><input type='radio' name='answer' value='" + i + "' required> " + escapeHtml(option) + "</label>");
            }
            out.println("<button type='submit'>Submit</button>");
            out.println("</form>");
            out.println("</body></html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            resp.sendRedirect("login");
            return;
        }
        QuizSession quizSession = (QuizSession) session.getAttribute("quizSession");
        Integer currentIndex = (Integer) session.getAttribute("currentQuestionIndex");
        if (quizSession == null || currentIndex == null || currentIndex == -1) {
            resp.sendRedirect("result");
            return;
        }
        // check answer
        String answerParam = req.getParameter("answer");
        if (answerParam != null) {
            try {
                int answerIndex = Integer.parseInt(answerParam);
                Question q = DataStore.getQuestions().get(currentIndex);
                if (answerIndex == q.getCorrectIndex()) {
                    quizSession.incrementScore();
                }
            } catch (NumberFormatException e) {
                // ignore invalid answer
            }
        }
        // move to next question
        int nextIndex = quizSession.nextQuestion();
        session.setAttribute("currentQuestionIndex", nextIndex);
        if (nextIndex == -1) {
            // quiz finished
            int finalScore = quizSession.getScore();
            // record score for user
            User user = DataStore.getUser((String) session.getAttribute("username"));
            if (user != null) {
                user.addScore(finalScore);
            }
            session.setAttribute("finalScore", finalScore);
            // remove quiz session
            session.removeAttribute("quizSession");
            session.removeAttribute("currentQuestionIndex");
            resp.sendRedirect("result");
        } else {
            resp.sendRedirect("quiz");
        }
    }

    private static String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}