# Loyalty SaaS Microservices

> Backend microservices for a multi-tenant loyalty platform for small retail stores (UMKM). Customers are identified by phone number only — no signup needed. Each store manages its own point rules through a database-driven rule engine.

## 🎯 Background

Small and medium retail stores in Indonesia usually don't have a proper loyalty program. If they do, it's often a paper stamp card, or they think loyalty programs are only for big businesses. This project is a backend for a platform where stores can sign up, set their own point rules (minimum purchase, max points per transaction, etc.), and process customer transactions with zero friction — customers don't need to install an app or create an account.

This project is also built as a technical portfolio to show understanding of microservice architecture: service-to-service authentication, database-driven business rules with the Strategy Pattern, role-based access control, and defense-in-depth security.

## 🏗️ Architecture

```
                         ┌──────────────┐
      Client/Postman ──▶ │ API Gateway  │  :8080
                         │ (JWT check)  │
                         └──────┬───────┘
              ┌────────────────┼────────────────┐
              ▼                                 ▼
       ┌────────────────┐              ┌────────────────────┐
       │  Auth Service    │              │  Loyalty Service    │
       │  :8081           │              │  :8082 (3 instances) │
       │                  │              │   ← Nginx LB          │
       └────────┬─────────┘              └──────────┬──────────┘
                ▼                                    ▼
          ┌───────────┐                       ┌─────────────┐
          │  auth-db   │                       │ loyalty-db   │
          │ PostgreSQL │                       │ PostgreSQL   │
          └───────────┘                       └─────────────┘
```

**Key design decisions:**

- **Database-per-service**: `auth-service` and `loyalty-service` each have their own PostgreSQL database. This keeps them loosely coupled at the data level.

- **Implicit customer registration**: customers are identified by phone number, with no explicit "sign up" step. When a new phone number shows up in a transaction, the system creates a customer record automatically. This removes friction for users who aren't used to digital apps.

- **Multi-tenant customer data**: a phone number is unique **per store**, not globally (`UNIQUE(phoneNumber, store_id)`). The same phone number can belong to different customers at different stores, each with its own point balance.

- **Store creation is a separate, explicit step** — not triggered automatically when a user registers. A user can create an account in `auth-service` without a `loyalty-service` call ever happening. This avoids a distributed transaction problem: if `auth-service` called `loyalty-service` synchronously during registration and the call failed, the user would exist without a store, an inconsistent state that's hard to recover from. The trade-off is one extra API call before a store owner can process transactions. A more seamless alternative — `auth-service` publishing a `UserRegistered` event that `loyalty-service` subscribes to (e.g. via Kafka) — is a natural next step, listed under Future Improvements.

- **Database-driven Rule Engine with Strategy Pattern**: point rules (minimum transaction amount, max points per transaction) are stored as data in the `loyalty_rules` table, not hardcoded. Each rule type has its own handler class, resolved through `RuleTypeEnum`. This lets a store turn rules on or off without a new deployment.

- **Rules split by behavior**: rules are split into two interfaces — `LoyaltyValidationRule` (can reject a transaction, e.g. minimum amount) and `LoyaltyPointsAdjustmentRule` (adjusts the point number, e.g. a max cap). They were split because they have fundamentally different responsibilities and return types.

- **`amountPerPoint` is a required field**, not part of the optional rules — without this conversion ratio, the point system can't work at all. This is different from the other rules, which are genuinely optional per store.

- **Role-based access** (`ROLE_STORE_OWNER`, `ROLE_ADMIN`) is embedded as a claim in the JWT and enforced with Spring Security's `@PreAuthorize`. New accounts always default to `ROLE_STORE_OWNER` — a client can never choose `ROLE_ADMIN` at registration, since that would let anyone self-assign admin rights.

- **`RoleEnum` is duplicated in `auth-service` and `loyalty-service`**, not shared through a common library. Each service stays independently deployable and buildable; the two only agree on the string value carried inside the JWT claim, not on shared Java code.

- **JWT validated at two layers (defense in depth)**: the API Gateway checks the token first and rejects invalid ones before they ever reach a backend service. `loyalty-service` then validates the token again independently, using the same secret key as `auth-service`. Neither layer trusts the other blindly.

- **Every customer and transaction query is scoped through the store ID derived from the JWT**, never from a client-supplied ID. This is what stops one store from reading another store's customer or transaction data, even if they guess a valid ID.

## 🛠️ Tech Stack

- **Backend**: Java 21, Spring Boot 4.1.0
- **API Gateway**: Spring Cloud Gateway (WebFlux), Spring Cloud 2025.1.2
- **Database**: PostgreSQL 16
- **Auth**: JWT (jjwt 0.12.6), Spring Security, BCrypt
- **Load Balancing**: Nginx
- **Containerization**: Docker, Docker Compose
- **Build**: Maven
- **Testing**: JUnit 5, Mockito

## 🚀 Running Locally

