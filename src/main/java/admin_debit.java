import java.io.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin_debit")
public class admin_debit extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html; charset=UTF-8");
        PrintWriter out = res.getWriter();

        HttpSession session = req.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role")) || session.getAttribute("username") == null) {
            res.sendRedirect("Login.html");
            return;
        }

        String loggedInUser = (String) session.getAttribute("username");

        try {
             
             Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM transactions WHERE TRANS_TYPE = 'DEBIT' ORDER BY TRANSACTION_DATE DESC";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            // --- RESPONSIVE CSS ---
            out.println("<html><head>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<style>");
            out.println("@import url('https://fonts.googleapis.com/css2?family=Inter:wght@400;600&display=swap');");
            
            out.println("body { font-family: 'Inter', sans-serif; background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%); margin: 0; padding: 15px; min-height: 100vh; }");
            out.println(".card { background: white; border-radius: 15px; box-shadow: 0 10px 30px rgba(0,0,0,0.1); padding: 25px; max-width: 1100px; margin: auto; }");
            
            // Mobile scroll ke liye container
            out.println(".table-container { width: 100%; overflow-x: auto; -webkit-overflow-scrolling: touch; margin-top: 20px; }");
            
            out.println("table { width: 100%; border-collapse: separate; border-spacing: 0 10px; min-width: 800px; }");
            out.println("th { background-color: #f8f9fa; color: #636e72; padding: 15px; text-align: left; text-transform: uppercase; font-size: 12px; border-bottom: 2px solid #eee; }");
            out.println("td { background-color: white; padding: 15px; border-bottom: 1px solid #f1f2f6; color: #2d3436; font-size: 14px; }");
            out.println(".badge { padding: 6px 12px; border-radius: 6px; font-size: 11px; font-weight: 600; text-transform: uppercase; }");
            out.println(".debit { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }");
            out.println(".btn { display: inline-block; padding: 12px 25px; background: #e17055; color: white; text-decoration: none; border-radius: 8px; margin-top: 20px; transition: 0.3s; font-weight: 600; }");
            out.println(".btn:hover { background: #c0392b; transform: translateY(-2px); }");
            
            out.println("@media (max-width: 600px) { .card { padding: 15px; } h2 { font-size: 1.2rem; } }");
            out.println("</style></head><body>");

            out.println("<div class='card'>");
            out.println("<h2>All Users Debit History</h2>");
            out.println("<p>Viewing data as Admin: <strong>" + loggedInUser + "</strong></p>");

            // Scroll container start
            out.println("<div class='table-container'>");
            out.println("<table><thead><tr>");
            out.println("<th>ID</th><th>User</th><th>Date & Time</th><th>Account</th><th>Amount</th><th>Status</th>");
            out.println("</tr></thead><tbody>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>#" + rs.getInt("TRANSACTION_ID") + "</td>");
                out.println("<td>" + rs.getString("USERNAME") + "</td>");

                Timestamp ts = rs.getTimestamp("TRANSACTION_DATE"); 
                SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy hh:mm:ss a"); 
                String formattedDateTime = (ts != null) ? sdf.format(ts) : "N/A";
                out.println("<td>" + formattedDateTime + "</td>");

                String acc = rs.getString("ACC_NO");
                out.println("<td>" + (acc == null || acc.isEmpty() ? "Self" : acc) + "</td>");

                out.println("<td><strong>&#8377; " + String.format("%.2f", rs.getDouble("AMOUNT")) + "</strong></td>");
                out.println("<td><span class='badge debit'>DEBIT</span></td>");
                out.println("</tr>");
            }

            out.println("</tbody></table>");
            out.println("</div>"); // Scroll container end
            
            out.println("<div style='text-align:center;'>");
            out.println("<a href='admin/admin.html' class='btn'>Back to Dashboard</a>");
            out.println("</div></div></body></html>");

            con.close();

        } catch (Exception e) {
            out.println("<div style='color:red; text-align:center; padding:20px;'>Error: " + e.getMessage() + "</div>");
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        doPost(req, res);
    }
}
