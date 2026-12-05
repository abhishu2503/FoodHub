# FoodHub — Food Ordering & Management Platform

A minimalist Java 21 + Spring Boot 3 application with a Thymeleaf UI, PostgreSQL persistence, Spring Security, simulated checkout and a Spring AI-powered food assistant.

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
- PostgreSQL for persistent deployment (local default is in-memory H2; MySQL is also supported)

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
By default, the app uses an in-memory H2 database. To use MySQL locally or with an external provider, set:
```bash
export JDBC_DATABASE_URL='jdbc:mysql://HOST:3306/foodhub?useSSL=true&allowPublicKeyRetrieval=true&serverTimezone=UTC'
export DB_USERNAME='your-db-user'
export DB_PASSWORD='your-db-password'
export DB_DRIVER='com.mysql.cj.jdbc.Driver'
```
The database schema is created/updated by Hibernate (`ddl-auto=update`). For production, use a managed database with backups and consider adding Flyway migrations.

## Deploy on Render
1. Push this repository to GitHub.
2. In Render, create a **Blueprint** from the repository. The included `render.yaml` provisions a web service and PostgreSQL database and connects them automatically.
3. Optionally set `OPENAI_API_KEY` in the web service environment to enable the food assistant; the rest of the app does not require it.
4. Deploy. The app reads Render's PostgreSQL connection string, and Spring Boot listens on Render's `PORT`.
5. Verify `/actuator/health` returns `{"status":"UP"}`.

The PostgreSQL connection string is converted to JDBC configuration at startup. Do not paste database credentials into source control. The demo accounts documented above are intended for local evaluation only; replace demo credentials and seeding before exposing a deployment publicly.

## Important production hardening
This is a deployable portfolio/demo baseline, not a payment or enterprise production system. Before public use: replace demo credentials/seeding, require a strong admin provisioning process, add CSRF-aware API handling/rate limits for AI, add order ownership checks for any future order-detail routes, add inventory reservation and transactional stock updates, add image upload/storage, use Flyway, and configure secure cookies/HTTPS. Payment is simulated by design and does not process real payments.
