import java.io.IOException;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/NewAccount")
public class NewAccount extends HttpServlet {
    private static final SecureRandom RANDOM = new SecureRandom();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html; charset=UTF-8");
        HttpSession session = req.getSession(false);
        if (session == null || !"user".equals(session.getAttribute("role")) || session.getAttribute("username") == null) {
            res.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Please log in as a user.");
            return;
        }

        String username = (String) session.getAttribute("username");
        String aadhar = req.getParameter("aadhar");
        String mobile = req.getParameter("mobile");
        String email = req.getParameter("email");
        String father = req.getParameter("father_name");
        String type = req.getParameter("account_type");
        String gender = req.getParameter("gender");
        BigDecimal balance;
        try {
            balance = new BigDecimal(req.getParameter("balance"));
            if (balance.signum() < 0 || balance.scale() > 2 || balance.precision() > 14) throw new IllegalArgumentException();
        } catch (Exception ex) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Enter a valid non-negative balance.");
            return;
        }
        if (aadhar == null || !aadhar.matches("\\d{12}") || mobile == null || !mobile.matches("\\d{10}")
                || email == null || !email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")
                || father == null || father.isBlank() || type == null || type.isBlank()
                || gender == null || gender.isBlank()) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Please check the account details.");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            String accountNo;
            int inserted = 0;
            for (int attempt = 0; attempt < 5 && inserted == 0; attempt++) {
                StringBuilder n = new StringBuilder();
                for (int i = 0; i < 11; i++) n.append(RANDOM.nextInt(10));
                accountNo = n.toString();
                try (PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO accountdata (acc_no, username, aadhar, email, mobile, father_name, account_type, balance, gender) VALUES (?,?,?,?,?,?,?,?,?)")) {
                    ps.setString(1, accountNo); ps.setString(2, username); ps.setString(3, aadhar);
                    ps.setString(4, email); ps.setString(5, mobile); ps.setString(6, father);
                    ps.setString(7, type); ps.setBigDecimal(8, balance); ps.setString(9, gender);
                    inserted = ps.executeUpdate();
                } catch (java.sql.SQLException e) {
                    if (!"23505".equals(e.getSQLState())) throw e;
                }
                if (inserted > 0) {
                    req.setAttribute("createdAccountNo", accountNo);
                    req.setAttribute("createdBalance", balance);
                    req.getRequestDispatcher("/user/account-created.jsp").forward(req, res);
                    return;
                }
            }
            res.sendError(HttpServletResponse.SC_CONFLICT, "Could not generate a unique account number. Please retry.");
        } catch (Exception e) {
            getServletContext().log("Account creation failed", e);
            res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Account could not be created. Please try again.");
        }
    }
}