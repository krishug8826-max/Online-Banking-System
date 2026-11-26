import java.io.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/TransactionHistory")
public class TransactionHistory extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        // FIXED: Character encoding set ki taaki symbols sahi dikhein
        res.setContentType("text/html; charset=UTF-8");
        PrintWriter out = res.getWriter();

        HttpSession session = req.getSession(false);
        if (session == null || !"user".equals(session.getAttribute("role")) || session.getAttribute("username") == null) {
            res.sendRedirect("Login.html");
            return;
        }

        String loggedInUser = (String) session.getAttribute("username");

        try {
            
             
             // FIXED: Timezone and Encoding added in URL for Aiven Cloud
             
             Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM transactions WHERE username = ? ORDER BY transaction_date DESC";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, loggedInUser);
            ResultSet rs = ps.executeQuery();

            out.println("<html><head>");
            // FIXED: Viewport added for Mobile/Laptop adjustment
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<style>");
            out.println("@import url('https://fonts.googleapis.com/css2?family=Inter:wght@400;600&display=swap');");
            out.println("body { font-family: 'Inter', sans-serif; background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%); margin: 0; padding: 15px; min-height: 100vh; }");
            out.println(".card { background: white; border-radius: 15px; box-shadow: 0 10px 30px rgba(0,0,0,0.1); padding: 20px; max-width: 1100px; margin: auto; width: 100%; }");
            
            // FIXED: Table ko phone par katne se rokne ke liye style
            out.println(".table-container { width: 100%; overflow-x: auto; -webkit-overflow-scrolling: touch; }");
            out.println("table { width: 100%; border-collapse: separate; border-spacing: 0 10px; min-width: 600px; }");
            
            out.println("th { background-color: #f8f9fa; color: #636e72; padding: 12px; text-align: left; text-transform: uppercase; font-size: 11px; letter-spacing: 1px; }");
            out.println("td { background-color: white; padding: 12px; border-top: 1px solid #f1f2f6; border-bottom: 1px solid #f1f2f6; color: #2d3436; font-size: 13px; }");
            out.println(".badge { padding: 5px 10px; border-radius: 6px; font-size: 10px; font-weight: 600; text-transform: uppercase; }");
            out.println(".credit { background: #d4edda; color: #155724; }");
            out.println(".debit { background: #f8d7da; color: #721c24; }");
            out.println(".transfer { background: #fff3cd; color: #856404; }");
            out.println(".btn { display: inline-block; padding: 10px 20px; background: #1a4a8e; color: white !important; text-decoration: none; border-radius: 8px; margin-top: 20px; transition: 0.3s; font-size: 14px; }");
            out.println("h2 { font-size: 20px; margin-bottom: 10px; }");
            out.println("</style></head><body>");

            out.println("<div class='card'>");
            out.println("<h2>Transaction History</h2>");
            out.println("<p style='color:#636e72; font-size: 13px;'>Account Activity for: <strong>" + loggedInUser + "</strong></p>");

            // FIXED: Table container div added
            out.println("<div class='table-container'>");
            out.println("<table><thead><tr>");
            out.println("<th>ID</th><th>Date & Time</th><th>Description</th><th>Account No</th><th>Amount</th><th>Status</th>");
            out.println("</tr></thead><tbody>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>#" + rs.getInt("TRANSACTION_ID") + "</td>");

                Timestamp ts = rs.getTimestamp("TRANSACTION_DATE");
                SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy hh:mm a");
                String formattedDate = (ts != null) ? sdf.format(ts) : "N/A";
                out.println("<td>" + formattedDate + "</td>");

                String type = rs.getString("TRANS_TYPE");
                if (type == null) type = "DEBIT"; 
                
                out.println("<td>" + type + "</td>");

                String acc = rs.getString("ACC_NO");
                out.println("<td>" + (acc == null || acc.isEmpty() ? "Self" : acc) + "</td>");

                out.println("<td><strong>&#8377; " + rs.getDouble("AMOUNT") + "</strong></td>");

                String badgeClass = type.toLowerCase();
                out.println("<td><span class='badge " + badgeClass + "'>" + type + "</span></td>");
                
                out.println("</tr>");
            }

            out.println("</tbody></table></div>"); // Table container close
            out.println("<div style='text-align:center;'>");
            out.println("<a href='user/NewAccount.html' class='btn'>Back to Dashboard</a>");
            out.println("</div></div></body></html>");

            con.close();
        } catch (Exception e) {
            out.println("<div style='color:red; text-align:center; padding:20px;'>Error: " + e.getMessage() + "</div>");
        }
    }
}
