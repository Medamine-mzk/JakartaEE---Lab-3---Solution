package lab3;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/verif")
public class AuthenticationServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String login = request.getParameter("login");
        String password = request.getParameter("password");

        // Perform authentication logic
        if ("guest".equals(login) && "horizon2024".equals(password)) {
            HttpSession session = request.getSession(true);
            session.setAttribute("login", login);
            response.sendRedirect("index_3.jsp?message=Authentication%20successful!");
        } else {
            response.sendRedirect("login.jsp?error=Invalid%20credentials");
        }
    }
}
