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
