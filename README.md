# Lekki Property Management System

## Overview

This project is a simple Java-based property management application developed as part of the Dufuna Java Programme.

It demonstrates object-oriented programming, Java Collections, interfaces, repository patterns, service-layer implementation, dependency injection, and input validation.

## Features

- Create and save property records.
- Retrieve a property using its ID.
- Retrieve all registered properties.
- Update existing property records.
- Validate property information before saving or updating.
- Handle invalid inputs using `IllegalArgumentException`.
- Store property records using Java HashMap.

## Project Structure

```text
com.dufuna.berlin.ogooluwaakinleye
│
├── lekki
│   ├── repository
│   │   ├── SimpleLekkiPropertyRepository.java
│   │   └── SimpleLekkiPropertyRepositoryImpl.java
│   │
│   ├── service
│   │   ├── LekkiPropertyService.java
│   │   └── MockLekkiPropertyService.java
│   │
│   └── MockLekkiPropertyApp.java
│
└── model
    └── LekkiProperty.java
```

## Technologies Used

- Java 17
- Maven
- JUnit
- IntelliJ IDEA

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Ensure Java 17 and Maven are configured.
4. Run the Maven tests:

```bash
mvn clean install
```

5. Run `MockLekkiPropertyApp.java` to execute the application.

## Learning Outcomes

- Understanding Java interfaces and implementations.
- Applying encapsulation and object-oriented principles.
- Working with Java Collections, particularly HashMap.
- Implementing repository and service layers.
- Applying constructor dependency injection.
- Writing reusable validation methods.
- Handling invalid inputs and exceptions.
- Writing and executing unit tests.

## Author

Ogooluwa Akinleye

Dufuna Java Programme

# Sprint 6 – JUnit and Spring Framework

## Overview

Sprint 6 focused on improving Java programming skills, understanding software testing with JUnit, learning the fundamentals of the Spring Framework, and building a Tax Calculator application using Spring Boot.

## Learning Objectives

During this sprint, I worked on:

- Understanding Java naming conventions and clean code practices.
- Understanding Java generics and annotations.
- Learning unit testing with JUnit 5.
- Understanding Inversion of Control (IoC).
- Understanding Dependency Injection (DI).
- Building a REST API using Spring Boot.
- Persisting and retrieving data using Spring Data JPA.
- Writing unit tests for business logic and repository operations.

## 1. JUnit Testing

I implemented unit tests for my previous Sprint 5 property management classes and the new tax calculation service.

### Test Classes

| Test Class | Description | Tests Passed |
|---|---|---:|
| `TaxCalculationServiceImplTest` | Tests tax calculation and invalid income validation. | 5 |
| `MockLekkiPropertyServiceTest` | Tests property service operations and input validation. | 8 |
| `SimpleLekkiPropertyRepositoryImplTest` | Tests saving, retrieving, updating and validating properties. | 11 |
| **Total** | | **24** |

### Testing Concepts Learned

- `@Test` – Identifies a test method.
- `@BeforeEach` – Executes setup before each test.
- `@Mock` – Creates a mock dependency using Mockito.
- `@InjectMocks` – Injects mock dependencies into the class being tested.
- `assertEquals()` – Checks whether expected and actual values are equal.
- `assertThrows()` – Checks whether a method throws an expected exception.
- `verify()` – Checks whether a dependency method was called.
- `assertSame()` – Checks whether two references point to the same object.

All 24 tests passed successfully.

## 2. Spring Framework

I learned the fundamentals of the Spring Framework, particularly:

### Inversion of Control (IoC)

IoC means that Spring manages the creation and lifecycle of application objects instead of requiring developers to create and manage every object manually.

### Dependency Injection (DI)

DI allows a class to receive its dependencies from an external source rather than creating those dependencies itself.

I implemented constructor-based dependency injection in my service classes.

### Spring Annotations

Some annotations I worked with include:

- `@SpringBootApplication`
- `@Service`
- `@RestController`
- `@Repository`
- `@Entity`
- `@Table`
- `@Configuration`
- `@Bean`
- `@GetMapping`
- `@PostMapping`

## 3. Tax Calculator Application

As the practical exercise for Sprint 6, I developed a Tax Calculator REST API using Spring Boot.

### Technologies Used

- Java 17
- Spring Boot 3.5.7
- Maven
- Spring Data JPA
- H2 Database
- JUnit 5
- Mockito
- IntelliJ IDEA

### Application Features

1. Tax brackets are represented using a JPA entity.
2. Tax brackets are stored in an H2 database.
3. The application loads initial tax bracket records when the database is empty.
4. The tax calculation logic is implemented in a service layer.
5. The REST API accepts income and calculates the applicable tax.
6. The application provides an endpoint to retrieve available tax brackets.
7. JUnit and Mockito are used to test the tax calculation service.

### Tax Calculation Logic

The application identifies the applicable tax bracket based on the supplied income.

The calculation uses:

**Tax = Base Tax + ((Income - Minimum Income) × Tax Rate)**

The tax rate is stored as a decimal value. For example, 32.5% is represented as `0.325`.

### API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tax/calculate` | Calculates tax based on supplied income. |
| GET | `/api/tax/brackets` | Retrieves all stored tax brackets. |

### Example API Request

**POST** `/api/tax/calculate`

Request body:

```json
{
  "income": 50000
}
```

Expected response using the sample tax brackets:

```json
{
  "income": 50000,
  "tax": 7796.81
}
```

**GET** `/api/tax/brackets`

Returns the tax brackets stored in the database.

## 4. Project Architecture

The application follows a layered architecture:

