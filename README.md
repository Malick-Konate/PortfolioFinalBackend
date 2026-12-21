# Portfolio Backend

REST API for my personal developer portfolio, built with Spring Boot. It serves
the projects shown on the portfolio, receives messages from the contact form,
and provides a protected admin API to manage content.

## Tech stack

- Java 25, Spring Boot 4
- Spring Data JPA with PostgreSQL
- Spring Security with JWT (single admin account)
- MapStruct and Lombok
- JUnit 5 and Mockito
- Docker and Docker Compose

## Features

- Public list of projects, with a public UUID instead of the database id
- Admin-only create, update and delete for projects
- Contact form: public to send, admin-only to read and delete
- JWT login for the admin (credentials come from environment variables)
- Consistent JSON error responses through a global exception handler
- Request validation and unit tests for the service layer

## Architecture

A single Spring Boot application organized in layers:

| Layer | Responsibility |
|---|---|
| `PresentationLayer` | Controllers and request/response models |
| `BusinessLayer` | Services with the business rules |
| `DataLayer` | JPA entities and repositories |
| `MappingLayer` | MapStruct mappers between entities and models |
| `Exceptions` | Custom exceptions and the global error handler |

## Run it locally

Requirements: Docker.

1. Copy `.env.example` to `.env` and fill in the values:

   ```bash
   # BCrypt hash of your admin password
   docker run --rm httpd:2 htpasswd -bnBC 10 "" 'yourPassword' | tr -d ':\n'

   # random JWT secret
   openssl rand -base64 48
   ```

   Keep the single quotes around the hash in `.env`.

2. Start everything:

   ```bash
   docker compose up --build
   ```

The API is available at `http://localhost:8080`.

## API

| Method | Endpoint | Access | Description |
|---|---|---|---|
| GET | `/api/projects` | Public | List all projects |
| GET | `/api/projects/{projectId}` | Public | Get one project |
| POST | `/api/projects` | Admin | Create a project |
| PUT | `/api/projects/{projectId}` | Admin | Update a project |
| DELETE | `/api/projects/{projectId}` | Admin | Delete a project |
| POST | `/api/auth/login` | Public | Log in, returns a JWT |
| POST | `/api/contact` | Public | Send a contact message |
| GET | `/api/contact` | Admin | List contact messages |
| DELETE | `/api/contact/{messageIdentifier}` | Admin | Delete a message |

Admin endpoints need the header `Authorization: Bearer <token>`.

Example:

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"yourPassword"}'
```

## Tests

```bash
./gradlew test
```

Unit tests cover the project, contact and auth services (JUnit 5 and Mockito).
A context test starts the application on an in-memory H2 database.

## Roadmap

- React frontend served behind nginx
- "Live projects" area showing my running demos
- Rate limiting and email notification on the contact form
- CI with GitHub Actions
