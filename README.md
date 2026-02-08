# Endterm Project — Car Rental REST API (Spring Boot)

This project is the **Endterm Project** implementation for a **Car Rental** system.  
It converts the layered Java application (Assignments 3–4) into a **Spring Boot RESTful API** and integrates:

- **Design Patterns**: Singleton, Factory, Builder
- **Component Principles**: REP, CCP, CRP (package/module organization)
- **SOLID + Advanced OOP**
- **REST API** (CRUD)
- **Database**: H2 (default) or PostgreSQL (optional)

---

## A) Project overview

Core domain:
- **Vehicle** (abstract) → `EconomyCar`, `LuxuryCar`
- **Customer**
- **Rental** (date-based booking contract)

Key rules:
- Vehicle must be **active** to rent
- Rental dates must be valid (`startDate <= endDate`, start not in the past)
- A vehicle cannot have **overlapping** ACTIVE/RESERVED rentals

---

## B) REST API documentation

Base URL: `http://localhost:8080`

### Vehicles
- `GET /api/vehicles` — list all
- `GET /api/vehicles/{id}` — get by id
- `POST /api/vehicles` — create
- `PUT /api/vehicles/{id}` — update
- `DELETE /api/vehicles/{id}` — delete

**Create vehicle (POST /api/vehicles)**

```json
{
  "type": "ECONOMY",
  "name": "Toyota Corolla",
  "plateNumber": "KZ-777-AAA",
  "dailyRate": 15000,
  "active": true
}
```

### Customers
- `GET /api/customers`
- `GET /api/customers/{id}`
- `POST /api/customers`
- `PUT /api/customers/{id}`
- `DELETE /api/customers/{id}`

**Create customer (POST /api/customers)**

```json
{
  "name": "Alice Johnson",
  "email": "alice@example.com",
  "phone": "+7 777 123 45 67"
}
```

### Rentals
- `GET /api/rentals` — list all (optional filter `?status=ACTIVE`)
- `GET /api/rentals/{id}` — get by id
- `POST /api/rentals` — create
- `PATCH /api/rentals/{id}/status` — update status
- `DELETE /api/rentals/{id}` — delete

**Create rental (POST /api/rentals)**

```json
{
  "vehicleId": 1,
  "customerId": 1,
  "startDate": "2026-06-20",
  "endDate": "2026-06-22",
  "notes": "Customer wants child seat"
}
```

**Update rental status (PATCH /api/rentals/{id}/status)**

```json
{ "status": "ACTIVE" }
```

---

## C) Design patterns

### 1) Singleton
- `patterns/AppConfig` — app config singleton
- `utils/DatabaseConfigManager` — DB config singleton (demonstration)
- `patterns/LoggingService` — logging singleton

### 2) Factory
- `patterns/VehicleFactory`
  - Creates **subclasses** of `model/Vehicle`:
    - `model/EconomyCar`
    - `model/LuxuryCar`

### 3) Builder
- `patterns/RentalBuilder`
  - Builds a complex `Rental` object (vehicle, customer, dates, notes, status)
  - Computes `totalPrice` via `utils/PriceCalculator`

---

## D) Component principles (REP / CCP / CRP)

Recommended structure is applied:

```
src/main/java/com/jobescape/carrental/
  controller/   (REST controllers)
  service/      (business logic)
  repository/   (data access)
  model/        (domain entities)
  dto/          (request DTOs)
  exception/    (global error handling)
  patterns/     (design patterns)
  utils/        (shared helpers)
```

- **REP**: Reusable modules like `repository`, `utils`, `patterns`
- **CCP**: Classes that change together (e.g., rental logic) are grouped (`service`)
- **CRP**: Avoid bundling unrelated classes; each package stays focused

---

## E) SOLID & OOP summary

- **S**: Controllers are thin; business logic in services.
- **O**: Factory allows new Vehicle subtypes without rewriting controllers.
- **L**: Vehicle subtypes can replace Vehicle base type safely.
- **I**: Repositories expose minimal interfaces (JpaRepository).
- **D**: Controllers depend on abstractions (service layer), not DB specifics.

---

## F) Database schema

Default database: **H2 in-memory** (auto-created via JPA).

Entities:
- `Vehicle` (single-table inheritance: ECONOMY / LUXURY)
- `Customer`
- `Rental` (many-to-one → Vehicle, Customer)

---

## G) System architecture diagram & UML

- PlantUML file: `docs/uml.puml`
- Add a rendered image if your instructor requires `docs/uml.png`

---

## H) How to run

### Option 1 — H2 (default)
```bash
mvn spring-boot:run
```

H2 Console:
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:car_rental_db`

### Option 2 — PostgreSQL (optional)
Edit `src/main/resources/application.properties`:

- `spring.datasource.url=jdbc:postgresql://localhost:5432/car_rental_db`
- `spring.datasource.username=postgres`
- `spring.datasource.password=postgres`

Then run:
```bash
mvn spring-boot:run
```

---

## I) Reflection

- The conversion to REST forced clear separation between **API layer** and **domain logic**.
- Factory + inheritance made it easy to extend car types cleanly.
- Builder improved readability and prevented long constructors for Rental creation.
- Global exception handling produces consistent JSON errors for the client.
