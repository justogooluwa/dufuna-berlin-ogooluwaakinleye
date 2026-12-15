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


# Sprint 7: Spring REST APIs and Microservices

## Sprint Overview

Sprint 7 focused on understanding Spring REST APIs and how applications expose their functionality to external clients.

Building on the tax calculator developed in Sprint 6, I extended the application by exposing the existing tax calculation service through REST API endpoints using Spring Boot.

The objective was to allow external applications to submit income values and receive calculated tax results through HTTP requests.

## Learning Objectives

During this sprint, I learned:

- The fundamentals of REST APIs.
- How HTTP methods such as GET and POST work.
- How Spring Boot simplifies REST API development.
- How to expose business logic through REST endpoints.
- How controllers communicate with service classes.
- How to accept JSON requests and return JSON responses.
- How to test REST APIs using Spring Boot Test and MockMvc.
- The basic concepts and benefits of microservices architecture.

## Implementation

### 1. Reusing the Existing Tax Calculation Service

Rather than creating a new tax calculator, I reused the `TaxCalculationService` developed in Sprint 6.

The service remains responsible for:
- Retrieving tax brackets from the database.
- Identifying the applicable tax bracket.
- Calculating the tax based on the applicable rate and base tax.
- Returning the calculated tax as a `BigDecimal`.

This separation ensures that the business logic stays independent of the REST API layer.

### 2. Creating the REST Controller

I implemented `TaxController.java` using Spring Boot's `@RestController` annotation.

The controller exposes two endpoints:

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tax/income` | Accepts income and calculates tax. |
| GET | `/api/tax/brackets` | Retrieves all available tax brackets. |

### 3. Tax Calculation API

The POST endpoint accepts a JSON request containing the user's income.

**Request:**

```json
{
  "income": 50000
}
```

The controller passes the income to the existing tax calculation service.

**Example response:**

```json
{
  "income": 50000,
  "tax": 7862.81
}
```

The API returns the calculated tax in JSON format.

### 4. Retrieving Tax Brackets

The GET endpoint:

```http
GET /api/tax/brackets
```

Returns the tax brackets stored in the database as a JSON array.

### 5. Input Validation and Error Handling

I implemented validation to prevent invalid income values from being processed.

The application rejects:
- Negative income values.
- Missing income values.

Invalid income requests return an HTTP `400 Bad Request` response.

### 6. Integration Testing

I created `TaxControllerIntegrationTest.java` to verify that the REST API works correctly within the Spring Boot application context.

I used:

- `@SpringBootTest` to load the Spring application context.
- `@AutoConfigureMockMvc` to configure MockMvc.
- `MockMvc` to simulate HTTP requests.
- `jsonPath()` to verify values in JSON responses.
- JUnit 5 to execute the tests.

The controller integration tests cover:

1. Successful tax calculation through the REST API.
2. Rejection of negative income.
3. Successful retrieval of tax brackets.

I also retained the existing `TaxCalculationIntegrationTest.java` from Sprint 6 to verify database persistence and tax calculation.

## Application Architecture

The application follows a layered structure:

```text
External Client (Postman)
          |
          v
     TaxController
          |
          v
 TaxCalculationService
          |
          v
 TaxBracketRepository
          |
          v
       H2 Database
```

Each layer has a specific responsibility:

- **Controller:** Handles incoming HTTP requests and returns responses.
- **Service:** Contains the tax calculation business logic.
- **Repository:** Communicates with the database.
- **Database:** Stores the tax brackets.

## Testing Results

All tests were executed using Maven:

```bash
mvn clean test
```

**Test results:**

- Total tests: 31
- Failures: 0
- Errors: 0
- Skipped: 0
- Build status: SUCCESS

## Technologies and Tools Used

- Java 17
- Spring Boot 3.5.7
- Spring Web
- Spring Data JPA
- H2 Database
- JUnit 5
- Spring Boot Test
- MockMvc
- Maven
- IntelliJ IDEA
- Postman

## What I Learned

Through Sprint 7, I gained practical experience in exposing existing Java business logic through REST APIs.

I learned how to build REST endpoints with Spring Boot, handle HTTP requests, process JSON data, return appropriate HTTP responses, and validate API functionality through integration testing.

I also strengthened my understanding of layered application architecture and how REST APIs allow different applications to communicate.

This sprint extended my tax calculator from an application with internal business logic into an application whose functionality can be accessed through HTTP endpoints.

