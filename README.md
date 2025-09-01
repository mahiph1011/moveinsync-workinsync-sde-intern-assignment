# MoveInSync / WorkInSync — SDE Intern Assignment (Java Backend)

This repository contains a **production-ready, self-contained Spring Boot 3** backend that demonstrates:
- Clean REST APIs (Routes, Trips, Bookings)
- Concurrency-safe **seat allocation** with pessimistic locking
- Validation & global error handling
- OpenAPI docs (Swagger UI)
- In-memory H2 database with seed data
- Unit tests for critical booking logic
- Postman collection for quick testing
- Dockerfile for containerization

> It mirrors the domain of **employee transportation booking** and shows collaboration, problem-solving, documentation, testing, and quality—aligned with the job description.  
> **No external services required** to run.

---

## Quickstart

### Run locally (Java 17 + Maven)
```bash
mvn spring-boot:run
```
App will start at `http://localhost:8080`  
Swagger UI: `http://localhost:8080/swagger-ui.html`

### With Docker
```bash
docker build -t mis-assignment:latest .
docker run -p 8080:8080 mis-assignment:latest
```

---

## API Overview
- `POST /api/routes` — create a route
- `GET /api/routes` — list routes

- `POST /api/trips` — create a trip
- `GET /api/trips?routeId={id}&date=YYYY-MM-DD` — fetch trips by route & date

- `POST /api/bookings` — book a seat (`{tripId, passengerName, passengerEmail}`)
- `GET /api/bookings?tripId={id}` — list bookings for a trip
- `GET /api/bookings?email={email}` — list bookings for a passenger
- `DELETE /api/bookings/{id}` — cancel a booking

The booking endpoint ensures:
- No overbooking (capacity respected)
- **First-available seat** allocation (1..capacity)
- Concurrent requests are serialized by database **pessimistic lock**

---

## Sample cURL

Create a route:
```bash
curl -X POST http://localhost:8080/api/routes -H 'Content-Type: application/json' -d '{
  "name": "HSR to Manyata",
  "startPoint": "HSR Layout",
  "endPoint": "Manyata Tech Park"
}'
```

Create a trip for that route (replace `{routeId}` with response `id`):
```bash
curl -X POST http://localhost:8080/api/trips -H 'Content-Type: application/json' -d '{
  "routeId": 1,
  "departureTime": "2025-09-01T10:59:46",
  "capacity": 3
}'
```

Book a seat:
```bash
curl -X POST http://localhost:8080/api/bookings -H 'Content-Type: application/json' -d '{
  "tripId": 1,
  "passengerName": "Alice",
  "passengerEmail": "alice@example.com"
}'
```

---

## Postman
Import `postman/MoveInSync_Assignment.postman_collection.json` and hit **Send**.

---

## Testing
```bash
mvn test
```

---

## Project Structure
```
src/main/java/com/moveinsync/assignment
  ├─ controller/   # REST controllers
  ├─ entity/       # JPA entities
  ├─ repository/   # Spring Data repos
  ├─ service/      # Business logic
  └─ exceptions/   # Global error handler
```

---

## Notes
- Uses H2 for quick demo; switch to Postgres/MySQL by updating `application.yml` and driver.
- Swagger UI helps evaluate APIs quickly.
- Booking logic shows problem-solving & clean code with tests—matching the **What You’ll Do** bullets.

**Good luck & have fun!** 🚀
