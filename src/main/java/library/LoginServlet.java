package library;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String sql = "SELECT * FROM users WHERE email=? AND password=?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection failed");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, email);
                ps.setString(2, password);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    HttpSession session = request.getSession();
                    session.setAttribute("email", email);
                    session.setAttribute("name", rs.getString("name"));

                    response.sendRedirect("WelcomeServlet");

                } else {

                    response.setContentType("text/html");
                    PrintWriter out = response.getWriter();

                    out.println("<h2>Invalid Email or Password!</h2>");
                    out.println("<a href='login.html'>Try Again</a>");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Database Error!");
        }
    }
}