- **Entity:** Represents the tax bracket database table.
- **Repository:** Handles database operations using Spring Data JPA.
- **Service:** Contains the tax calculation business logic.
- **Controller:** Exposes REST API endpoints.
- **DTO:** Transfers request and response data.
- **Configuration:** Loads initial tax bracket data.

## 5. Key Lessons Learned

Through Sprint 6, I improved my understanding of:

- Writing clean and maintainable Java code.
- Testing application behaviour using JUnit.
- Using Mockito to isolate dependencies during testing.
- Understanding the difference between unit testing services and testing repository implementations.
- Applying dependency injection.
- Understanding how Spring manages application components.
- Building REST APIs with Spring Boot.
- Connecting Spring Boot applications to databases using Spring Data JPA.
- Separating application responsibilities using layered architecture.

## Conclusion

Sprint 6 strengthened my understanding of Java application development, unit testing, and the Spring Framework. Building the Tax Calculator helped me apply these concepts in a practical project while improving my ability to write testable and maintainable applications.


# Sprint 7 – Tax Calculation REST API

## Overview

Sprint 7 focuses on **Spring REST APIs and Microservices**. The objective was to extend the Tax Calculator application developed in Sprint 6 by exposing its existing tax calculation functionality through REST API endpoints.

The application allows users and external applications to submit income details and receive calculated tax results in JSON format.

## Objectives

- Extend the existing Sprint 6 Tax Calculator application.
- Reuse the previously implemented tax calculation service.
- Create REST API endpoints using Spring Boot.
- Accept income through HTTP requests.
- Return tax calculation results in JSON format.
- Validate user input and handle invalid income.
- Write integration tests for the REST API.

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Maven
- H2 Database
- JUnit 5
- Mockito
- MockMvc

## Project Structure

```text
tax/
├── config/
│   └── TaxBracketDataLoader.java
├── controller/
│   └── TaxController.java
├── dto/
│   ├── TaxCalculationRequest.java
│   └── TaxCalculationResponse.java
├── entity/
│   └── TaxBracket.java
├── repository/
│   └── TaxBracketRepository.java
└── service/
    ├── TaxCalculationService.java
    └── TaxCalculationServiceImpl.java
```

## API Endpoints

The application exposes the following REST API endpoints:

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tax/calculate` | Calculates tax using income submitted in a JSON request body. |
| GET | `/api/tax/calculate?income=50000` | Calculates tax using an income query parameter. |
| GET | `/api/tax/brackets` | Retrieves all available tax brackets. |

## Example API Requests

### 1. Calculate Tax Using POST

**Endpoint:**

```http
POST http://localhost:8080/api/tax/calculate
```

**Request Body:**

```json
{
  "income": 50000
}
```

**Sample Response:**

```json
{
  "income": 50000,
  "tax": 7862.81
}
```

### 2. Calculate Tax Using GET

**Endpoint:**

```http
GET http://localhost:8080/api/tax/calculate?income=50000
```

This endpoint accepts income as a query parameter and returns the calculated tax.

### 3. Retrieve Tax Brackets

**Endpoint:**

```http
GET http://localhost:8080/api/tax/brackets
```

This endpoint returns the available tax brackets stored in the database.

## Input Validation and Error Handling

The API validates income before performing calculations.

- Income is required.
- Negative income values are rejected.
- Invalid requests return HTTP `400 Bad Request`.
- Successful requests return HTTP `200 OK`.

## Running the Application

### Prerequisites

Ensure the following are installed:

- Java JDK 17 or later
- Apache Maven
- IntelliJ IDEA or another Java IDE

### Step 1: Clone the Repository

```bash
git clone https://github.com/justogooluwa/dufuna-berlin-ogooluwaakinleye
```

### Step 2: Navigate to the Project Directory

```bash
cd address
```

### Step 3: Clean and Build the Project

Run:

```bash
mvn clean install
```

This command:

- Removes previously generated build files.
- Compiles the source code.
- Runs the project's tests.
- Packages the application.
- Installs the built artifact into your local Maven repository if the build succeeds.

### Step 4: Run the Spring Boot Application

Run:

```bash
mvn spring-boot:run
```

This starts the Spring Boot application.

By default, the application runs at:

```text
http://localhost:8080
```

### Step 5: Test the API

Use Postman or another API testing tool to test the endpoints.

For example:

```http
POST http://localhost:8080/api/tax/calculate
```

With JSON body:

```json
{
  "income": 50000
}
```

## Testing

Integration tests were implemented using:

- JUnit 5
- Spring Boot Test
- MockMvc

The tests verify:

1. Tax calculation through the POST endpoint.
2. Tax calculation through the GET endpoint.
3. Rejection of negative income.
4. Retrieval of all tax brackets.

Run all tests using:

```bash
mvn clean test
```

## Key Learning Outcomes

Through Sprint 7, I learned how to:

- Understand REST API architecture.
- Build REST endpoints using Spring Boot.
- Work with HTTP methods such as GET and POST.
- Receive and process JSON request bodies using `@RequestBody`.
- Handle query parameters using `@RequestParam`.
- Return structured JSON responses.
- Use `ResponseEntity` for HTTP responses.
- Validate incoming API requests.
- Handle exceptions in REST controllers.
- Test REST endpoints using MockMvc.
- Build and run Spring Boot applications using Maven.

## Conclusion

Sprint 7 provided practical experience in exposing existing business logic through REST APIs using Spring Boot. The Tax Calculator application now allows external clients to submit income details and retrieve tax calculations through HTTP requests.

This sprint strengthened my understanding of backend API development and provided a foundation for learning how independently deployable services communicate in a microservices architecture.

