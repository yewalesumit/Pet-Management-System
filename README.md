# Pet Management System

Spring Boot REST API for a pet management application with JWT-based authentication, Google OAuth2 login, role-based authorization, and MySQL persistence.

## Tech Stack

- Java 17
- Spring Boot 4
- Spring Web
- Spring Security
- Spring Data JPA
- MySQL
- JWT (`jjwt`)
- OAuth2 Login
- Lombok

## Features

- User registration and login
- JWT authentication for protected endpoints
- Role-based access for `USER` and `ADMIN`
- Google OAuth2 login support
- CORS configuration for a frontend running on `http://localhost:3000`

## Project Structure

- `src/main/java/com/rushikesh/petproject` - application source code
- `src/main/resources` - application configuration files
- `src/test/java` - automated tests
- `controller` - REST endpoints
- `service` - business logic
- `repository` - database access
- `entity` - JPA entities
- `dto` - request payloads
- `security` - JWT and OAuth2 security components
- `config` - CORS and Spring Security setup

### Java Package Layout

```text
src/main/java/com/rushikesh/petproject
├── config
├── controller
├── dto
├── entity
├── repository
├── security
│   └── oauth
└── service
```

## Prerequisites

- Java 17+
- Maven 3.9+
- MySQL 8+

## Setup

1. Clone the repository.
2. Create a MySQL database named `pets`.
3. Update `src/main/resources/application.properties` with your local database and OAuth2 values.
4. Make sure the configured MySQL user has permission to read and write the `pets` database.
5. Start the application:

```bash
./mvnw spring-boot:run
```

On Windows, use:

```bash
mvnw.cmd spring-boot:run
```

6. Open the API in your browser or use Postman/Curl against `http://localhost:8080`.

## How To Run

1. Verify Java 17 or later is installed.
2. Verify MySQL is running locally.
3. Create the `pets` database.
4. Configure database credentials and Google OAuth2 credentials in `application.properties`.
5. Run the app with `./mvnw spring-boot:run` or `mvnw.cmd spring-boot:run`.
6. Run tests with `./mvnw test` or `mvnw.cmd test`.

## Configuration

The application currently expects these settings:

- Database URL: `jdbc:mysql://localhost:3306/pets`
- Database username and password
- Google OAuth2 client ID and client secret
- Server port: `8080`
- Frontend origin allowed by CORS: `http://localhost:3000`
- JWT-based security with stateless sessions

Recommended format:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/pets
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD

spring.security.oauth2.client.registration.google.client-id=YOUR_GOOGLE_CLIENT_ID
spring.security.oauth2.client.registration.google.client-secret=YOUR_GOOGLE_CLIENT_SECRET
```

## API Endpoints

### Authentication

- `POST /api/register` - register a new user
- `POST /api/login` - log in and receive a JWT token

### Public/Test Endpoints

- `GET /api/admin` - sample admin message
- `GET /api/user` - sample user message

### Protected Role-Based Endpoints

- `GET /api/admin/dashboard` - admin only
- `GET /api/user/profile` - user or admin

## Security Notes

- CSRF is disabled because the API uses JWT authentication.
- Sessions are stateless.
- CORS allows requests from `http://localhost:3000`.
- Do not commit real secrets to source control; use environment-specific configuration instead.
- Keep sensitive values out of source control by using environment variables or a local profile.
- If you change the frontend origin, update both `SecurityConfig` and `CorsConfig`.
- The Google OAuth2 redirect URI is configured as `http://localhost:8080/login/oauth2/code/google`.

## Important Notes

- The application uses Spring Security, so protected endpoints require a valid JWT or OAuth2 login.
- The database schema is managed automatically with `spring.jpa.hibernate.ddl-auto=update`.
- The repository currently includes sample role-based endpoints for testing admin and user access.
- If login or OAuth2 fails, verify the Google client ID, client secret, and redirect URI.

## Running Tests

```bash
./mvnw test
```

## License

Sumit Yewale
