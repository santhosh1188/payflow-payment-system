# PayFlow 💳

> A secure Payment Transaction Management System built with Java, Spring Boot, Spring Security, JWT, and PostgreSQL — simulating a real-world payment gateway backend.

---

## Features

### 🔐 Authentication & Security
- User Registration & Login APIs
- JWT Token-based Authentication
- Spring Security Integration
- BCrypt Password Encryption

### 💳 Payment Management
- Create Payment Transaction
- Authorize Payment
- Capture Payment
- Reverse Payment

### 🛡️ Reliability
- Idempotency Key support to prevent duplicate transactions
- Global Exception Handling
- Request Validation
- Structured API Responses

### 🗄️ Database
- PostgreSQL Database
- JPA / Hibernate ORM
- Schema file included (`schema.sql`)

---

## Transaction Lifecycle

```
CREATED → AUTHORIZED → CAPTURED → REVERSED
```

---

## Tech Stack

| Category   | Technology                    |
|------------|-------------------------------|
| Language   | Java 17 / 21                  |
| Framework  | Spring Boot 3.x               |
| Security   | Spring Security, JWT          |
| Database   | PostgreSQL                    |
| ORM        | Hibernate / Spring Data JPA   |
| Build Tool | Maven                         |
| Testing    | Postman                       |

---

## Project Structure

```
src/main/java/com/payflow
├── controller
├── dto
├── entity
├── exception
├── repository
├── security
├── service
└── PayflowApplication.java
```

---

## Setup Instructions

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/payflow.git
cd payflow
```

### 2. Create PostgreSQL Database

```sql
CREATE DATABASE payflow_db;
```

### 3. Configure `application.yml`

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/payflow_db
    username: postgres
    password: yourpassword
  jpa:
    hibernate:
      ddl-auto: update
```

### 4. Run the Project

```bash
mvn spring-boot:run
```

Application starts at: `http://localhost:8080`

---

## API Endpoints

### Auth

| Method | Endpoint              |
|--------|-----------------------|
| POST   | `/api/auth/register`  |
| POST   | `/api/auth/login`     |

### Payments

| Method | Endpoint                                  |
|--------|-------------------------------------------|
| POST   | `/api/payments`                           |
| POST   | `/api/payments/authorize/{transactionId}` |
| POST   | `/api/payments/capture/{transactionId}`   |
| POST   | `/api/payments/reverse/{transactionId}`   |

---

## Sample Payment Request

**Headers**

```
Authorization: Bearer <jwt_token>
Idempotency-Key: abc123
Content-Type: application/json
```

**Request Body**

```json
{
  "merchantId": 1,
  "amount": 500,
  "currency": "INR",
  "cardNumber": "4111111111111111"
}
```

---

## Roadmap

- [ ] Swagger / OpenAPI Documentation
- [ ] Flyway Database Migration
- [ ] Docker Deployment
- [ ] Unit & Integration Testing
- [ ] Refund Module
- [ ] Pagination & Filtering
- [ ] Audit Logs
- [ ] Microservices Architecture

---

## Author

**Penupotula Santhosh Kumar**