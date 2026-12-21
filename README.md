# Incident Management System

A REST-based incident management application built against the supplied assignment brief. It uses Java 17, Spring Boot 3.4.9, Spring Security, JWT, Spring Data JPA and MySQL. The brief explicitly permits Postman as the front-end demonstration where React/front-end expertise is unavailable; therefore this deliverable provides the complete backend and an importable Postman collection rather than a React UI.

## Implemented requirements

- Multiple user registration; unique email and phone number enforced in application logic and database constraints.
- Login with BCrypt password hashing and stateless JWT authentication.
- Forgot/reset password flow with expiring, one-time reset tokens. **Demo note:** because no email provider is configured, the forgot-password endpoint returns the reset token in its response. In production, send it by email and return a generic message instead.
- User can create multiple incidents and can only list, view, update, or look up their own incidents.
- Incident ID format: `RMG` + random five-digit number + current year, e.g. `RMG345712026`. The database has a unique constraint and the generator checks for collisions.
- Enterprise/Government type, reporter information, details, reported timestamp, High/Medium/Low priority and Open/In Progress/Closed status.
- Closed incidents cannot be edited.
- Search by exact incident ID through `GET /api/incidents/{incidentId}`.
- Reporter auto-fill support through `GET /api/incidents/reporter-lookup?email=...` (searches the current user's previous incidents).
- PIN-code lookup through `GET /api/locations/pincode/{pinCode}` using the India Post public PIN-code API. The response includes district, state and country; registration can store the city/country values returned by this endpoint.
- Bean Validation and centralized API error responses.
- Swagger UI at `/swagger-ui/index.html`.

## Prerequisites

- JDK 17+
- Maven 3.8+
- MySQL 8+
- Postman (optional, for API demonstration)

## Run locally

1. Create a MySQL database (or let Hibernate create it if the DB user has permission):

   ```sql
   CREATE DATABASE incident_management;
   ```

2. Configure credentials. Defaults are `root` / `root`; override them using environment variables:

   ```bash
   export DB_URL='jdbc:mysql://localhost:3306/incident_management?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC'
   export DB_USERNAME='root'
   export DB_PASSWORD='your_password'
   export JWT_SECRET='replace-with-a-random-secret-of-at-least-32-bytes'
   ```

3. Start the application from the project root:

   ```bash
   mvn clean spring-boot:run
   ```

   Base URL: `http://localhost:8080`

4. Import `postman/Incident-Management-System.postman_collection.json` into Postman. Set `baseUrl` to `http://localhost:8080`, register a user, then login. The login request automatically saves the JWT into the `token` collection variable. Requests under Incidents use that token.

## API reference

| Method | Endpoint | Auth | Description |
|---|---|---:|---|
| POST | `/api/auth/register` | No | Register a user |
| POST | `/api/auth/login` | No | Login and receive JWT |
| POST | `/api/auth/forgot-password` | No | Generate password reset token (demo response) |
| POST | `/api/auth/reset-password` | No | Reset password using token |
| GET | `/api/locations/pincode/{pinCode}` | No | Resolve Indian PIN code to district/state/country |
| POST | `/api/incidents` | Yes | Create incident |
| GET | `/api/incidents` | Yes | List current user's incidents |
| GET | `/api/incidents/{incidentId}` | Yes | Search/view own incident by incident ID |
| PUT | `/api/incidents/{incidentId}` | Yes | Update own incident unless closed |
| GET | `/api/incidents/reporter-lookup?email=...` | Yes | Return previous person details for auto-fill |

## Example request bodies

### Register

```json
{
  "name": "Aarav Sharma",
  "email": "aarav@example.com",
  "phoneNumber": "9876543210",
  "password": "StrongPass@123",
  "address": "12 MG Road",
  "pinCode": "110001",
  "city": "New Delhi",
  "country": "India"
}
```

### Create incident

```json
{
  "incidentType": "ENTERPRISE",
  "personName": "Rohan Mehta",
  "personEmail": "rohan@example.com",
  "personPhone": "9876501234",
  "details": "Unable to access the employee portal.",
  "priority": "HIGH",
  "status": "OPEN"
}
```

### Update incident

Use the same body shape as create, with the desired values. Allowed enum values are `ENTERPRISE`, `GOVERNMENT`; `HIGH`, `MEDIUM`, `LOW`; and `OPEN`, `IN_PROGRESS`, `CLOSED`.

## Security and design notes

- Passwords are stored as BCrypt hashes, never plain text.
- JWT is required for all incident endpoints. The authenticated email is used to scope every repository query to the logged-in user; changing an incident ID in the URL cannot expose another user's incident.
- The database unique constraint is the final guard against duplicate incident IDs. For high-concurrency production deployments, use a dedicated sequence/ID allocation strategy and retry transaction on unique-key collisions.
- `ddl-auto=update` is convenient for this assignment. Use Flyway/Liquibase migrations and `ddl-auto=validate` in production.
- Reset token delivery is intentionally a demo implementation; configure an email provider before production use.
- PIN-code lookup requires outbound internet access to the India Post public API. If unavailable, the endpoint returns a clear error and the city/country can be supplied manually.

## Suggested demonstration sequence

1. Register User A and User B.
2. Login as User A; create two incidents; list and search them.
3. Update one incident to `CLOSED`; attempt another update and verify HTTP 400.
4. Login as User B and try User A's incident ID; verify HTTP 404 (no cross-user data exposure).
5. Call PIN lookup with a valid six-digit PIN.
6. Demonstrate forgot-password and reset-password using the returned demo token.

## Assignment scope

The PDF includes screenshots for the login and user-data pages but does not provide the referenced registration/forgot-password image files in the supplied PDF. This project implements the required backend flows and documents the Postman alternative allowed by the brief. A React UI can be added as a separate layer without changing the API contract.

## React frontend

A React + Vite frontend is included in the `frontend/` directory. It provides user registration, login, forgot-password request, incident listing/search, and incident create/view/edit screens. The registration form includes a PIN-code lookup that calls the backend location endpoint.

### Run the frontend

1. Start the Spring Boot backend on `http://localhost:8080`.
2. Install Node.js 18+.
3. In a terminal, change to the `frontend` directory.
4. Run `npm install` and then `npm run dev`.
5. Open `http://localhost:5173`.

The frontend uses `http://localhost:8080/api` by default. To change it, create `frontend/.env` with `VITE_API_URL=http://localhost:8080/api`.

CORS is configured for the Vite development origin `http://localhost:5173`.

Note: forgot-password is a demonstration flow until an email delivery provider is configured. A successful request response does not mean an email was sent.
