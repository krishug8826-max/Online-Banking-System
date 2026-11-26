# Online Banking Demo — PostgreSQL setup

## Stack
- Java 17, Jakarta Servlet 6, Tomcat 10.1
- PostgreSQL (Aiven-compatible)
- Maven WAR package
- BCrypt password hashing

## Database
Create a PostgreSQL service and execute `database-schema-postgresql.sql` once.
Configure these environment variables on the host (never commit credentials):

- `DB_URL`: JDBC URL including `?sslmode=require`
- `DB_USER`: database username
- `DB_PASSWORD`: database password
- `ADMIN_USERNAME`: dedicated demo admin username
- `ADMIN_PASSWORD`: strong, unique demo admin password (at least 12 characters)

Do not reuse personal, banking, or email passwords. Keep admin credentials only in hosting secrets.

## Build
Run `mvn clean package`. WAR output: `target/online-banking.war`.

## Render
Create a Docker Web Service using this repository's Dockerfile. Configure all five environment variables above. Do not add secrets to source files or GitHub. Use a persistent/managed PostgreSQL database and verify its network allowlist permits the hosting service.

## Important safety notice
This is a learning/portfolio banking simulation only. It is not affiliated with State Bank of India and must not be used for real money, real customer data, Aadhaar numbers, bank credentials, or actual banking. The credit/debit/transfer flows are simulated. A public deployment is for demonstration only; it has not undergone a professional security audit or regulatory review.

Before any broader public use, add CSRF tokens to every state-changing form, enforce HTTPS and secure cookie settings at the host, add rate limiting and abuse monitoring, audit all admin/account routes and transaction semantics, and perform security testing. Never represent this project as a real bank service.
