<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Transfer Successful</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        body {
            font-family: 'Segoe UI', Arial, sans-serif;
            background-color: #f4f7f6;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }
        .card {
            background: white;
            padding: 40px;
            border-radius: 20px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.1);
            text-align: center;
            width: 400px;
            animation: slideUp 0.5s ease-out;
        }
        @keyframes slideUp {
            from { transform: translateY(50px); opacity: 0; }
            to { transform: translateY(0); opacity: 1; }
        }
        .icon-circle {
            width: 80px;
            height: 80px;
            background: #2ecc71;
            color: white;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 40px;
            margin: 0 auto 20px;
            animation: scaleIn 0.5s cubic-bezier(0.175, 0.885, 0.32, 1.275);
        }
        @keyframes scaleIn {
            from { transform: scale(0); }
            to { transform: scale(1); }
        }
        h2 { color: #2c3e50; margin-bottom: 25px; }
        .details {
            text-align: left;
            background: #f9f9f9;
            padding: 20px;
            border-radius: 10px;
            margin-bottom: 25px;
        }
        .details p {
            margin: 10px 0;
            color: #555;
            border-bottom: 1px solid #eee;
            padding-bottom: 5px;
            display: flex;
            justify-content: space-between;
        }
        .details strong { color: #333; }
        .btn {
            display: inline-block;
            background: #2ecc71;
            color: white;
            padding: 12px 30px;
            text-decoration: none;
            border-radius: 25px;
            font-weight: bold;
            transition: 0.3s;
        }
        .btn:hover { background: #27ae60; transform: translateY(-2px); }
    </style>
</head>
<body>

    <div class="card">
        <div class="icon-circle">
            <i class="fas fa-check"></i>
        </div>
        <h2>Transfer Successful!</h2>
        
        <div class="details">
            <p><strong>Sender A/C:</strong> <span><%= request.getAttribute("s_acc") %></span></p>
            <p><strong>Receiver A/C:</strong> <span><%= request.getAttribute("r_acc") %></span></p>
            <p><strong>Amount:</strong> <span style="color: #27ae60; font-weight: bold;">₹<%= request.getAttribute("amt") %></span></p>
            <p><strong>New Balance:</strong> <span>₹<%= request.getAttribute("s_bal") %></span></p>
        </div>

        <a href="NewAccount.html" class="btn">Make Another Transfer</a>
    </div>

    <script>
        // Chhota sa JS confetti effect ya alert dalna chahen toh:
        console.log("Transaction Completed Successfully");
    </script>
</body>
</html>