# fruit-api-h2

**Description**: REST API for managing a fruit shop's stock, built with Spring Boot 3 and an H2 in-memory database. It implements a full CRUD on the `Fruit` entity following the MVC pattern, DTO pattern, input validation, global exception handling, and TDD.

---

## 📌 Exercise Statement

### Description

This project develops a REST API with Spring Boot that implements a full CRUD on the `Fruit` entity. It uses an in-memory SQL database (H2), widely used in development and testing environments for its speed and simplicity.

Through this exercise you will learn to:

- Build REST APIs using Spring Boot.
- Manage data persistence with Spring Data JPA.
- Correctly apply HTTP verbs (`GET`, `POST`, `PUT`, `DELETE`) and handle response status codes.
- Implement dynamic routes with Path Params.
- Write and run automated tests following TDD (Test-Driven Development).
- Handle exceptions globally using a `GlobalExceptionHandler`.
- Structure a project correctly following the MVC pattern.
- Use the DTO pattern and validate input data with Bean Validation annotations.
- Create a multi-stage `Dockerfile` to package the application for production.
- Configure the database connection through environment variables.

### Level 1 — CRUD Exercise with H2

The goal is to manage fruit stock entries, recording for each one the product name and its weight in kilos.

#### Expected Endpoints

| Method   | Endpoint       | Description              | Success Response  |
|----------|----------------|--------------------------|-------------------|
| `POST`   | `/fruits`      | Create a new fruit       | `201 Created`     |
| `GET`    | `/fruits`      | Get all fruits           | `200 OK`          |
| `GET`    | `/fruits/{id}` | Get a fruit by ID        | `200 OK`          |
| `PUT`    | `/fruits/{id}` | Update a fruit           | `200 OK`          |
| `DELETE` | `/fruits/{id}` | Delete a fruit by ID     | `204 No Content`  |

---

## ✨ Features

- ✅ Full CRUD on the `Fruit` entity
- ✅ DTO pattern (`FruitDTO`) to decouple the API layer from the JPA entity
- ✅ Input validation with Bean Validation (`@NotBlank`, `@Positive`)
- ✅ Centralised exception handling with `@RestControllerAdvice`
  - `404 Not Found` when the fruit does not exist
  - `400 Bad Request` when input data is invalid
- ✅ Integration tests for endpoints with `@SpringBootTest` + `MockMvc`
- ✅ Unit tests for the service layer with `Mockito`
- ✅ Multi-stage Dockerfile optimised for production
- ✅ `docker-compose.yml` with environment variables via `.env`

---

## 🛠 Technologies

| Category         | Technology                                 |
|------------------|--------------------------------------------|
| Language         | Java 21 (LTS)                              |
| Framework        | Spring Boot 3.5.x                          |
| Persistence      | Spring Data JPA · H2 Database (in-memory)  |
| Validation       | Spring Validation (Bean Validation)        |
| Boilerplate      | Lombok                                     |
| Testing          | JUnit 5 · Mockito · MockMvc                |
| Build            | Maven 3.9.x                                |
| Containers       | Docker · Docker Compose                    |

---

## 📁 Project Structure

```
fruit-api-h2/
├── src/
│   ├── main/
│   │   ├── java/cat/itacademy/s04/t02/n01/fruit_api_h2/
│   │   │   ├── FruitApiH2Application.java
│   │   │   ├── controllers/
│   │   │   │   └── FruitController.java        # REST endpoints
│   │   │   ├── exception/
│   │   │   │   ├── FruitNotFoundException.java
│   │   │   │   └── GlobalExceptionHandler.java # Global error handling
│   │   │   ├── model/
│   │   │   │   ├── Fruit.java                  # JPA entity
│   │   │   │   └── dto/
│   │   │   │       └── FruitDTO.java           # DTO with validation
│   │   │   ├── repository/
│   │   │   │   └── FruitRepository.java        # Spring Data JPA
│   │   │   └── services/
│   │   │       └── FruitService.java           # Business logic
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/cat/itacademy/s04/t02/n01/fruit_api_h2/
│           ├── controllers/
│           │   └── FruitControllerTest.java    # Integration tests (MockMvc)
│           └── services/
│               └── FruitServiceTest.java       # Unit tests (Mockito)
├── Dockerfile                                  # Multi-stage build
├── docker-compose.yml
├── .env.example                                # Environment variables template
└── pom.xml
```

---

## 🚀 Installation & Setup

### Prerequisites

- Java 21
- Maven 3.9+
- Docker and Docker Compose (optional, for container execution)

### 1. Clone the repository

```bash
git clone <REPOSITORY_URL>
cd fruit-api-h2
```

### 2. Run locally with Maven

```bash
./mvnw spring-boot:run
```

The API will be available at: `http://localhost:8080`

### 3. Run with Docker

```bash
# Copy the environment variables template
cp .env.example .env

# Build the image and start the container
docker compose up --build
```

To stop the container:

```bash
docker compose down
```

### 4. Environment variables

Copy `.env.example` to `.env` and adjust the values if needed:

```dotenv
SPRING_PROFILES_ACTIVE=prod
SPRING_DATASOURCE_URL=jdbc:h2:mem:fruitdb
SPRING_DATASOURCE_USERNAME=sa
SPRING_DATASOURCE_PASSWORD=
SERVER_PORT=8080
```

### 5. Run the tests

```bash
./mvnw test
```

---

## 📸 Demo

### H2 Console

Available when running locally at: `http://localhost:8080/h2-console`

| Field     | Value                 |
|-----------|-----------------------|
| JDBC URL  | `jdbc:h2:mem:fruitdb` |
| User Name | `sa`                  |
| Password  | *(empty)*             |

### Request examples

**Create a fruit**
```bash
curl -X POST http://localhost:8080/fruits \
  -H "Content-Type: application/json" \
  -d '{"name": "Apple", "weightInKilos": 5}'
```

**Get all fruits**
```bash
curl http://localhost:8080/fruits
```

**Get a fruit by ID**
```bash
curl http://localhost:8080/fruits/1
```

**Update a fruit**
```bash
curl -X PUT http://localhost:8080/fruits/1 \
  -H "Content-Type: application/json" \
  -d '{"name": "Green Apple", "weightInKilos": 7}'
```

**Delete a fruit**
```bash
curl -X DELETE http://localhost:8080/fruits/1
```

---

## 🧩 Technical Decisions

### DTO Pattern
`FruitDTO` is used to decouple the JPA entity (`Fruit`) from the presentation layer. This allows input validations (`@NotBlank`, `@Positive`) to be applied without polluting the domain entity.

### GlobalExceptionHandler
`@RestControllerAdvice` centralises error handling:
- `FruitNotFoundException` → `404 Not Found`
- `MethodArgumentNotValidException` → `400 Bad Request` with per-field error details

### TDD
The project was developed following TDD:
- **Unit tests** (`FruitServiceTest`): test the service logic in isolation using `Mockito`.
- **Integration tests** (`FruitControllerTest`): test HTTP endpoints end-to-end using `@SpringBootTest` + `MockMvc` against the real H2 database.

### Docker multi-stage build
The `Dockerfile` uses two stages to keep the final image as small as possible:
1. **Build**: `maven:3.9.6-eclipse-temurin-21` — compiles the project and generates the `.jar`.
2. **Runtime**: `eclipse-temurin:21-jre` — lightweight image that only runs the `.jar`.
