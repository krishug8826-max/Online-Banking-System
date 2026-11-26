<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Success - Account Balance</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
    
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Poppins', sans-serif;
        }

        body {
            /* Naya Advanced Gradient Background */
            background: radial-gradient(circle at 50% 50%, #1e3c72 0%, #2a5298 50%, #000428 100%);
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            overflow: hidden;
            position: relative;
        }

        /* Background par halki animation ke liye circles */
        body::before, body::after {
            content: '';
            position: absolute;
            width: 400px;
            height: 400px;
            border-radius: 50%;
            background: rgba(255, 255, 255, 0.05);
            z-index: 0;
        }
        body::before { top: -100px; left: -100px; }
        body::after { bottom: -100px; right: -100px; }

        .card {
            background: rgba(255, 255, 255, 0.95);
            backdrop-filter: blur(10px); /* Glassmorphism effect */
            padding: 40px;
            border-radius: 25px;
            box-shadow: 0 20px 50px rgba(0,0,0,0.5);
            width: 100%;
            max-width: 420px;
            text-align: center;
            position: relative;
            z-index: 1;
            border: 1px solid rgba(255, 255, 255, 0.2);
        }

        .success-checkmark {
            width: 70px;
            height: 70px;
            background: #2ecc71;
            color: white;
            border-radius: 50%;
            display: flex;
            justify-content: center;
            align-items: center;
            font-size: 35px;
            margin: 0 auto 20px;
            box-shadow: 0 10px 20px rgba(46, 204, 113, 0.3);
        }

        h2 { color: #1e3c72; margin-bottom: 5px; }
        p { color: #666; font-size: 14px; margin-bottom: 25px; }

        .balance-container {
            background: #f0f4f8;
            padding: 25px;
            border-radius: 20px;
            margin-bottom: 25px;
            border: 1px solid #d1d9e6;
        }

        .label {
            font-size: 12px;
            color: #888;
            text-transform: uppercase;
            letter-spacing: 1.5px;
            display: block;
        }

        .amount {
            font-size: 36px;
            font-weight: 700;
            color: #2c3e50;
            margin-top: 5px;
        }

        .info-row {
            display: flex;
            justify-content: space-between;
            padding: 12px 0;
            border-bottom: 1px solid #eee;
            font-size: 14px;
        }

        .info-row span:first-child { color: #888; }
        .info-row span:last-child { font-weight: 600; color: #333; }

        .btn-back {
            display: block;
            margin-top: 30px;
            background: linear-gradient(to right, #1e3c72, #2a5298);
            color: white;
            padding: 15px;
            border-radius: 12px;
            text-decoration: none;
            font-weight: 600;
            transition: 0.4s;
            box-shadow: 0 8px 15px rgba(30, 60, 114, 0.3);
        }

        .btn-back:hover {
            transform: translateY(-3px);
            box-shadow: 0 12px 20px rgba(30, 60, 114, 0.4);
        }
    </style>
</head>
<body>

    <div class="card">
        <div class="success-checkmark">✓</div>
        <h2>Transaction Success</h2>
        <p>Balance fetched successfully</p>

        <div class="balance-container">
            <span class="label">Available Balance</span>
            <div class="amount">
                ₹ <%= (request.getAttribute("balance") != null) ? request.getAttribute("balance") : "0.00" %>
            </div>
        </div>

        <div class="info-row">
            <span>Account Number</span>
            <span><%= request.getParameter("acc_no") %></span>
        </div>
        <div class="info-row">
            <span>Branch</span>
            <span>Main Branch (Mumbai)</span>
        </div>
        <div class="info-row">
            <span>Reference ID</span>
            <span>TRX<%= System.currentTimeMillis() / 10000 %></span>
        </div>

        <a href="NewAccount.html" class="btn-back">Go to Dashboard</a>
    </div>

</body>
</html>