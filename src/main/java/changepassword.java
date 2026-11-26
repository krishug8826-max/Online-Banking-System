import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.sql.*;

@WebServlet("/changepassword")
public class changepassword extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String username = session == null ? null : (String) session.getAttribute("username");
        if (username == null || !"user".equals(session.getAttribute("role"))) {
            res.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Please log in again.");
            return;
        }

        String oldPassword = req.getParameter("password1");
        String newPassword = req.getParameter("password2");
        String confirm = req.getParameter("password3");
        if (oldPassword == null || newPassword == null || !newPassword.equals(confirm) || newPassword.length() < 8) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Check your passwords. New password must be at least 8 characters.");
            return;
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement select = con.prepareStatement("SELECT password FROM users WHERE username=?")) {
            select.setString(1, username);
            try (ResultSet rs = select.executeQuery()) {
                if (!rs.next() || !PasswordUtil.verifyAndUpgrade(oldPassword, rs.getString(1), con, username)) {
                    res.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Current password is incorrect.");
                    return;
                }
            }
            try (PreparedStatement update = con.prepareStatement("UPDATE users SET password=? WHERE username=?")) {
                update.setString(1, PasswordUtil.hash(newPassword));
                update.setString(2, username);
                update.executeUpdate();
            }
            res.sendRedirect("updatesuccessful.html");
        } catch (Exception e) {
            throw new ServletException("Password change could not be completed.", e);
        }
    }
}
