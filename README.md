<<<<<<< HEAD
# Midas
Project repo for the JPMC Advanced Software Engineering Forage program
=======
# JPMorgan Chase Software Engineering Job Simulation

A Spring Boot microservice built as part of **JPMorgan Chase & Co.'s Software Engineering Job Simulation** on [Forage](https://www.theforage.com/) — completed July 2026.

The project simulates a real-world transaction processing pipeline: consuming high-volume transaction messages from Kafka, persisting and validating them against a relational database, enriching transactions with data from an external incentive service, and exposing REST endpoints for querying account balances.

---

## 🏦 Overview

This service models a simplified banking transaction pipeline built around event-driven architecture and clean layering between messaging, persistence, and external integrations.

**Key capabilities:**
- Consumes and deserializes transaction messages from a configurable Kafka topic
- Validates transactions and persists them using Spring Data JPA
- Updates user balances across relational `User` records
- Calls an external REST **Incentive API** and incorporates the response into the transaction workflow
- Exposes a REST endpoint to query user balances (JSON response)
- Fully tested using an embedded Kafka test framework and Maven test suites

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java |
| Framework | Spring Boot |
| Messaging | Apache Kafka (embedded Kafka for testing) |
| Persistence | Spring Data JPA, H2 (in-memory SQL database) |
| External Integration | RestTemplate (REST Incentive API) |
| Build/Test | Maven, JUnit |

---

## 📂 Architecture

```
Kafka Topic (Transactions)
        │
        ▼
Kafka Consumer ── deserializes messages
        │
        ▼
Transaction Service ── validation logic
        │
        ├──► External Incentive API (RestTemplate)
        │
        ▼
Spring Data JPA ── persists Transaction & updates User balance
        │
        ▼
   H2 Database
        │
        ▼
REST Controller ── GET /balance/{userId} → JSON response
```

---

## ✅ What This Project Demonstrates

1. **Kafka Integration** — Configured a consumer to subscribe to a configurable topic and deserialize high-volume transaction messages reliably.
2. **H2 Integration** — Modeled `User` and `Transaction` entities with Spring Data JPA, handling balance updates transactionally.
3. **External REST Integration** — Connected to an external Incentive API using `RestTemplate`, parsing responses and folding incentive data into the transaction flow.
4. **REST API Controller** — Built a clean, well-structured endpoint for querying user balances while maintaining separation of concerns between controller, service, and repository layers.
5. **Testing & Verification** — Used embedded Kafka for integration testing, Maven test suites for unit/integration coverage, and debugger-driven inspection to validate correctness across the pipeline.

---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+

### Run the application
```bash
mvn spring-boot:run
```

### Run tests
```bash
mvn test
```

The application uses an in-memory H2 database, so no external database setup is required.

---

## 📜 Certification

This project was completed as part of the **JPMorgan Chase & Co. Software Engineering Job Simulation** on Forage, covering practical tasks in:
- Project Setup
- Kafka Integration
- H2 Integration
- REST API Integration
- REST API Controller

---

## 👤 Author

**Mohammad Haleem**
[Portfolio](https://portfolio-black-eta-18.vercel.app/) · [GitHub](https://github.com/haleem-07) · [LinkedIn](https://www.linkedin.com/in/mohd-haleem-2a108627a/)
>>>>>>> 6fdbe10ddc4eb7743b34e766ac4d011a17fbbc4f
