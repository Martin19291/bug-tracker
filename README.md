# Bug Tracker

A simple bug tracking application built with Java and Spring Boot. Create, manage, and track issues with status workflows, user assignment, and filtering.

## Tech Stack

- Java 17
- Spring Boot 3.2
- Spring Security
- Thymeleaf
- H2 Database
- Maven

## Features

- Create and manage tickets (bugs, features, tasks)
- Status workflow: Open → In Progress → Resolved → Closed
- Priority levels: Low, Medium, High, Critical
- User registration and authentication
- Assign tickets to users
- Filter tickets by status, priority, or search
- Dashboard with ticket statistics

## Running Locally

Make sure you have Java 17+ and Maven installed.

```bash
git clone https://github.com/YOUR_USERNAME/bug-tracker.git
cd bug-tracker
./mvnw spring-boot:run
```

Open http://localhost:8080 in your browser.

### Default Users

| Username  | Password  |
|-----------|-----------|
| admin     | admin123  |
| developer | dev123    |

## Database

The app uses an embedded H2 database (in-memory). Data resets on restart. The database schema is documented in `sql/schema.sql`.

You can access the H2 console at http://localhost:8080/h2-console with:
- JDBC URL: `jdbc:h2:mem:bugdb`
- Username: `sa`
- Password: *(empty)*

## Running Tests

```bash
./mvnw test
```
