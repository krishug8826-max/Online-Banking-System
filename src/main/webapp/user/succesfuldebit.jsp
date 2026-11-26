<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String status = (String) request.getAttribute("status");
    Object amt = request.getAttribute("amount");
    String amount = (amt != null) ? amt.toString() : "0.00";
    String accNo = (String) request.getAttribute("acc_no");
    String reason = (String) request.getAttribute("reason");
    Object nBal = request.getAttribute("newbalance");
    String newBalance = (nBal != null) ? nBal.toString() : "0.00";

    if (status == null) status = "success";
    boolean isSuccess = status.equalsIgnoreCase("success");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= isSuccess ? "Debit Successful" : "Debit Failed" %></title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;800&display=swap" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/canvas-confetti@1.5.1/dist/confetti.browser.min.js"></script>
    <style>
        :root {
            --primary: <%= isSuccess ? "#0984e3" : "#d63031" %>;
            --bg: #f4f7f6;
        }

        * { box-sizing: border-box; }

        body {
            font-family: 'Poppins', sans-serif; 
            background: var(--bg);
            margin: 0; 
            display: flex; 
            justify-content: center; 
            align-items: center; 
            min-height: 100vh;
            padding: 20px;
        }

        .card {
            background: white; 
            width: 100%;
            max-width: 400px; 
            padding: 30px; 
            border-radius: 25px;
            box-shadow: 0 15px 35px rgba(0,0,0,0.1); 
            text-align: center;
            border-top: 8px solid var(--primary);
            animation: <%= isSuccess ? "pop 0.5s ease" : "shake 0.4s ease" %>;
        }

        @keyframes pop { 0% { transform: scale(0.8); opacity: 0; } 100% { transform: scale(1); opacity: 1; } }
        @keyframes shake { 0%, 100% { transform: translateX(0); } 25% { transform: translateX(-8px); } 75% { transform: translateX(8px); } }

        .icon-box {
            width: 70px; 
            height: 70px; 
            background: var(--primary);
            color: white; 
            border-radius: 50%; 
            display: flex;
            align-items: center; 
            justify-content: center; 
            margin: 0 auto 20px; 
            font-size: 32px;
        }

        h2 { color: #2d3436; margin: 10px 0; font-size: 1.3rem; }

        .amount { 
            font-size: clamp(30px, 8vw, 40px); 
            font-weight: 800; 
            color: #2d3436; 
            margin: 10px 0; 
        }

        .details { 
            background: #f9f9f9; 
            padding: 15px; 
            border-radius: 15px; 
            margin: 20px 0; 
            text-align: left; 
            border: 1px solid #eee;
        }

        .row { 
            display: flex; 
            justify-content: space-between; 
            margin-bottom: 12px; 
            font-size: 13px; 
            color: #636e72;
        }
        
        .row:last-child { margin-bottom: 0; }

        .row b { color: #2d3436; word-break: break-all; margin-left: 10px; text-align: right; }

        .btn {
            background: #2d3436; 
            color: white !important; 
            padding: 14px 25px;
            text-decoration: none; 
            border-radius: 50px; 
            display: block; 
            font-weight: 600;
            transition: 0.3s;
            margin-top: 10px;
        }

        .btn:hover {
            background: var(--primary);
            transform: translateY(-2px);
        }

        @media (max-width: 400px) {
            .card { padding: 25px 15px; }
            h2 { font-size: 1.1rem; }
        }
    </style>
</head>
<body>

<div class="card">
    <div class="icon-box">
        <i class="fas <%= isSuccess ? "fa-money-bill-transfer" : "fa-triangle-exclamation" %>"></i>
    </div>

    <h2><%= isSuccess ? "Money Debited!" : "Debit Failed" %></h2>
    <div class="amount">₹ <%= amount %></div>

    <div class="details">
        <div class="row"><span>Acc No:</span> <b><%= (accNo != null) ? accNo : "N/A" %></b></div>
        <div class="row"><span>Transaction:</span> <b style="color:var(--primary)">DEBIT</b></div>
        <% if(isSuccess) { %>
            <div class="row"><span>Remaining Balance:</span> <b>₹ <%= newBalance %></b></div>
        <% } else { %>
            <div class="row"><span>Reason:</span> <b style="color:#d63031"><%= (reason != null) ? reason : "Unknown Error" %></b></div>
        <% } %>
    </div>

    <a href="NewAccount.html" class="btn">Back to Home</a>
</div>

<% if(isSuccess) { %>
<script>
    confetti({ 
        particleCount: 120, 
        spread: 60, 
        origin: { y: 0.7 }, 
        colors: ['<%= isSuccess ? "#0984e3" : "#d63031" %>', '#74b9ff', '#ffffff'] 
    });
</script>
<% } %>

</body>
</html>