// ... (baaki imports wahi rahenge)
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

//... (imports wahi rahenge)

@WebServlet("/admin_creadit")
public class admin_creadit extends HttpServlet {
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

         String query = "SELECT * FROM transactions WHERE TRANS_TYPE = 'CREDIT'";
         PreparedStatement ps = con.prepareStatement(query);
         ResultSet rs = ps.executeQuery();

         // --- RESPONSIVE CSS SECTION ---
         out.println("<html><head>");
         out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
         out.println("<style>");
         out.println("body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f2f5; margin: 0; padding: 10px; }");
         out.println(".card { background: white; border-radius: 12px; padding: 20px; max-width: 1100px; margin: 20px auto; box-shadow: 0 4px 20px rgba(0,0,0,0.08); }");
         
         // Table ko mobile par scrollable banane ke liye ye wrapper zaruri hai
         out.println(".table-container { width: 100%; overflow-x: auto; margin-top: 20px; -webkit-overflow-scrolling: touch; }");
         
         out.println("table { width: 100%; border-collapse: collapse; min-width: 800px; }"); // min-width se scroll trigger hoga
         out.println("th, td { padding: 15px 12px; text-align: left; border-bottom: 1px solid #eee; font-size: 14px; }");
         out.println("th { background-color: #f8f9fa; color: #1a4a8e; font-weight: 600; }");
         out.println(".badge { padding: 6px 12px; border-radius: 20px; font-weight: 600; font-size: 11px; text-transform: uppercase; }");
         out.println(".credit { background: #e6fffa; color: #23856d; border: 1px solid #b2f5ea; }");
         out.println(".btn { display: inline-block; padding: 12px 24px; background: #1a4a8e; color: white; text-decoration: none; border-radius: 6px; font-weight: 500; margin-top: 20px; transition: 0.3s; }");
         out.println(".btn:hover { background: #00a1e1; }");
         
         // Heading responsive adjustments
         out.println("@media (max-width: 600px) { h2 { font-size: 18px; } p { font-size: 13px; } }");
         out.println("</style></head><body>");

         out.println("<div class='card'>");
         out.println("<h2><i class='fas fa-history'></i> All Users Credit History</h2>");
         out.println("<p>Admin: <span style='color:#1a4a8e; font-weight:bold;'>" + loggedInUser + "</span></p>");

         // Table Wrapper Start
         out.println("<div class='table-container'>");
         out.println("<table><thead><tr>");
         out.println("<th>ID</th><th>User</th><th>Date & Time</th><th>Account</th><th>Amount</th><th>Status</th>");
         out.println("</tr></thead><tbody>");

         while (rs.next()) {
             out.println("<tr>");
             out.println("<td>#" + rs.getInt("TRANSACTION_ID") + "</td>");
             out.println("<td>" + rs.getString("USERNAME") + "</td>");

             Timestamp ts = rs.getTimestamp("TRANSACTION_DATE"); 
             SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a");
             String formattedDateTime = (ts != null) ? sdf.format(ts) : "N/A";
             out.println("<td>" + formattedDateTime + "</td>");

             String acc = rs.getString("ACC_NO");
             out.println("<td>" + (acc == null ? "Self" : acc) + "</td>");
             out.println("<td><strong style='color:#2d3436;'>&#8377; " + String.format("%.2f", rs.getDouble("AMOUNT")) + "</strong></td>");
             out.println("<td><span class='badge credit'>CREDIT</span></td>");
             out.println("</tr>");
         }

         out.println("</tbody></table>");
         out.println("</div>"); // Table Wrapper End
         
         out.println("<br><a href='admin/admin.html' class='btn'>Back to Dashboard</a>");
         out.println("</div></body></html>");

         con.close();
     } catch (Exception e) {
         out.println("<div style='color:red; text-align:center; padding:50px;'>Error: " + e.getMessage() + "</div>");
     }
 }

 protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
     doPost(req, res);
 }
}
