import java.io.IOException;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/chaeckbalance")
public class chaeckbalance extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html;charset=UTF-8");
        HttpSession session = req.getSession(false);
        if (session == null || !"user".equals(session.getAttribute("role")) || session.getAttribute("username") == null) {
            res.sendRedirect("../Login.html"); return;
        }
        String account = req.getParameter("acc_no");
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT balance FROM accountdata WHERE acc_no=? AND username=?")) {
            ps.setString(1, account); ps.setString(2, (String) session.getAttribute("username"));
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    req.setAttribute("balance", rs.getBigDecimal("balance"));
                    req.getRequestDispatcher("successfulbalance.jsp").forward(req, res);
                } else {
                    res.sendError(HttpServletResponse.SC_NOT_FOUND, "Account not found for this user.");
                }
            }
        } catch (Exception e) {
            getServletContext().log("Balance lookup failed", e);
            res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to retrieve balance.");
        }
    }
}