import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            res.sendError(HttpServletResponse.SC_FORBIDDEN, "Administrator access required."); return;
        }
        String action = req.getParameter("action");
        String account = req.getParameter("accno");
        if (account == null || account.isBlank()) { res.sendError(400, "Account number required."); return; }
        try (Connection con = DBConnection.getConnection()) {
            if ("delete".equals(action)) {
                con.setAutoCommit(false);
                try {
                    try (PreparedStatement ps = con.prepareStatement("DELETE FROM transactions WHERE acc_no=?")) {
                        ps.setString(1, account); ps.executeUpdate();
                    }
                    int count;
                    try (PreparedStatement ps = con.prepareStatement("DELETE FROM accountdata WHERE acc_no=?")) {
                        ps.setString(1, account); count = ps.executeUpdate();
                    }
                    con.commit();
                    res.sendRedirect("admin/AccountDetails.jsp?msg=" + (count > 0 ? "Deleted" : "NotFound"));
                } catch (Exception ex) { con.rollback(); throw ex; }
            } else {
                String name=req.getParameter("name"), mobile=req.getParameter("mobile"), email=req.getParameter("email");
                BigDecimal balance=new BigDecimal(req.getParameter("balance"));
                if (balance.signum()<0 || balance.scale()>2 || balance.precision()>14
                        || mobile==null || !mobile.matches("\\d{10}") || email==null || !email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")
                        || name==null || name.isBlank()) { res.sendError(400,"Invalid account details."); return; }
                try (PreparedStatement ps=con.prepareStatement("UPDATE accountdata SET username=?, mobile=?, email=?, balance=? WHERE acc_no=?")) {
                    ps.setString(1,name); ps.setString(2,mobile); ps.setString(3,email); ps.setBigDecimal(4,balance); ps.setString(5,account);
                    int count=ps.executeUpdate();
                    res.sendRedirect("admin/AccountDetails.html?msg="+(count>0?"Updated":"NotFound"));
                }
            }
        } catch (Exception e) {
            getServletContext().log("Admin account update failed",e);
            res.sendError(500,"The account could not be updated.");
        }
    }
}