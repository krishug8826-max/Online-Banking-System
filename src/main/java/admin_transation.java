// ... (Imports same rahenge)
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

//... (Imports same rahenge)

@WebServlet("/admin_transation")
public class admin_transation extends HttpServlet {
 protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
     res.setContentType("text/html; charset=UTF-8");
     PrintWriter out = res.getWriter();

     // Session Check
     HttpSession session = req.getSession(false);
     if (session == null || !"admin".equals(session.getAttribute("role")) || session.getAttribute("username") == null) {
         res.sendRedirect("Login.html");
         return;
     }

     try {
          
          Connection con = DBConnection.getConnection();

         String query = "SELECT * FROM transactions ORDER BY TRANSACTION_DATE DESC";
         PreparedStatement ps = con.prepareStatement(query);
         ResultSet rs = ps.executeQuery();

         // --- RESPONSIVE CSS SECTION ---
         out.println("<html><head>");
         out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
         out.println("<style>");
         out.println("body { font-family: 'Inter', sans-serif; background: #f4f7f6; margin: 0; padding: 15px; }");
         out.println(".card { background: white; border-radius: 12px; padding: 20px; box-shadow: 0 5px 15px rgba(0,0,0,0.1); max-width: 1100px; margin: 20px auto; }");
         
         // Table container for mobile scroll
         out.println(".table-container { width: 100%; overflow-x: auto; -webkit-overflow-scrolling: touch; margin-top: 20px; }");
         
         out.println("table { width: 100%; border-collapse: collapse; min-width: 900px; }");
         out.println("th, td { padding: 12px; border-bottom: 1px solid #ddd; text-align: left; font-size: 14px; }");
         out.println("th { background-color: #f8f9fa; color: #1a4a8e; font-weight: 600; }");
         out.println(".badge { padding: 6px 10px; border-radius: 4px; font-size: 11px; font-weight: bold; text-transform: uppercase; border: 1px solid rgba(0,0,0,0.1); }");
         out.println(".credit { background: #d4edda; color: #155724; }");
         out.println(".debit { background: #f8d7da; color: #721c24; }");
         out.println(".transfer { background: #fff3cd; color: #856404; }");
         out.println(".btn { display: inline-block; background: #1a4a8e; color: white; padding: 12px 20px; text-decoration: none; border-radius: 5px; margin-top: 20px; transition: 0.3s; font-weight: bold; }");
         out.println(".btn:hover { background: #00a1e1; }");
         
         out.println("@media (max-width: 600px) { h2 { font-size: 18px; } }");
         out.println("</style></head><body>");

         out.println("<div class='card'>");
         out.println("<h2>Master Transaction Audit Log</h2>");
         out.println("<p style='font-size: 14px; color: #666;'>Showing all history logs for internal audit.</p>");
         
         // Table container start
         out.println("<div class='table-container'>");
         out.println("<table><thead><tr>");
         out.println("<th>ID</th><th>User</th><th>Date & Time</th><th>Target Acc/Remark</th><th>Amount</th><th>Type</th>");
         out.println("</tr></thead><tbody>");

         while (rs.next()) {
             String type = rs.getString("TRANS_TYPE");
             String badgeClass = "";
             
             if ("CREDIT".equalsIgnoreCase(type)) badgeClass = "credit";
             else if ("DEBIT".equalsIgnoreCase(type)) badgeClass = "debit";
             else badgeClass = "transfer";

             out.println("<tr>");
             out.println("<td>#" + rs.getInt("TRANSACTION_ID") + "</td>");
             out.println("<td><strong>" + rs.getString("USERNAME") + "</strong></td>");
             
             Timestamp ts = rs.getTimestamp("TRANSACTION_DATE");
             String dateStr = (ts != null) ? new SimpleDateFormat("dd-MMM-yyyy hh:mm a").format(ts) : "N/A";
             out.println("<td style='white-space:nowrap;'>" + dateStr + "</td>");

             String acc = rs.getString("ACC_NO");
             out.println("<td>" + (acc == null || acc.isEmpty() ? "Self/Cash" : "To: " + acc) + "</td>");

             out.println("<td><strong style='color:#2d3436;'>&#8377;" + String.format("%.2f", rs.getDouble("AMOUNT")) + "</strong></td>");
             out.println("<td><span class='badge " + badgeClass + "'>" + type + "</span></td>");
             out.println("</tr>");
         }

         out.println("</tbody></table>");
         out.println("</div>"); // Table container end
         
         out.println("<br><a href='admin/admin.html' class='btn'>Back to Dashboard</a>");
         out.println("</div></body></html>");

         con.close();
     } catch (Exception e) {
         out.println("<div style='color:red; text-align:center;'>Error: " + e.getMessage() + "</div>");
     }
 }
 
 protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
     doPost(req, res);
 }
}
