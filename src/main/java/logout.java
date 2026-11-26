import java.io.IOException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/user/logout")
public class logout extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession session=req.getSession(false);
        if(session!=null) session.invalidate();
        res.sendRedirect("../index.html");
    }
    @Override
    protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException { doGet(req,res); }
}