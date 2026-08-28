# BidBazaar — Auction & Bidding Platform System (Backend)

Enterprise-grade Spring Boot 3.x backend for the BidBazaar multi-tier auction and bidding platform.

## Tech Stack
- **Language**: Java 17
- **Framework**: Spring Boot 3.2.3
- **ORM / Persistence**: Spring Data JPA / Hibernate
- **Database**: MySQL 8.x (with H2 in-memory dev fallback)
- **Security**: Spring Security + JWT (Stateless Token Authentication)
- **API Documentation**: OpenAPI 3 / Swagger UI (`springdoc-openapi`)
- **Realtime Streaming**: Spring WebSocket (STOMP over SockJS)

---

## Database Setup (MySQL)

1. Create the MySQL database:
   ```sql
   CREATE DATABASE bidbazaar_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. Configure environment variables or update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/bidbazaar_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
   spring.datasource.username=root
   spring.datasource.password=your_mysql_password
   ```

---

## How to Run

1. Open terminal inside `auction-bidding-platform-backend/`.
2. Compile and run with Maven:
   ```bash
   mvn clean spring-boot:run
   ```

3. Default seeded test user credentials (seeded on startup):
   - **Admin**: `admin@bidbazaar.com` / `password123`
   - **Seller**: `seller@bidbazaar.com` / `password123`
   - **Bidder**: `bidder@bidbazaar.com` / `password123`
   - **Auctioneer**: `auctioneer@bidbazaar.com` / `password123`

---

## Swagger UI & API Docs

Once running, access interactive OpenAPI documentation at:
- **Swagger UI**: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
- **OpenAPI JSON**: [http://localhost:8080/api-docs](http://localhost:8080/api-docs)

---

## Realtime WebSocket Channel
- **Endpoint**: `/ws-auction` (STOMP over SockJS)
- **Topic Subscription**: `/topic/lots/{lotId}/bids`
