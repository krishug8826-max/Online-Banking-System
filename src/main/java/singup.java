import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/singup")
public class singup extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        res.setContentType("text/html; charset=UTF-8");
        String name = req.getParameter("username");
        String pass = req.getParameter("password");
        String email = req.getParameter("email");
        String contact = req.getParameter("contact");

        if (name == null || name.isBlank() || pass == null || pass.length() < 8) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Username and password (at least 8 characters) are required.");
            return;
        }

        String sql = "INSERT INTO users (username, password, email, contact, role) VALUES (?, ?, ?, ?, 'user')";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name.trim());
            ps.setString(2, PasswordUtil.hash(pass));
            ps.setString(3, email);
            ps.setString(4, contact);
            ps.executeUpdate();
            res.sendRedirect("registation.html?registered=1");
        } catch (SQLIntegrityConstraintViolationException e) {
            res.sendError(HttpServletResponse.SC_CONFLICT, "Username already exists.");
        } catch (SQLException e) {
            if ("23505".equals(e.getSQLState())) {
                res.sendError(HttpServletResponse.SC_CONFLICT, "Username already exists.");
            } else {
                throw new ServletException("Registration could not be completed.", e);
            }
        } catch (Exception e) {
            throw new ServletException("Registration could not be completed.", e);
        }
    }
}
