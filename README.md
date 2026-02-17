# Supply Chain Management System (Spring Boot + Vanilla JS)

A production-grade, resume-ready full-stack Supply Chain Management platform with secure JWT auth, role-based access, modular REST APIs, analytics dashboard, and enterprise architectural practices.

## 1) System Architecture Overview

### High-level architecture
- **Frontend**: static SPA-like dashboard (`HTML/CSS/Vanilla JS`) served by Spring Boot.
- **Backend API**: Spring Boot REST controllers with layered architecture:
  - Controller → Service → Repository → MySQL
  - DTOs + validation + exception handler.
- **Security**: JWT access tokens + refresh tokens, BCrypt passwords, RBAC (`ADMIN`, `MANAGER`, `STAFF`).
- **Observability**: SLF4J/Logback via Spring logging levels and persisted audit logs.
- **Docs**: OpenAPI/Swagger at `/swagger-ui/index.html`.

### Layered package structure
```
com.scm
├── config
├── controller
├── dto
├── entity
├── exception
├── repository
├── security
└── service
```

## 2) Database Schema

Core normalized relational model (MySQL):
- `users` (1) ↔ (N) `refresh_token`
- `supplier` (1) ↔ (N) `supplier_history`
- `category` (1) ↔ (N) `product`
- `product` + `warehouse` ↔ `inventory` (unique per product/warehouse)
- `inventory` (1) ↔ (N) `inventory_movement`
- `purchase_orders` (1) ↔ (N) `purchase_order_item`
- `customer_orders` (1) ↔ (N) `customer_order_item`
- `customer_orders` (1) ↔ (1) `shipment`
- `audit_log` stores user actions and metadata

### Performance considerations
- Indexed columns for frequent lookups (`email`, `sku`, `trackingId`, action/time).
- Unique constraints for data integrity (email, SKU, inventory tuple, tracking ID).

## 3) Backend Implementation (Step-by-step)

1. **Security Foundation**
   - Configured stateless security filter chain.
   - Implemented JWT generation/validation and auth filter.
   - Added BCrypt password hashing and role-based authz.

2. **Authentication Module**
   - Register, login, refresh token endpoints.
   - Persistent refresh tokens with revocation flag and expiry.
   - User action audit events (register/login).

3. **Core Domain Modules**
   - Supplier management + reliability score computation.
   - Product/category/warehouse catalog APIs.
   - Inventory adjustment transactions + movement history.
   - Procurement lifecycle + purchase order status transitions.
   - Customer order status lifecycle.
   - Shipment creation, tracking ID generation, ETA defaults.

4. **Analytics Dashboard APIs**
   - KPI endpoint with inventory, orders, supplier metrics.
   - Supplier scoring payload ready for charting.

5. **Cross-cutting concerns**
   - Validation annotations.
   - Global exception handling with consistent error payload.
   - Profile-based config (`dev` and `prod`).

## 4) Frontend Implementation

- Responsive admin dashboard with module navigation.
- Login flow with JWT persistence in `localStorage`.
- Supplier CRUD starter interface.
- Inventory listing.
- Dashboard KPI cards + Chart.js supplier reliability bar chart.
- API integration via `fetch`, centralized helper and error handling.

## 5) Integration Instructions

1. Start MySQL and ensure credentials match `application-dev.yml`.
2. Run backend (serves frontend static assets too).
3. Open `http://localhost:8080` for UI.
4. Use Swagger at `http://localhost:8080/swagger-ui/index.html`.
5. Register/login via `/api/auth/*`, then use bearer token for secured APIs.

## 6) How to Run Locally

### Prerequisites
- Java 17+
- Maven 3.9+
- MySQL 8+

### Commands
```bash
mvn clean spring-boot:run
```

### Optional production run
```bash
SPRING_PROFILES_ACTIVE=prod DB_URL=... DB_USERNAME=... DB_PASSWORD=... mvn spring-boot:run
```

## Optional Docker (starter)
```dockerfile
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/supply-chain-management-1.0.0.jar app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]
```

## 7) Resume Bullet Points

- Engineered a **production-grade Supply Chain Management system** using **Spring Boot, MySQL, and Vanilla JS**, implementing layered architecture and RESTful APIs across procurement, inventory, logistics, supplier, and order domains.
- Designed and secured enterprise authentication with **JWT + refresh tokens**, **RBAC**, and **BCrypt** encryption, improving API security posture and access governance.
- Built normalized relational schema with transactional inventory adjustments, audit logging, and lifecycle-based workflows for purchase orders, customer orders, and shipments.
- Delivered a responsive analytics dashboard with KPI aggregation and **Chart.js** visualizations for supplier performance and operational insights.
- Added professional engineering practices including OpenAPI docs, profile-based environment config, validation, centralized exception handling, and clean repository-ready structure.
