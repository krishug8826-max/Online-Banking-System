# NovaBank Demo ΓÇö Online Banking Simulation

A Java web application built as an educational and portfolio project. It demonstrates a typical online-banking workflow using Java Servlets, JSP, Tomcat, PostgreSQL and BCrypt password hashing.

> **Important notice:** NovaBank Demo is not a bank, payment service or financial institution. It is not affiliated with State Bank of India (SBI) or any other bank. All balances, accounts and transactions are fictional test data. Never enter real passwords, Aadhaar numbers, bank/card details, personal information or real money.

## Project highlights

- User registration and login with BCrypt password hashing.
- Demo account creation with a generated account number.
- Balance enquiry.
- Simulated credit, debit and account-to-account transfer flows.
- Transaction history.
- Demo password change.
- Admin views for account and transaction records.
- PostgreSQL persistence through JDBC.
- UTF-8 response handling and responsive HTML pages.

## Technology stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Web | Jakarta Servlets 6, JSP |
| Server | Apache Tomcat 10.1 |
| Database | PostgreSQL |
| Database access | JDBC |
| Password hashing | jBCrypt |
| Build | Maven WAR |

## Run locally

### 1. Requirements

- JDK 17
- Maven 3.9+
- Apache Tomcat 10.1
- PostgreSQL database

### 2. Create the database schema

Create a PostgreSQL database and execute:

```sql
\i database-schema-postgresql.sql
```

If your SQL editor does not support psql's `\i` command, open `database-schema-postgresql.sql`, paste its contents into the editor, and run it once.

### 3. Configure environment variables

Set these variables in your local environment or hosting provider's secret settings:

| Variable | Purpose |
|---|---|
| `DB_URL` | PostgreSQL JDBC URL, including `?sslmode=require` |
| `DB_USER` | Database username |
| `DB_PASSWORD` | Database password |
| `ADMIN_USERNAME` | Dedicated demo administrator username |
| `ADMIN_PASSWORD` | Unique demo administrator password (12+ characters) |

Use `database.env.example` as a reference only. Never commit actual credentials, passwords, tokens or production connection strings. Do not reuse personal or banking passwords.

### 4. Build the WAR

```bash
mvn clean package
```

The generated file is:

```text
target/online-banking.war
```

### 5. Deploy to Tomcat

Copy `target/online-banking.war` into Tomcat's `webapps` directory and start Tomcat. Open the deployed application at the context path assigned by Tomcat (for example, `http://localhost:8080/online-banking/`).

## Deploy on Render (Docker)

1. Push this repository to GitHub.
2. In Render, create a **New ΓåÆ Web Service** and connect the repository.
3. Select **Docker** as the runtime so Render uses the included `Dockerfile`.
4. Add the five environment variables listed above in Render's Environment settings. Keep secrets out of source control.
5. Ensure the PostgreSQL service accepts connections from the hosting service and that the database URL requires SSL.
6. Deploy and inspect the deployment logs.
7. Open the assigned HTTPS URL and verify the landing page, registration, login and demo account workflow using fictional test data only.

The application requires a reachable PostgreSQL database at runtime. A successful Docker build alone does not confirm database connectivity or working authentication.

## Demo test checklist

- [ ] Landing page and responsive layout load.
- [ ] Registration creates a demo user.
- [ ] Login accepts the correct demo credentials.
- [ ] A demo account is created and its generated account number is displayed.
- [ ] Balance enquiry shows the expected sample balance.
- [ ] Credit and debit update the simulated balance and history.
- [ ] Debit exceeding the available demo balance is rejected.
- [ ] Transfer behavior and both account balances are verified.
- [ ] Transaction history is scoped to the logged-in demo user.
- [ ] Password change works and the old password no longer authenticates.
- [ ] Logout ends the session and protected routes reject unauthenticated access.
- [ ] Admin pages reject normal-user access.

## Security and scope limitations

This repository is a learning demonstration and has **not** undergone a professional security audit, penetration test, regulatory review or production-readiness assessment. Do not use it for real banking or financial activity.

Before any real-world deployment, a qualified security review is required. In particular, review CSRF protection for all state-changing forms, secure session-cookie settings, HTTPS enforcement, rate limiting, authorization checks on every account and transaction route, transaction atomicity and concurrency, input/output encoding, database constraints, logging and monitoring, backups, privacy requirements and applicable financial regulations.

## Disclaimer

This project is an independent educational portfolio project. Product names and financial workflows are used only to describe a simulated learning application. No real bank accounts, deposits, withdrawals or transfers are provided.

## Live Demo

**Deployed application:** https://online-banking-system-86xj.onrender.com/

## Screenshots

The screenshots below document the demo's page layouts and user/admin workflow screens. They are visual evidence of the interface, not proof of a real-money transaction or a production banking environment.

### Main application and customer workflows

![NovaBank home page](docs/screenshots/01-homepage.png)

<p>
  <img src="docs/screenshots/02-login.png" alt="Login page" width="48%"/>
  <img src="docs/screenshots/03-signup.png" alt="Registration page" width="48%"/>
</p>
<p>
  <img src="docs/screenshots/05-user-index.png" alt="Customer dashboard" width="48%"/>
  <img src="docs/screenshots/06-user-chaeckbalance.png" alt="Balance enquiry" width="48%"/>
</p>
<p>
  <img src="docs/screenshots/10-user-NewAccount.png" alt="New account" width="48%"/>
  <img src="docs/screenshots/12-user-transfer.png" alt="Transfer workflow" width="48%"/>
</p>

### Transaction history and administration

<p>
  <img src="docs/screenshots/11-user-TransactionHistory.png" alt="Transaction history" width="48%"/>
  <img src="docs/screenshots/13-admin-admin.png" alt="Admin dashboard" width="48%"/>
</p>
<p>
  <img src="docs/screenshots/14-admin-AccountDetails.png" alt="Admin account details" width="48%"/>
  <img src="docs/screenshots/17-admin-admin_transation.png" alt="Admin transaction view" width="48%"/>
</p>

<details>
  <summary><b>Open the complete 24-screen screenshot gallery</b></summary>

  ![Contact page](docs/screenshots/04-contact.png)
  ![Change password](docs/screenshots/07-user-changepassword.png)
  ![Credit form](docs/screenshots/08-user-creadit.png)
  ![Debit form](docs/screenshots/09-user-debit.png)
  ![Admin credit](docs/screenshots/15-admin-admin_creadit.png)
  ![Admin debit](docs/screenshots/16-admin-admin_debit.png)
  ![Account created](docs/screenshots/18-user-account-created.png)
  ![Credit rejected](docs/screenshots/19-user-creaditrejact.png)
  ![Balance rejected](docs/screenshots/20-user-rejeactbalance.png)
  ![Debit successful](docs/screenshots/21-user-succesfuldebit.png)
  ![Balance successful](docs/screenshots/22-user-successfulbalance.png)
  ![Credit successful](docs/screenshots/23-user-successfulcreadit.png)
  ![Transfer successful](docs/screenshots/24-user-transfersuccessful.png)
</details>

## Author

**Krishna Gupta** — Java Full Stack Developer

- GitHub: https://github.com/krishug8826-max
- Portfolio: https://krishna-portfolio-ten-ecru.vercel.app/
