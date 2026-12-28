# Servitium Hub | Backend

REST API for a service booking platform that allows customers to discover services, manage reservations and access their booking history.

Servitium Hub is an individual full-stack project developed during my Java Full-Stack training at Technofutur TIC and subsequently improved through additional features and bug fixes.

[Frontend Repository](https://github.com/tomashm9/servitium-hub-front) · [LinkedIn](https://www.linkedin.com/in/tomashm9/)

---

## Features

- User registration and authentication using JWT
- Role-based access control with Spring Security
- Company and service management
- Service categories and availability management
- Reservation creation, modification and cancellation
- Personal reservation history for authenticated customers
- Company locations and opening hours management

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend development |
| Spring Boot 3.2.5 | Application framework |
| Spring Security | Authentication and authorisation |
| JWT | Token-based authentication |
| Spring Data JPA | Data persistence |
| Hibernate | Object-relational mapping |
| PostgreSQL | Relational database |
| MapStruct | Object mapping |
| Lombok | Boilerplate reduction |
| Maven | Build and dependency management |

## Architecture

The application follows a layered architecture organised into six Maven modules.

| Module | Responsibility |
|---|---|
| `controller` | REST endpoints and application entry point |
| `service` | Business logic and application services |
| `repository` | Database access and queries |
| `domain` | Entities and domain models |
| `config` | Security, JWT configuration and data initialisation |
| `common` | Shared components and utilities |

## Selected API Endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/v1/auth/login` | Authenticate a user |
| POST | `/v1/auth/signup/clients` | Register a customer |
| POST | `/v1/auth/signup/owners` | Register a business owner |

### Services

| Method | Endpoint | Description |
|---|---|---|
| GET | `/v1/services` | Retrieve available services |
| GET | `/v1/services/{id}` | Retrieve a specific service |
| GET | `/v1/services/companies/{id}` | Retrieve services by company |
| POST | `/v1/services` | Create a service |

### Reservations

| Method | Endpoint | Description |
|---|---|---|
| GET | `/v1/reservations` | Retrieve the authenticated customer's reservations |
| GET | `/v1/reservations/{id}` | Retrieve a reservation |
| POST | `/v1/reservations` | Create a reservation |
| PUT | `/v1/reservations/{id}` | Update a reservation |
| DELETE | `/v1/reservations/{id}` | Delete a reservation |

## Getting Started

### Prerequisites

- JDK 21
- PostgreSQL
- Git
- Maven Wrapper (included)

### 1. Clone the repository

```bash
git clone https://github.com/tomashm9/servitium-hub-back.git
cd servitium-hub-back
```

### 2. Configure the database

Create a dedicated PostgreSQL database for local development.

```sql
CREATE DATABASE servitium_hub;
```

### 3. Configure environment variables

The application reads its configuration from environment variables.

Example local development configuration:

```properties
DATABASE_URL=jdbc:postgresql://localhost:5432/servitium_hub
DATABASE_USERNAME=your_username
DATABASE_PASSWORD=your_password
DATABASE_DRIVER=org.postgresql.Driver
DATABASE_DDL_AUTO=update
DATABASE_SHOW_SQL=false
DATABASE_FORMAT_SQL=true

SERVER_PORT=8090

JWT_ALGORITHM=HmacSHA256
JWT_SECRET=your_generated_secret
JWT_EXPIRE_AT=3600000

ANGULAR_ALLOWED_ORIGINS=http://localhost:4200
```

Replace the placeholders with your own credentials and use a cryptographically random JWT secret of at least 32 bytes.

Configure these variables in your IDE or shell before starting the application.

### 4. Build and run

Using Windows PowerShell:

```powershell
.\mvnw.cmd clean install
.\mvnw.cmd -pl controller spring-boot:run
```

Using Linux or macOS:

```bash
./mvnw clean install
./mvnw -pl controller spring-boot:run
```

The API should be available at `http://localhost:8090`.

### 5. Run the frontend

Follow the setup instructions in the [Angular frontend repository](https://github.com/tomashm9/servitium-hub-front).

## Recent Improvements

### Customer reservation history

Implemented a dedicated endpoint to retrieve reservations associated with the authenticated customer.

The implementation connects the security context, service layer and repository queries to support the Angular customer dashboard.

### Reservation time persistence

Identified and fixed a scheduling issue where reservations were saved using the submission time instead of the appointment time selected by the customer.

The fix involved changes across both the Angular frontend and Spring Boot backend.

### Demo account configuration

Corrected the initialisation of customer roles to ensure demo accounts receive the appropriate permissions.

## Future Improvements

- Complete the business owner dashboard
- Expand automated unit and integration test coverage
- Add OpenAPI documentation
- Containerise the application with Docker
- Improve error handling and validation

## Author

**Tomás Mendes**

[GitHub](https://github.com/tomashm9) · [LinkedIn](https://www.linkedin.com/in/tomashm9/)
