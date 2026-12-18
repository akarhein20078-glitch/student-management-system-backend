# Student Management System Backend

A RESTful API built using Java and Spring Boot to manage students, teachers, and classes.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Jakarta Validation

## Features

- Student Management (CRUD)
- Teacher Management (CRUD)
- Class Management (CRUD)
- DTO Pattern
- Request Validation
- Global Exception Handling
- RESTful API

## API Endpoints

### Students
- GET /api/students
- GET /api/students/{id}
- POST /api/students
- PUT /api/students/{id}
- DELETE /api/students/{id}

### Teachers
- GET /api/teachers
- GET /api/teachers/{id}
- POST /api/teachers
- PUT /api/teachers/{id}
- DELETE /api/teachers/{id}

### Classes
- GET /api/classes
- GET /api/classes/{id}
- POST /api/classes
- PUT /api/classes/{id}
- DELETE /api/classes/{id}

## Database

MySQL

Configure your database credentials in application.properties before running the application.

## How to Run

1. Clone the repository.
2. Configure MySQL.
3. Update database configuration.
4. Run the application using Maven.

```bash
./mvnw spring-boot:run
```
