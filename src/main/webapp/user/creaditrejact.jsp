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

    if (status == null) status = "failed";
    boolean isSuccess = status.equalsIgnoreCase("success");
%>
<!DOCTYPE html>
<html>
<head>
    <title><%= isSuccess ? "Deposit Successful" : "Transaction Failed" %></title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/canvas-confetti@1.5.1/dist/confetti.browser.min.js"></script>
    <style>
        :root {
            --primary-color: <%= isSuccess ? "#00b894" : "#ff7675" %>;
            --secondary-color: <%= isSuccess ? "#00cec9" : "#d63031" %>;
            --bg-color: #f0f3f7;
        }

        body {
            font-family: 'Poppins', sans-serif;
            background-color: var(--bg-color);
            margin: 0; display: flex; justify-content: center; align-items: center; height: 100vh;
        }

        .card {
            background: white; width: 420px; padding: 40px; border-radius: 30px;
            box-shadow: 0 20px 50px rgba(0,0,0,0.1); text-align: center;
            animation: <%= isSuccess ? "popIn 0.6s cubic-bezier(0.175, 0.885, 0.32, 1.275)" : "shake 0.5s ease" %>;
        }

        @keyframes popIn {
            0% { transform: scale(0.5); opacity: 0; }
            100% { transform: scale(1); opacity: 1; }
        }

        @keyframes shake {
            0%, 100% { transform: translateX(0); }
            25% { transform: translateX(-10px); }
            75% { transform: translateX(10px); }
        }

        .icon-wrapper {
            width: 100px; height: 100px;
            background: linear-gradient(135deg, var(--primary-color), var(--secondary-color));
            border-radius: 50%; display: flex; align-items: center; justify-content: center;
            margin: 0 auto 20px; color: white; font-size: 50px;
            box-shadow: 0 10px 20px rgba(0,0,0,0.1);
        }

        h2 { color: #2d3436; margin: 10px 0; font-weight: 600; }
        .amount-highlight { font-size: 42px; color: var(--primary-color); font-weight: 700; margin: 15px 0; }

        .details-box {
            background: #f8f9fa; border-radius: 15px; padding: 20px;
            margin: 20px 0; border: 1px dashed #d1d8e0;
        }

        .row { display: flex; justify-content: space-between; margin: 8px 0; font-size: 14px; color: #636e72; }
        .row b { color: #2d3436; }

        .btn-home {
            background: #2d3436; color: white; padding: 15px 35px;
            border-radius: 50px; text-decoration: none; display: inline-block;
            font-weight: 600; transition: 0.3s; margin-top: 10px;
        }

        .btn-home:hover { background: #000; transform: translateY(-3px); }
    </style>
</head>
<body>

<div class="card">
    <div class="icon-wrapper">
        <i class="fas <%= isSuccess ? "fa-hand-holding-usd" : "fa-circle-xmark" %>"></i>
    </div>

    <h2><%= isSuccess ? "Money Credited!" : "Transaction Failed" %></h2>
    <div class="amount-highlight">₹ <%= amount %></div>
    
    <p style="color: #a4b0be;"><%= isSuccess ? "Transaction processed successfully" : "Something went wrong with your request" %></p>

    <div class="details-box">
        <div class="row">
            <span>Account Number</span>
            <b><%= (accNo != null) ? accNo : "N/A" %></b>
        </div>
        <div class="row">
            <span>Transaction Type</span>
            <b style="color: var(--primary-color)">CREDIT</b>
        </div>
        <% if(isSuccess) { %>
        <div class="row">
            <span>Current Balance</span>
            <b>₹ <%= newBalance %></b>
        </div>
        <% } else { %>
        <div class="row">
            <span>Reason</span>
            <b style="color: #d63031;"><%= (reason != null) ? reason : "Insufficient Balance" %></b>
        </div>
        <% } %>
    </div>

    <a href="NewAccount.html" class="btn-home">Back to Dashboard</a>
</div>

<% if(isSuccess) { %>
<script>
    // Confetti only on success
    var count = 200;
    var defaults = { origin: { y: 0.7 } };
    function fire(particleRatio, opts) {
        confetti(Object.assign({}, defaults, opts, {
            particleCount: Math.floor(count * particleRatio)
        }));
    }
    fire(0.25, { spread: 26, startVelocity: 55 });
    fire(0.2, { spread: 60 });
    fire(0.35, { spread: 100, decay: 0.91, scalar: 0.8 });
</script>
<% } %>

</body>
</html>