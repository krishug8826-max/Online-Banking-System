<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Account Not Found - NovaBank Demo</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Poppins', sans-serif;
        }

        body {
            /* Wahi consistent dark blue/black gradient */
            background: radial-gradient(circle at 50% 50%, #1e3c72 0%, #2a5298 50%, #000428 100%);
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }

        .error-card {
            background: rgba(255, 255, 255, 0.95);
            backdrop-filter: blur(10px);
            padding: 40px;
            border-radius: 25px;
            box-shadow: 0 20px 50px rgba(0,0,0,0.5);
            text-align: center;
            max-width: 400px;
            width: 100%;
            border-top: 8px solid #ff4757; /* Red accent for error */
            animation: shake 0.5s ease-in-out;
        }

        @keyframes shake {
            0%, 100% { transform: translateX(0); }
            20%, 60% { transform: translateX(-10px); }
            40%, 80% { transform: translateX(10px); }
        }

        .icon-box {
            font-size: 60px;
            color: #ff4757;
            margin-bottom: 20px;
        }

        h2 {
            color: #2f3542;
            margin-bottom: 10px;
            font-weight: 600;
        }

        p {
            color: #747d8c;
            font-size: 14px;
            line-height: 1.6;
            margin-bottom: 25px;
        }

        .btn-retry {
            display: block;
            background: linear-gradient(to right, #ff4757, #ff6b81);
            color: white !important;
            padding: 14px;
            border-radius: 12px;
            text-decoration: none;
            font-weight: 600;
            transition: 0.3s ease;
            box-shadow: 0 8px 15px rgba(255, 71, 87, 0.3);
        }

        .btn-retry:hover {
            transform: translateY(-3px);
            box-shadow: 0 12px 20px rgba(255, 71, 87, 0.4);
        }

        .support-link {
            display: block;
            margin-top: 20px;
            color: #1e3c72;
            font-size: 12px;
            text-decoration: none;
            font-weight: 500;
        }

        .support-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

    <div class="error-card">
        <div class="icon-box">⚠️</div>
        <h2>Account Not Found</h2>
        <p>The account number you entered is not registered in our database. Please double-check the digits and try again.</p>

        <a class="btn-retry" href="chaeckbalance.html">Try Again</a>
        <a href="NewAccount.html" class="support-link">Back to Dashboard</a>
    </div>

</body>
</html>