# Auction-and-Bidding-Platform

Full-stack Auction and Bidding Platform featuring real-time bidding, item management, live sessions, dispute resolution, and payment handling.

## Project Structure

- **`auction-bidding-platform-backend/`**: Java Spring Boot backend handling business logic, bid placement, live sessions, disputes, and REST APIs.
- **`auction-bidding-platform-ui/`**: Frontend React/Vite UI application for user interaction and bidding interface.

## Getting Started

### Backend Setup
1. Navigate to `auction-bidding-platform-backend`
2. Configure application properties (e.g. database credentials in `src/main/resources/application.properties`)
3. Run with Maven: `./mvnw spring-boot:run` or `mvn spring-boot:run`

### Frontend Setup
1. Navigate to `auction-bidding-platform-ui`
2. Install dependencies: `npm install`
3. Start development server: `npm run dev`
