# HPE Employee Management REST API

A RESTful web service built with Java Spring Boot as part of the 
HPE Forage Software Engineering Program.

## Technologies Used
- Java Spring Boot
- Maven
- JUnit Testing

## Project Structure
src/main/java/com/example/demo/
├── DemoApplication.java
├── Employee.java
├── Employees.java
├── EmployeeController.java
└── EmployeeManager.java

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /employees | Returns all employees |
| POST | /employees | Adds a new employee |

## How to Run
```bash
./mvnw spring-boot:run
```

## How to Test
```bash
./mvnw test
```

## Sample Employee Data
```json
{
    "employee_id": 1,
    "first_name": "John",
    "last_name": "Smith",
    "email": "john.smith@hpe.com",
    "title": "Software Engineer"
}
```