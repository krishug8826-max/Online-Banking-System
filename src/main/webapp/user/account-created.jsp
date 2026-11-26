<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.math.BigDecimal" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Account Created Successfully</title>
<style>
*{box-sizing:border-box}
body{margin:0;min-height:100vh;display:grid;place-items:center;padding:24px;font-family:Segoe UI,Arial,sans-serif;background:linear-gradient(135deg,#101b45,#28328c 55%,#087f8c);color:#172554}
.card{width:min(100%,520px);background:#fff;border-radius:24px;padding:38px;box-shadow:0 24px 70px #0005;text-align:center}
.badge{width:72px;height:72px;margin:0 auto 18px;border-radius:50%;display:grid;place-items:center;background:#e8f8ef;color:#16834a;font-size:38px;font-weight:700}
h1{margin:0 0 10px;font-size:27px;color:#173477}
p{color:#64748b;line-height:1.6}
.account{margin:26px 0;padding:20px;border:1px solid #dbeafe;border-radius:16px;background:#f8fbff}
.label{font-size:12px;font-weight:700;letter-spacing:1.2px;color:#64748b;text-transform:uppercase}
.number{margin-top:9px;font-size:clamp(23px,6vw,32px);font-weight:800;letter-spacing:2px;color:#172554;overflow-wrap:anywhere}
.balance{font-size:22px;font-weight:700;color:#16834a;margin-top:8px}
.note{font-size:13px;background:#fff7ed;color:#9a3412;padding:12px;border-radius:10px}
.actions{display:flex;gap:12px;flex-wrap:wrap;margin-top:24px}
a{flex:1;min-width:150px;text-decoration:none;padding:14px 18px;border-radius:10px;font-weight:700}
.primary{background:#28328c;color:white}.secondary{background:#eef2ff;color:#28328c}
</style>
</head>
<body>
<main class="card">
<div class="badge">&#10003;</div>
<h1>Account Created Successfully!</h1>
<p>Your demo banking account has been created and linked to your login.</p>
<section class="account">
<div class="label">Your Account Number</div>
<div class="number"><%= request.getAttribute("createdAccountNo") %></div>
<div class="label" style="margin-top:18px">Opening Balance</div>
<div class="balance">&#8377; <%= request.getAttribute("createdBalance") %></div>
</section>
<div class="note">Please save your account number. You will need it for balance checks, credits, debits and transfers. This is a demo project; do not use real banking or identity details.</div>
<div class="actions">
<a class="primary" href="chaeckbalance.html">Check Balance</a>
<a class="secondary" href="NewAccount.html">Back to Home</a>
</div>
</main>
</body>
</html>