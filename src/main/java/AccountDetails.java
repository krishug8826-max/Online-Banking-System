import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AccountDetails")
public class AccountDetails extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html; charset=UTF-8");
        PrintWriter out = res.getWriter();
        jakarta.servlet.http.HttpSession session = req.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            res.sendError(HttpServletResponse.SC_FORBIDDEN, "Administrator access required.");
            return;
        }

        try {
             
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from accountdata");
            ResultSet rs = ps.executeQuery();

            // --- RESPONSIVE CSS START ---
            out.println("<html><head>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<style>");
            out.println("body { font-family: 'Segoe UI', Tahoma, sans-serif; background-color: #f4f7f6; margin: 0; padding: 20px; }");
            out.println(".container { background: white; padding: 20px; border-radius: 12px; box-shadow: 0 5px 15px rgba(0,0,0,0.1); }");
            out.println("h2 { color: #28328c; text-align: center; margin-bottom: 20px; text-transform: uppercase; letter-spacing: 1px; }");
            
            // Table ko mobile par scrollable banane ka jaadu yahan hai
            out.println(".table-wrapper { width: 100%; overflow-x: auto; -webkit-overflow-scrolling: touch; border-radius: 8px; border: 1px solid #ddd; }");
            
            out.println("table { border-collapse: collapse; width: 100%; min-width: 1200px; background: white; }");
            out.println("th { background-color: #28328c; color: white; padding: 12px 15px; text-align: left; font-size: 13px; text-transform: uppercase; }");
            out.println("td { border-bottom: 1px solid #eee; padding: 10px 15px; text-align: left; color: #444; font-size: 14px; }");
            out.println("tr:hover { background-color: #f9f9f9; }");
            out.println(".no-wrap { white-space: nowrap; }");
            out.println(".btn-update { background: #2ecc71; color: white; padding: 5px 12px; text-decoration: none; border-radius: 4px; font-weight: bold; font-size: 12px; }");
            out.println(".btn-update:hover { background: #27ae60; }");
            out.println("</style></head><body>");

            out.println("<div class='container'>");
            out.println("<h2><i class='fas fa-users'></i> Customer Account Management</h2>");
            
            // Table wrapper start
            out.println("<div class='table-wrapper'>");
            out.println("<table><thead>");
            out.println("<tr>");
            out.println("<th>SER NO.</th><th>NAME</th><th>ACCOUNT NO.</th><th>ADHAR NO.</th><th>MOBILE NO.</th><th>EMAIL</th><th>FATHER</th><th>TYPE</th><th>BALANCE</th><th>GENDER</th><th>ACTION</th>");
            out.println("</tr></thead><tbody>");

            int serno = 1;
            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + serno + "</td>");
                out.println("<td><strong>" + rs.getString("username") + "</strong></td>");
                out.println("<td class='no-wrap'>" + rs.getString("acc_no") + "</td>");
                out.println("<td class='no-wrap'>" + rs.getString("aadhar") + "</td>");
                out.println("<td class='no-wrap'>" + rs.getString("MOBILE") + "</td>"); 
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("<td>" + rs.getString("father_name") + "</td>");
                out.println("<td>" + rs.getString("account_type") + "</td>");
                out.println("<td><strong>&#8377; " + rs.getString("balance") + "</strong></td>");
                out.println("<td>" + rs.getString("gender") + "</td>");
                out.println("<td><a href='update.jsp?accno="+ rs.getString("acc_no")+"' class='btn-update'>UPDATE</a></td>");
                out.println("</tr>");
                serno++;
            }
            out.println("</tbody></table>");
            out.println("</div>"); // Table wrapper end
            
            out.println("<p style='margin-top:15px; font-size:12px; color:#666;'>* Scroll horizontally to view full details on mobile devices.</p>");
            out.println("</div></body></html>");
            
            con.close();
        } catch (Exception e) {
            out.println("<p style='color:red; text-align:center;'>Error: " + e.getMessage() + "</p>");
        }
    }
}
