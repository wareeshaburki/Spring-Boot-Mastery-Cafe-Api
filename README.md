# ☕ Campus Cafe Management API 

### 🏆 The Day 8 Mastery Challenge
This project was built from scratch in a single session as part of my **"7-Day Mastery Speed-Run."** After 7 days of learning Spring Boot, I challenged myself to rebuild a complete, secure, and documented system without following a tutorial to prove my grasp of backend architecture.

---

## 🏗️ Architecture & Patterns
This API follows the **N-Tier Architecture** to ensure separation of concerns and scalability:

- **Controller Layer:** Handles HTTP requests and performs input validation.
- **Service Layer:** Contains business logic and handles Data Mapping.
- **Repository Layer:** Communicates with MySQL using Spring Data JPA.
- **DTO Pattern:** Utilizes Data Transfer Objects to decouple the database schema from the API response.
- **Security Layer:** Implements Spring Security to protect administrative actions.

---

## 🛠️ Tech Stack & Libraries
- **Java 17 / Spring Boot 3.5**
- **Spring Data JPA:** For ORM and Database management.
- **Spring Security:** Implemented Basic Auth and URL-based authorization.
- **MySQL:** Relational database storage.
- **ModelMapper:** For automated Entity-to-DTO conversion.
- **Hibernate Validator:** For `@Valid` bean validation.
- **OpenAPI / Swagger UI:** For interactive API documentation and testing.

---

## 🚀 Features Implemented
- [x] **Secure Endpoints:** GET requests are public, while POST/DELETE require Admin credentials.
- [x] **Global Exception Handling:** Custom `@RestControllerAdvice` to transform validation errors into clean JSON responses.
- [x] **Database Synchronization:** Automatic schema generation in MySQL.
- [x] **Validation Logic:** Ensuring data integrity (e.g., positive prices, non-blank names).
- [x] **Swagger Integration:** Full documentation with an "Authorize" interface for testing secured routes.

---

## 📈 Key Learnings from the Speed-Run
1. **Infrastructure Setup:** Configured MySQL Dialects and JDBC metadata connections from scratch.
2. **Functional Programming:** Used Java Streams and Lambdas for efficient data mapping.
3. **Security Configuration:** Managed the `SecurityFilterChain` to allow public documentation access while locking sensitive routes.

---

## 🖥️ API Documentation
Once the app is running, you can explore and test the endpoints here:
`http://localhost:8080/swagger-ui/index.html`

**Credentials for Testing:**
- **Username:** `admin`
- **Password:** `cafe123`