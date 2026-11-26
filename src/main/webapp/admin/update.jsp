<%@ page import="java.sql.*" %>
<%
    jakarta.servlet.http.HttpSession authSession = request.getSession(false);
    if (authSession == null || !"admin".equals(authSession.getAttribute("role"))) {
        response.sendError(403, "Administrator access required.");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Update/Delete Account</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        
        body { 
            font-family: 'Segoe UI', Arial, sans-serif; 
            background: #f4f7f6; 
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            padding: 20px;
        }

        .card { 
            background: white; 
            padding: 30px; 
            border-radius: 12px; 
            box-shadow: 0 4px 20px rgba(0,0,0,0.1); 
            width: 100%;
            max-width: 450px; /* Laptop par isse bada nahi hoga */
            text-align: center;
        }

        h2 { color: #2c3e50; margin-bottom: 25px; font-size: 22px; }

        .form-group { text-align: left; margin-bottom: 15px; }

        label { 
            display: block; 
            font-weight: 600; 
            font-size: 13px; 
            color: #555; 
            margin-bottom: 5px;
            margin-left: 5px;
        }

        input { 
            width: 100%; 
            padding: 12px; 
            border: 1px solid #ddd; 
            border-radius: 8px; 
            font-size: 15px;
            outline: none;
            transition: 0.3s;
        }

        input:focus { border-color: #3498db; box-shadow: 0 0 5px rgba(52, 152, 219, 0.3); }

        .btn-container { 
            display: flex; 
            gap: 10px; 
            margin-top: 25px; 
        }

        .btn-update, .btn-delete { 
            flex: 1; /* Dono buttons barabar jagah lenge */
            color: white; 
            border: none; 
            padding: 14px; 
            cursor: pointer; 
            border-radius: 8px; 
            font-weight: bold; 
            font-size: 14px;
            transition: 0.3s;
        }

        .btn-update { background: #27ae60; }
        .btn-delete { background: #e74c3c; }

        .btn-update:hover { background: #219150; transform: translateY(-2px); }
        .btn-delete:hover { background: #c0392b; transform: translateY(-2px); }

        /* --- Mobile Responsiveness --- */
        @media (max-width: 480px) {
            .card { padding: 20px; }
            .btn-container { flex-direction: column; } /* Mobile par buttons ek ke niche ek */
            .btn-update, .btn-delete { width: 100%; }
            h2 { font-size: 18px; }
        }
    </style>
</head>
<body>
    <div class="card">
        <h2>Customer Management</h2>
        <%
            String accno = request.getParameter("accno");
            if(accno == null || accno.isEmpty()) {
                out.println("<p style='color:red; font-weight:bold;'>Account number missing!</p>");
                out.println("<br><a href='AccountDetails.html' style='color:#3498db;'>Go Back</a>");
            } else {
                Connection con = null;
                try {
                    Class.forName("org.postgresql.Driver"); 
                    String url = System.getenv("DB_URL");
                    String user = System.getenv("DB_USER");
                    String password = System.getenv("DB_PASSWORD");
                    
                    con = DriverManager.getConnection(url, user, password);
                    PreparedStatement ps = con.prepareStatement("SELECT * FROM accountdata WHERE acc_no=?"); 
                    ps.setString(1, accno);
                    ResultSet rs = ps.executeQuery();
                    
                    if(rs.next()) {
        %>
        <form action="../UpdateServlet" method="POST">
            <input type="hidden" name="accno" value="<%= accno %>">
            
            <div class="form-group">
                <label>Full Name:</label>
                <input type="text" name="name" value="<%= rs.getString("username") %>" required>
            </div>
            
            <div class="form-group">
                <label>Mobile Number:</label>
                <input type="tel" name="mobile" value="<%= rs.getString("mobile") %>" required>
            </div>
            
            <div class="form-group">
                <label>Email ID:</label>
                <input type="email" name="email" value="<%= rs.getString("email") %>" required>
            </div>
            
            <div class="form-group">
                <label>Current Balance :</label>
                <input type="number" step="0.01" name="balance" value="<%= rs.getDouble("balance") %>" required>
            </div>
            
            <div class="btn-container">
                <button type="submit" name="action" value="update" class="btn-update">Update Now</button>
                <button type="submit" name="action" value="delete" class="btn-delete" 
                        onclick="return confirm('WARNING: Are you sure you want to delete this account?')">
                    Delete
                </button>
            </div>
        </form>
        <% 
                    } else {
                        out.println("<p style='color:red;'>Record not found for: <b>" + accno + "</b></p>");
                        out.println("<br><a href='AccountDetails.html' style='color:#3498db;'>Go Back</a>");
                    }
                } catch(Exception e) { 
                    out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>"); 
                } finally {
                    if(con != null) con.close();
                }
            }
        %>
    </div>
</body>
</html>