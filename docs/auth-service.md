# Auth Service

## Overview
Handles user registration and login for Mini-GFG application.

## Tech Stack
- Spring Boot 3.x
- H2 Database (File Mode)
- Spring Security (Custom Config)
- JPA with jakarta.persistence

## Entity: User
| Field | Type | Notes |
|-------|------|------|
| id | Long | Auto-increment primary key |
| email | String | Unique, required |
| fullName | String | Required |
| passwordHash | String | Stored using BCrypt |
| role | String | Default "USER" |

## Endpoints
| Method | Endpoint | Request Params | Response |
|--------|---------|----------------|---------|
| POST | /api/auth/register | email, fullName, password | "User registered successfully" / "Email already exists" |
| POST | /api/auth/login | email, password | "Login successful" / "Invalid credentials" / "User not found" |
| GET | /api/auth/hello | none | "Auth Service is running!" |

## Security
- `/api/auth/**` → Public access
- All other endpoints → Secured (will require JWT later)

## Notes for Future Developers
- Passwords are hashed with BCrypt.
- H2 DB file stored in `/data/auth-db` for persistence.
- JWT authentication will be added in next iteration.
