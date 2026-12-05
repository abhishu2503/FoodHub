# FoodHub — Food Ordering & Management Platform

A minimalist Java 21 + Spring Boot 3 application with a Thymeleaf UI, MySQL persistence, Spring Security, simulated checkout and a Spring AI-powered food assistant.

## Features
- Customer registration and sign-in (BCrypt password hashing)
- Food menu, search, session cart and quantity updates
- Checkout with delivery address and clearly labelled simulated payment (no card details or real money)
- Customer order history and order status
- Admin dashboard, menu item creation/deletion, order status management and revenue total
- Spring AI + OpenAI chat assistant (`gpt-4o-mini` by default)
- Health endpoint at `/actuator/health`
- Dockerfile and Render Blueprint

## Requirements
- Java 21 (or Docker)
- Maven 3.9+
- An OpenAI API key to use the AI assistant
- MySQL 8+ for persistent production deployment (local default is in-memory H2)

## Run locally
```bash
export OPENAI_API_KEY="your-openai-api-key"
mvn spring-boot:run
```
Open http://localhost:8080.

Local demo accounts (change these before any public deployment):
- Admin: `admin@foodhub.demo` / `Admin@123`
- Customer: `customer@foodhub.demo` / `Customer@123`

The demo accounts are seeded only when the database is empty. The admin account is intentionally convenient for local evaluation; do not expose these credentials on a public deployment. Create a new admin password and remove/replace demo seeding before production use.

## Database configuration
By default, the app uses an in-memory H2 database. To use MySQL, set:
```bash
export JDBC_DATABASE_URL='jdbc:mysql://HOST:3306/foodhub?useSSL=true&allowPublicKeyRetrieval=true&serverTimezone=UTC'
export DB_USERNAME='your-db-user'
export DB_PASSWORD='your-db-password'
export DB_DRIVER='com.mysql.cj.jdbc.Driver'
```
The database schema is created/updated by Hibernate (`ddl-auto=update`). For a serious production deployment, add Flyway migrations and use a managed MySQL service with backups.

## Deploy on Render
1. Push this repository to GitHub.
2. Provision a MySQL database reachable from the Render web service (Render's native managed database offering is PostgreSQL; use a MySQL-compatible managed provider if retaining this MySQL configuration).
3. Create a **Web Service** from the repository and select Docker, or use the included `render.yaml` Blueprint.
4. Set `JDBC_DATABASE_URL`, `DB_USERNAME`, `DB_PASSWORD`, and `OPENAI_API_KEY` in the service environment. `JDBC_DATABASE_URL` must be a JDBC URL, not a browser URL.
5. Deploy. Render routes traffic to the port supplied in `PORT`; Spring Boot reads it.
6. Verify `/actuator/health` returns `{"status":"UP"}`.

If your selected managed database provides PostgreSQL rather than MySQL, either choose a MySQL-compatible external provider or adapt the JDBC driver/dependency and SQL dialect to PostgreSQL before deployment. Do not paste credentials into source control.

## Important production hardening
This is a deployable portfolio/demo baseline, not a payment or enterprise production system. Before public use: replace demo credentials/seeding, require a strong admin provisioning process, add CSRF-aware API handling/rate limits for AI, add order ownership checks for any future order-detail routes, add inventory reservation and transactional stock updates, add image upload/storage, use Flyway, and configure secure cookies/HTTPS. Payment is simulated by design and does not process real payments.
