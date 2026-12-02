# FlowMatrix Team Service

A Spring Boot microservice responsible for managing teams and team memberships in the FlowMatrix platform.

## Technology Stack

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- MySQL 8
- Maven
- Swagger / OpenAPI

## Features

- Create, retrieve, update, and delete teams.
- Retrieve teams by owner ID.
- Search teams by name.
- Add members to teams.
- Retrieve team members.
- Remove members from teams.
- Input validation and centralized exception handling.
- Interactive API documentation using Swagger.

## Configuration

1. Create a MySQL database:

   ```sql
   CREATE DATABASE flowmatrix_teams;
   ```

2. Copy `src/main/resources/application-example.properties` to `src/main/resources/application.properties`.

3. Update the database username and password in `application.properties`.

## Run the Application

Run using Maven:

```bash
mvn spring-boot:run
```

Or run `TeamServiceApplication.java` from IntelliJ IDEA.

The service runs on:

```text
http://localhost:8086
```

## Swagger API Documentation

Once the application is running, visit:

```text
http://localhost:8086/swagger-ui/index.html
```

## API Endpoints

Base URL: `/api/v1/teams`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/` | Create a team |
| GET | `/` | Get all teams |
| GET | `/{id}` | Get team by ID |
| PUT | `/{id}` | Update a team |
| DELETE | `/{id}` | Delete a team |
| GET | `/owner/{ownerId}` | Get teams by owner |
| GET | `/search?name={name}` | Search teams by name |
| POST | `/{teamId}/members` | Add a team member |
| GET | `/{teamId}/members` | Get team members |
| DELETE | `/{teamId}/members/{userId}` | Remove a team member |

## Team Roles

- OWNER
- ADMIN
- MEMBER

## Database

Database name: `flowmatrix_teams`

The application uses Hibernate to manage database tables.

## Author

FlowMatrix Project