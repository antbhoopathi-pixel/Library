package library;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session != null &&
            session.getAttribute("email") != null) {

            String name = (String) session.getAttribute("name");

            out.println("<html>");
            out.println("<head><title>Welcome</title></head>");
            out.println("<body>");

            out.println("<h1>Library Management System</h1>");

            out.println("<h2>Welcome " + name + "</h2>");

            out.println("<h3>Login Successful!</h3>");

            out.println("<h3>Library Services</h3>");

            out.println("<p>1. View Books</p>");
            out.println("<p>2. Borrow Books</p>");
            out.println("<p>3. Return Books</p>");

            out.println("<a href='LogoutServlet'>Logout</a>");

            out.println("</body>");
            out.println("</html>");

        } else {

            response.sendRedirect("login.html");
        }
    }
}

