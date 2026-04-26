# Spring Boot Security — JWT Authentication & Authorization

A production-ready REST API built with Spring Boot, featuring JWT-based authentication, role-based access control, and JPA persistence.

---

## Tech Stack

| Technology | Version |
|---|---|
| Java | 17 |
| Spring Boot | 3.x |
| Spring Security | 6.x |
| Spring Data JPA | 3.x |
| Hibernate | 6.x |
| JWT (jjwt) | 0.11.5 |
| H2 Database | 2.2.224 |
| Lombok | latest |
| Maven | 3.x |

---

## Project Structure

```
src/main/java/com/web/
├── controller/
│   ├── AuthController.java       # Login & Register endpoints
│   ├── AdminController.java      # Admin-only endpoints
│   └── AccountController.java    # Account CRUD endpoints
├── service/
│   ├── UserService.java          # User registration logic
│   ├── AccountService.java       # Account business logic
│   └── UserDetailsServiceImpl.java # Spring Security user loading
├── security/
│   ├── SecurityConfig.java       # Security filter chain configuration
│   ├── JwtService.java           # JWT generation & validation
│   └── JwtAuthFilter.java        # JWT request filter
├── entity/
│   ├── User.java                 # User entity
│   ├── Role.java                 # Role entity
│   ├── UserRole.java             # USER / ADMIN enum
│   └── Account.java              # Account entity
├── repo/
│   ├── UserRepository.java
│   ├── RoleRepository.java
│   └── AccountRepository.java
├── dto/
│   ├── AuthRequest.java          # Login/Register request body
│   └── AccountResponse.java      # Account response DTO
├── runner/
│   └── Runner.java               # Seeds roles and default users on startup
└── SpringApplication.java
```

---

## Features

- **JWT Authentication** — stateless token-based auth, no sessions
- **Role-Based Authorization** — `USER` and `ADMIN` roles
- **BCrypt Password Encoding** — passwords never stored in plain text
- **Spring AOP Logging** — method execution time and call tracking
- **JPA Relationships** — `@ManyToMany` between `User` and `Role`
- **Auto-seeded Data** — roles and default users created on startup
- **Global Exception Handling** — `@ControllerAdvice` for consistent error responses
- **Input Validation** — `@Valid` with `@NotBlank`, `@NotNull`, `@Min`

---

## API Endpoints

### Auth — Public

| Method | URL | Description |
|---|---|---|
| `POST` | `/api/v1/auth/register` | Register new user |
| `POST` | `/api/v1/auth/login` | Login and receive JWT token |

### Accounts — Authenticated

| Method | URL | Description |
|---|---|---|
| `GET` | `/api/v1/accounts` | Get all accounts |
| `GET` | `/api/v1/accounts/{id}` | Get account by ID |
| `POST` | `/api/v1/accounts` | Create new account |
| `PUT` | `/api/v1/accounts/{id}` | Update account |
| `DELETE` | `/api/v1/accounts/{id}` | Delete account |

### Admin — ADMIN role required

| Method | URL | Description |
|---|---|---|
| `GET` | `/api/admin` | Admin dashboard |

---

## Authentication Flow

```
1. POST /api/v1/auth/register  { username, password }
   → User saved with BCrypt encoded password
   → USER role assigned automatically

2. POST /api/v1/auth/login  { username, password }
   → Credentials validated
   → JWT token returned

3. GET /api/v1/accounts
   Authorization: Bearer <token>
   → JwtAuthFilter validates token
   → Username extracted from token
   → User loaded from DB
   → Request proceeds to controller
```

---

## Request & Response Examples

### Register
```http
POST /api/v1/auth/register
Content-Type: application/json

{
  "username": "alice",
  "password": "password123"
}
```

### Login
```http
POST /api/v1/auth/login
Content-Type: application/json

{
  "username": "alice",
  "password": "password123"
}
```
Response:
```
eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhbGljZSJ9...
```

### Authenticated Request
```http
GET /api/v1/accounts
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```

---

## Security Configuration

```
Public endpoints:     /api/v1/auth/**  → no token required
Admin endpoints:      /api/admin/**    → ADMIN role required
Everything else:      authenticated    → valid JWT required
Session policy:       STATELESS        → no server-side sessions
CSRF:                 disabled         → REST API, not browser forms
```

---

## Default Users (seeded on startup)

| Username | Password | Role |
|---|---|---|
| `admin` | `admin123` | ADMIN |
| `AxmadulloProgrammer` | `12345678` | USER |

---

## JWT Configuration

```properties
jwt.secret=yourSecretKeyHereMustBe256BitsLong!!
jwt.expiration=86400000   # 24 hours in milliseconds
```

---

## Running the Application

```bash
# Clone and build
mvn clean install

# Run
mvn spring-boot:run

# Access H2 Console (dev only)
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:~/testdb
Username: sa
Password: (empty)
```

---

## AOP Logging

All service methods are intercepted by `LoggingAspect`:

```
Calling: getById
Returned: AccountResponse(id=1, owner=Alice, balance=100.0)
Finished: getById
Took 12 ms
```

---

## Database Schema

```sql
users table:
| id | username | password  |

roles table:
| id | roles  |
| 1  | USER   |
| 2  | ADMIN  |

user_roles table (join):
| user_id | role_id |

accounts table:
| id | owner | balance |
```