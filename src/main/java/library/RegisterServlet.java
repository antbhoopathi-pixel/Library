package library;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String sql = "INSERT INTO users(name,email,password) VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                out.println("Database connection failed");
                return;
            }

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            int result = ps.executeUpdate();

            if (result > 0) {
                out.println("<h2>Registration Successful!</h2>");
                out.println("<a href='login.html'>Login Now</a>");
            }

            ps.close();

        } catch (SQLIntegrityConstraintViolationException e) {
            out.println("<h2>Email already registered!</h2>");
            out.println("<a href='register.html'>Try Again</a>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("Error: " + e.getMessage());
        }
    }
}