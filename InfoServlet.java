package lab3;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

@WebServlet("/detail")
public class InfoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        response.setContentType("text/html");

        if (session != null && session.getAttribute("login")!=null) {
            long creationTimeMillis = session.getCreationTime();
            LocalDateTime sessionCreationTime = Instant.ofEpochMilli(creationTimeMillis)
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime();

            LocalDateTime currentTime = LocalDateTime.now();
            Duration duration = Duration.between(sessionCreationTime, currentTime);

            response.getWriter().println("<h2>Session Details</h2>");
            response.getWriter().println("<p>Login: " + session.getAttribute("login") + "</p>");
            response.getWriter().println("<p>System Date: " + currentTime + "</p>");
            response.getWriter().println("<p>Session Creation Date: " + sessionCreationTime + "</p>");
            response.getWriter().println("<p>Session ID: " + session.getId() + "</p>");
            response.getWriter().println("<p>Time Elapsed: " + duration.toHours() + " hours, " + duration.toMinutesPart() + " minutes, " + duration.toSecondsPart() + " seconds</p>");
            response.getWriter().println("<a href='Logout'>Logout</a>");
        } else {
            response.getWriter().println("<p>You must log in to view this information.</p>");
        }
    }
}
