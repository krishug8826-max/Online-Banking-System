import java.io.IOException;
import java.math.BigDecimal;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/transfer")
public class transfer extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
        HttpSession session=req.getSession(false);
        if(session==null || !"user".equals(session.getAttribute("role")) || session.getAttribute("username")==null){res.sendRedirect("../Login.html");return;}
        String user=(String)session.getAttribute("username"), sender=req.getParameter("my_acc_no"), receiver=req.getParameter("target_acc_no");
        BigDecimal amount;
        try{amount=new BigDecimal(req.getParameter("amount"));if(amount.signum()<=0 || amount.scale()>2 || sender==null || receiver==null || sender.equals(receiver))throw new Exception();}
        catch(Exception e){res.sendError(400,"Invalid transfer details.");return;}
        try(Connection con=DBConnection.getConnection()){
            con.setAutoCommit(false);
            try{
                BigDecimal balance;
                try(PreparedStatement ps=con.prepareStatement("SELECT balance FROM accountdata WHERE acc_no=? AND username=? FOR UPDATE")){
                    ps.setString(1,sender);ps.setString(2,user);
                    try(ResultSet rs=ps.executeQuery()){if(!rs.next()){con.rollback();res.sendError(404,"Your source account was not found.");return;}balance=rs.getBigDecimal(1);}
                }
                if(balance.compareTo(amount)<0){con.rollback();res.sendError(400,"Insufficient balance.");return;}
                try(PreparedStatement ps=con.prepareStatement("SELECT 1 FROM accountdata WHERE acc_no=?")){
                    ps.setString(1,receiver);try(ResultSet rs=ps.executeQuery()){if(!rs.next()){con.rollback();res.sendError(404,"Receiver account not found.");return;}}
                }
                try(PreparedStatement ps=con.prepareStatement("UPDATE accountdata SET balance=balance-? WHERE acc_no=? AND username=?")){
                    ps.setBigDecimal(1,amount);ps.setString(2,sender);ps.setString(3,user);if(ps.executeUpdate()!=1)throw new SQLException("Source account update failed.");
                }
                try(PreparedStatement ps=con.prepareStatement("UPDATE accountdata SET balance=balance+? WHERE acc_no=?")){
                    ps.setBigDecimal(1,amount);ps.setString(2,receiver);if(ps.executeUpdate()!=1)throw new SQLException("Receiver account update failed.");
                }
                try(PreparedStatement ps=con.prepareStatement("INSERT INTO transactions(username,amount,acc_no,trans_type,description) VALUES(?,?,?,'TRANSFER',?)")){
                    ps.setString(1,user);ps.setBigDecimal(2,amount);ps.setString(3,receiver);ps.setString(4,"Demo transfer to "+receiver);ps.executeUpdate();
                }
                con.commit();req.setAttribute("s_acc",sender);req.setAttribute("r_acc",receiver);req.setAttribute("amt",amount);req.setAttribute("s_bal",balance.subtract(amount));
                req.getRequestDispatcher("transfersuccessful.jsp").forward(req,res);
            }catch(Exception e){con.rollback();throw e;}
        }catch(Exception e){getServletContext().log("Transfer operation failed",e);if(!res.isCommitted())res.sendError(500,"Transfer could not be processed.");}
    }
}