### Prerequisites
- Docker Desktop (https://www.docker.com/products/docker-desktop)
- Docker Compose v2 (included in recent Docker Desktop versions)

### Setup

```bash
git clone git@github.com:Septir94/loyalty-saas-microservices.git
cd loyalty-saas-microservices

cp .env.example .env
# edit .env if needed, or keep the defaults for local development

docker compose up --build
```

All traffic goes through the gateway on port 8080. Individual services are also exposed directly for debugging:
- **API Gateway** (main entry point): http://localhost:8080
- **Auth Service** (direct): http://localhost:8081
- **Loyalty Service** (direct): http://localhost:8082

### Environment Variables

See `.env.example` for the full list of required variables. `JWT_SECRET` must be **the same** across `auth-service`, `loyalty-service`, and `api-gateway` — `auth-service` signs the token, the other two validate it using the same secret key.

## 📡 API Documentation

All requests below go through the gateway (`localhost:8080`). Endpoints under `/api/loyalty/**` require a `Authorization: Bearer <token>` header, except where noted.

### Auth Service

```
POST /api/auth/register
Body: { "email": "store@example.com", "password": "min8characters", "username": "storename" }
Response: { "id": 1, "email": "store@example.com" }
→ New accounts always get ROLE_STORE_OWNER by default.

POST /api/auth/login
Body: { "email": "store@example.com", "password": "min8characters" }
Response: { "token": "eyJhbGc..." }
```

### Store Management

```
POST /api/loyalty/v1/stores
Body: { "name": "My Store", "amountPerPoint": 10000 }
Response: { "id": 1, "name": "My Store" }
→ One account can only create one store. A transaction cannot be
  processed until a store has been created for that account.
```

### Loyalty / Transactions

```
POST /api/loyalty/v1/transaction
Body: { "phoneNumber": "081234567890", "amount": 50000 }
Response: { "pointsEarned": 5, "totalPoints": 5 }
```

### Customer Management

```
POST /api/loyalty/v1/customers
Body: { "phoneNumber": "081234567890", "name": "Budi" }
Response: { "phoneNumber": "081234567890", "name": "Budi", "totalPoints": 0 }
→ Explicit customer registration for cases where the store wants to create a customer before the first transaction.

POST /api/loyalty/v1/customers/{phoneNumber}/inactivate
Response: { "phoneNumber": "081234567890", "name": "Budi", "active": false }
→ Mark a customer inactive without deleting their history or points.

GET /api/loyalty/customers
Response: [ { "id": 1, "phoneNumber": "081234567890", "totalPoints": 5 } ]
→ Read-only list of customers belonging to the calling store's account.

GET /api/loyalty/customers/{phoneNumber}/history
Response: [ { "id": 1, "transactionAmount": 50000, "pointsEarned": 5, "createdAt": "..." } ]
→ Read-only transaction history for a specific customer. Returns 404 if the phone number exists but belongs to a different store.
```

## 🧠 How the Rule Engine Works

Each store's point rules live in the `loyalty_rules` table, each with a `ruleType`, `ruleValue`, and an `isActive` flag. Every rule type has its own handler class, auto-wired by Spring into a `Map<RuleTypeEnum, Handler>`. Adding a new rule just means adding a new handler class — no changes to existing code (Open/Closed Principle).

Rules implemented so far:
- `MIN_TRANSACTION_AMOUNT` — rejects a transaction below a minimum amount
- `MAX_POINTS_PER_TRANSACTION` — caps the points earned in a single transaction

## ✅ Testing

Unit tests cover the rule engine in isolation:
- `MinAmountRuleHandler` / `MaxPointsRuleHandler` — pure logic, no Spring context needed
- `RuleEngineServiceImpl` — verifies the `isActive` flag is respected and inactive rules are skipped

Manual end-to-end testing via Postman covers:
- Register & login, duplicate email rejected with 409
- Store creation, duplicate store creation rejected with 409
- Transaction below minimum rejected, transaction above the cap capped correctly
- Repeat transactions on the same phone number accumulate points
- A store cannot read another store's customers or transaction history
- Requests without a token, or with an invalid/expired token, are rejected at the gateway before reaching a backend service
- `ROLE_ADMIN`-only endpoints reject a `ROLE_STORE_OWNER` token with 403

## 🎥 Demo

- [Demo video link — coming soon]

## 🧠 What I Learned / Technical Challenges

- `user` is a reserved keyword in PostgreSQL. Using it as a table name caused a confusing `column does not exist` error, because the generated schema didn't match expectations. Fixed by explicitly naming the table `users` with `@Table(name = "users")`.
- `depends_on` in Docker Compose only guarantees a container has started, not that PostgreSQL is ready to accept connections. Fixed with a healthcheck (`pg_isready`) and `condition: service_healthy`.
- The "max points per transaction" rule was initially forced into the same interface as "minimum transaction amount", even though they behave very differently — one rejects a transaction, the other adjusts a calculated number. Splitting them into two interfaces (`LoyaltyValidationRule` and `LoyaltyPointsAdjustmentRule`) led to a cleaner design, closer to the Interface Segregation Principle.
- A global exception handler that was too generic (catching `Exception.class` and always returning 500) was hiding status codes that should have been more specific, like 404 for a missing endpoint.
- Spring Cloud 2025.x renamed `spring-cloud-starter-gateway` to `spring-cloud-starter-gateway-server-webflux`, and moved the route configuration prefix from `spring.cloud.gateway.routes` to `spring.cloud.gateway.server.webflux.routes`. Neither change produces an obvious error — routes configured under the old prefix are silently ignored rather than rejected, so the gateway starts normally but never loads any routes. This took a while to track down because `GET /actuator/gateway/routes` returning an empty array was the only real clue.
- Spring Cloud Gateway (WebFlux) and `spring-boot-starter-web` (Servlet) cannot coexist in the same service — they're two different, mutually exclusive embedded server models.

## 🔮 Future Improvements

Intentionally not built yet:
- Event-driven store creation: have `auth-service` publish a `UserRegistered` event (e.g. via Kafka) that `loyalty-service` subscribes to, instead of requiring a separate `POST /api/loyalty/stores` call
- More rules: `DAILY_EARN_CAP`, `POINTS_EXPIRY_DAYS`
- Tier/level system for the loyalty program
- Token revocation (a suspended user's existing JWT stays valid until it expires — there's no blacklist or short-lived access token + refresh token setup yet)
- Automated integration tests (currently only unit tests + manual Postman testing)
- OAuth2 login for store admins

## 📄 License

MIT