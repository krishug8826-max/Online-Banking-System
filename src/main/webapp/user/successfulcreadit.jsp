<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // Data fetch logic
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
    <title><%= isSuccess ? "Deposit Successful" : "Transaction Failed" %></title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/canvas-confetti@1.5.1/dist/confetti.browser.min.js"></script>
    <style>
        :root {
            --primary-color: <%= isSuccess ? "#00b894" : "#ff7675" %>;
            --secondary-color: <%= isSuccess ? "#00cec9" : "#d63031" %>;
            --bg-color: #f0f3f7;
        }

        * { box-sizing: border-box; }

        body {
            font-family: 'Poppins', sans-serif; 
            background-color: var(--bg-color);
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
            max-width: 420px; 
            padding: 30px; 
            border-radius: 30px;
            box-shadow: 0 20px 50px rgba(0,0,0,0.1); 
            text-align: center;
            animation: <%= isSuccess ? "popIn 0.6s ease" : "shake 0.5s ease" %>;
        }

        @keyframes popIn { 0% { transform: scale(0.5); opacity: 0; } 100% { transform: scale(1); opacity: 1; } }
        @keyframes shake { 0%, 100% { transform: translateX(0); } 25% { transform: translateX(-10px); } 75% { transform: translateX(10px); } }

        .icon-wrapper {
            width: 80px; 
            height: 80px; 
            margin: 0 auto 20px; 
            border-radius: 50%;
            background: linear-gradient(135deg, var(--primary-color), var(--secondary-color));
            display: flex; 
            align-items: center; 
            justify-content: center; 
            color: white; 
            font-size: 40px;
        }

        h2 { color: #2d3436; margin: 10px 0; font-size: 1.4rem; }
        
        /* Amount highlight responsive font */
        .amount-highlight { 
            font-size: clamp(30px, 10vw, 42px); 
            color: var(--primary-color); 
            font-weight: 700; 
            margin: 10px 0; 
        }

        .details-box {
            background: #f8f9fa; 
            border-radius: 15px; 
            padding: 15px; 
            margin: 20px 0;
            border: 1px dashed #d1d8e0; 
            text-align: left;
        }

        .row { 
            display: flex; 
            justify-content: space-between; 
            margin: 10px 0; 
            font-size: 13px; 
            color: #636e72; 
        }

        .row b { color: #2d3436; text-align: right; margin-left: 10px; }

        .btn-home {
            background: #2d3436; 
            color: white !important; 
            padding: 14px 30px; 
            border-radius: 50px;
            text-decoration: none; 
            display: block; 
            font-weight: 600;
            transition: 0.3s;
            margin-top: 10px;
        }

        .btn-home:hover {
            background: #000;
            transform: translateY(-2px);
        }

        @media (max-width: 480px) {
            .card { padding: 25px 20px; }
            h2 { font-size: 1.2rem; }
            .row { font-size: 12px; }
        }
    </style>
</head>
<body>

<div class="card">
    <div class="icon-wrapper">
        <i class="fas <%= isSuccess ? "fa-hand-holding-usd" : "fa-circle-xmark" %>"></i>
    </div>

    <h2><%= isSuccess ? "Money Credited!" : "Transaction Failed" %></h2>
    <div class="amount-highlight">₹ <%= amount %></div>
    
    <div class="details-box">
        <div class="row"><span>Account Number</span><b><%= (accNo != null) ? accNo : "N/A" %></b></div>
        <% if(isSuccess) { %>
            <div class="row"><span>New Balance</span><b>₹ <%= newBalance %></b></div>
        <% } else { %>
            <div class="row"><span>Reason</span><b style="color:#d63031"><%= (reason != null) ? reason : "Error" %></b></div>
        <% } %>
    </div>

    <a href="NewAccount.html" class="btn-home">Back to Dashboard</a>
</div>

<% if(isSuccess) { %>
<script>
    // Celebration effect for success
    confetti({ 
        particleCount: 150, 
        spread: 70, 
        origin: { y: 0.6 },
        colors: ['#00b894', '#00cec9', '#ffffff']
    });
</script>
<% } %>

</body>
</html>