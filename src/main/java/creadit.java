import java.io.IOException;
import java.math.BigDecimal;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/creadit")
public class creadit extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session=req.getSession(false);
        if(session==null || !"user".equals(session.getAttribute("role")) || session.getAttribute("username")==null){res.sendRedirect("../Login.html");return;}
        String user=(String)session.getAttribute("username"), account=req.getParameter("acc_no");
        BigDecimal amount;
        try{amount=new BigDecimal(req.getParameter("amount"));if(amount.signum()<=0 || amount.compareTo(new BigDecimal("10000"))>=0 || amount.scale()>2)throw new Exception();}
        catch(Exception e){res.sendError(400,"Enter a valid amount below 10000.");return;}
        try(Connection con=DBConnection.getConnection()){
            con.setAutoCommit(false);
            try{
                BigDecimal balance;
                try(PreparedStatement ps=con.prepareStatement("SELECT balance FROM accountdata WHERE acc_no=? AND username=? FOR UPDATE")){
                    ps.setString(1,account);ps.setString(2,user);
                    try(ResultSet rs=ps.executeQuery()){if(!rs.next()){con.rollback();res.sendError(404,"Account not found.");return;}balance=rs.getBigDecimal(1);}
                }
                BigDecimal updated=balance.add(amount);
                try(PreparedStatement ps=con.prepareStatement("UPDATE accountdata SET balance=? WHERE acc_no=? AND username=?")){
                    ps.setBigDecimal(1,updated);ps.setString(2,account);ps.setString(3,user);ps.executeUpdate();
                }
                try(PreparedStatement ps=con.prepareStatement("INSERT INTO transactions(username,amount,acc_no,trans_type,description) VALUES(?,?,?,'CREDIT',?)")){
                    ps.setString(1,user);ps.setBigDecimal(2,amount);ps.setString(3,account);ps.setString(4,"Demo credit");ps.executeUpdate();
                }
                con.commit();req.setAttribute("acc_no",account);req.setAttribute("amount",amount);req.setAttribute("newbalance",updated);
                req.getRequestDispatcher("successfulcreadit.jsp").forward(req,res);
            }catch(Exception e){con.rollback();throw e;}
        }catch(Exception e){getServletContext().log("Credit operation failed",e);if(!res.isCommitted())res.sendError(500,"Credit could not be processed.");}
    }
}