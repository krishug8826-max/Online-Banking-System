import java.io.*;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/Login")
public class Login extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String type = req.getParameter("type");
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // Demo-only administrator credentials must be moved to environment variables before public deployment.
        if ("admin".equals(type)) {
            String adminUser = System.getenv("ADMIN_USERNAME");
            String adminPassword = System.getenv("ADMIN_PASSWORD");
            if (adminUser != null && adminPassword != null &&
                adminUser.equals(username) && adminPassword.equals(password)) {
                HttpSession session = req.getSession(true);
                req.changeSessionId();
                session.setAttribute("username", username);
                session.setAttribute("role", "admin");
                res.sendRedirect("admin/admin.html");
            } else {
                res.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid administrator credentials.");
            }
            return;
        }

        if (username == null || password == null) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Username and password are required.");
            return;
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT password FROM users WHERE username=?")) {
            ps.setString(1, username.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next() && PasswordUtil.verifyAndUpgrade(password, rs.getString(1), con, username.trim())) {
                    HttpSession session = req.getSession(true);
                    req.changeSessionId();
                    session.setAttribute("username", username.trim());
                    session.setAttribute("role", "user");
                    res.sendRedirect("user/NewAccount.html");
                } else {
                    res.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid username or password.");
                }
            }
        } catch (Exception e) {
            throw new ServletException("Login could not be completed.", e);
        }
    }
}
