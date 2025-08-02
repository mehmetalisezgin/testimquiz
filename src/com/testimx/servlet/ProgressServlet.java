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
import java.util.ArrayList;
import java.util.List;

/**
 * Displays a bar chart of the user's quiz scores using Chart.js.
 */
@WebServlet(name = "ProgressServlet", urlPatterns = {"/progress"})
public class ProgressServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String username = session != null ? (String) session.getAttribute("username") : null;
        if (username == null) {
            resp.sendRedirect("login");
            return;
        }
        User user = DataStore.getUser(username);
        List<Integer> scores = user != null ? user.getScores() : new ArrayList<>();
        // Build labels and data arrays as JavaScript strings
        StringBuilder labels = new StringBuilder("[");
        StringBuilder data = new StringBuilder("[");
        for (int i = 0; i < scores.size(); i++) {
            labels.append("'Quiz ").append(i + 1).append("'");
            data.append(scores.get(i));
            if (i < scores.size() - 1) {
                labels.append(",");
                data.append(",");
            }
        }
        labels.append("]");
        data.append("]");
        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<html><head><title>Progress</title>");
            out.println("<script src='https://cdn.jsdelivr.net/npm/chart.js'></script>");
            out.println("<style>body{font-family:Arial;background:#000;color:#fff;padding:20px;}" +
                    "canvas{background:#fff;border-radius:8px;}" +
                    "h1{color:#f16b22;}</style>");
            out.println("</head><body>");
            out.println("<h1>Your Progress</h1>");
            out.println("<canvas id='progressChart' width='600' height='400'></canvas>");
            out.println("<script>const ctx=document.getElementById('progressChart').getContext('2d');" +
                    "const chart=new Chart(ctx,{type:'bar',data:{labels:" + labels + ",datasets:[{label:'Scores',data:" + data + ",backgroundColor:'rgba(241,107,34,0.6)',borderColor:'#f16b22',borderWidth:1}]},options:{scales:{y:{beginAtZero:true,title:{display:true,text:'Score'}},x:{title:{display:true,text:'Quiz Number'}}}}});</script>");
            out.println("</body></html>");
        }
    }
}