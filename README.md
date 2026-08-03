# Loyalty SaaS Microservices

> Backend microservices for a multi-tenant loyalty platform for small retail stores (UMKM). Customers are identified by phone number only — no signup needed. Each store manages its own point rules through a database-driven rule engine.

## 🎯 Background

Small and medium retail stores in Indonesia usually don't have a proper loyalty program. If they do, it's often a paper stamp card, or they think loyalty programs are only for big businesses. This project is a backend for a platform where stores can sign up, set their own point rules (minimum purchase, max points per transaction, etc.), and process customer transactions with zero friction — customers don't need to install an app or create an account.

This project is also built as a technical portfolio to show understanding of microservice architecture: service-to-service authentication, database-driven business rules with the Strategy Pattern, and defense-in-depth security.

## 🏗️ Architecture

```
      Client/Postman
             │
             ▼
   ┌──────────────────┐
   │  Auth Service     │  :8081
   │  (register/login) │
   └────────┬──────────┘
            │ JWT
            ▼
   ┌──────────────────┐
   │ Loyalty Service   │  :8082
   │  - Transaction     │
   │  - Rule Engine     │
   └────────┬──────────┘
            │
   ┌────────┴────────┐
   ▼                 ▼
┌─────────┐     ┌──────────┐
│ auth-db │     │loyalty-db │
│PostgreSQL│    │PostgreSQL │
└─────────┘     └──────────┘
```

**Key design decisions:**

- **Database-per-service**: `auth-service` and `loyalty-service` each have their own PostgreSQL database. This keeps them loosely coupled at the data level.

- **Implicit customer registration**: customers are identified by phone number, with no explicit "sign up" step. When a new phone number shows up in a transaction, the system creates a customer record automatically. This removes friction for users who aren't used to digital apps.

- **Multi-tenant customer data**: a phone number is unique **per store**, not globally (`UNIQUE(phoneNumber, store_id)`). The same phone number can belong to different customers at different stores, each with its own point balance.

- **Database-driven Rule Engine with Strategy Pattern**: point rules (minimum transaction amount, max points per transaction) are stored as data in the `loyalty_rules` table, not hardcoded. Each rule type has its own handler class, resolved through `RuleTypeEnum`. This lets a store turn rules on or off without a new deployment.

- **Rules split by behavior**: rules are split into two interfaces — `LoyaltyValidationRule` (can reject a transaction, e.g. minimum amount) and `LoyaltyPointsAdjustmentRule` (adjusts the point number, e.g. a max cap). They were split because they have fundamentally different responsibilities and return types.

- **`amountPerPoint` is a required field**, not part of the optional rules — without this conversion ratio, the point system can't work at all. This is different from the other rules, which are genuinely optional per store.

- **JWT validated at two layers (defense in depth)**: `loyalty-service` validates the token independently, using the same secret key as `auth-service`, instead of trusting a single checkpoint.

## 🛠️ Tech Stack

- **Backend**: Java 21, Spring Boot 4.1.0
- **Database**: PostgreSQL 16
- **Auth**: JWT (jjwt 0.12.6), Spring Security, BCrypt
- **Containerization**: Docker, Docker Compose
- **Build**: Maven

## 🚀 Running Locally

### Prerequisites
- Docker Desktop (https://www.docker.com/products/docker-desktop)
- Docker Compose v2 (included in recent Docker Desktop versions)

### Setup

```bash
git clone git@github.com:Septir94/loyalty-saas-microservices.git
cd loyalty-app

cp .env.example .env
# edit .env if needed, or keep the defaults for local development

docker compose up --build
```

Services will be available through the gateway at:
- **API Gateway**: http://localhost:8080
- **Auth endpoints**: http://localhost:8080/api/auth/**
- **Loyalty endpoints**: http://localhost:8080/api/loyalty/**

### Environment Variables

See `.env.example` for the full list of required variables. One important note: `JWT_SECRET` must be **the same** in both services, since `auth-service` signs the token and `loyalty-service` validates it using the same secret key.

## 📡 API Documentation

### Auth Service (via API Gateway)

```
POST /api/auth/register
Body: { "email": "store@example.com", "password": "min8characters", "username": "storename" }
Response: { "id": 1, "email": "store@example.com" }

POST /api/auth/login
Body: { "email": "store@example.com", "password": "min8characters" }
Response: { "token": "eyJhbGc..." }
```

### Loyalty Service (via API Gateway)

```
POST /api/loyalty/transaction
Header: Authorization: Bearer <token>
Body: { "phoneNumber": "081234567890", "amount": 50000 }
Response: { "pointsEarned": 5, "totalPoints": 5 }
```

All documented endpoints should be called through the gateway on port 8080, not directly through the underlying service ports.

Store and rule setup is currently done manually in the database. There's no admin endpoint yet (see Future Improvements).

## 🧠 How the Rule Engine Works

Each store's point rules live in the `loyalty_rules` table, each with a `ruleType`, `ruleValue`, and an `isActive` flag. Every rule type has its own handler class, auto-wired by Spring into a `Map<RuleTypeEnum, Handler>`. Adding a new rule just means adding a new handler class — no changes to existing code (Open/Closed Principle).

Rules implemented so far:
- `MIN_TRANSACTION_AMOUNT` — rejects a transaction below a minimum amount
- `MAX_POINTS_PER_TRANSACTION` — caps the points earned in a single transaction

## ✅ Testing

Tested manually through Postman, covering:
- Register & login work, password is stored as a BCrypt hash
- Duplicate email registration is rejected with a 409
- A normal transaction earns points based on `amountPerPoint`
- A transaction below the minimum is rejected with a clear message
- A large transaction has its points capped by `MAX_POINTS_PER_TRANSACTION`
- Repeat transactions on the same phone number add up points instead of resetting

Automated unit tests for the rule engine and point calculation are still in progress (see Future Improvements).

## 🎥 Demo

- [Demo video link — coming soon]

## 🧠 What I Learned / Technical Challenges

- `user` is a reserved keyword in PostgreSQL. Using it as a table name caused a confusing `column does not exist` error, because the generated schema didn't match expectations. Fixed by explicitly naming the table `users` with `@Table(name = "users")`.
- `depends_on` in Docker Compose only guarantees a container has started, not that PostgreSQL is ready to accept connections. Fixed with a healthcheck (`pg_isready`) and `condition: service_healthy`.
- The "max points per transaction" rule was initially forced into the same interface as "minimum transaction amount", even though they behave very differently — one rejects a transaction, the other adjusts a calculated number. Splitting them into two interfaces (`LoyaltyValidationRule` and `LoyaltyPointsAdjustmentRule`) led to a cleaner design, closer to the Interface Segregation Principle.
- A global exception handler that was too generic (catching `Exception.class` and always returning 500) was hiding status codes that should have been more specific, like 404 for a missing endpoint.

## 🔮 Future Improvements

Intentionally not built yet:
- Admin endpoint for stores to manage their own `LoyaltyConfig` and `LoyaltyRules` (currently inserted manually into the database)
- More rules: `DAILY_EARN_CAP`, `POINTS_EXPIRY_DAYS`
- API Gateway (Spring Cloud Gateway) as a single entry point
- Load balancing with Nginx across multiple `loyalty-service` instances
- Automated unit and integration tests
- Tier/level system for the loyalty program
- OAuth2 login for store admins

## 📄 License

MIT
