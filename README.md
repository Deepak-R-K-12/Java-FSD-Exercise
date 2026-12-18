# Java Full Stack Development (FSD) Exercises

A collection of Java Full Stack Development practice projects. The repository contains Spring Boot REST API exercises, MongoDB-based applications, an approval workflow backend, and a React frontend for the approval workflow.

## Repository Contents

| Folder | Description | Main Technologies |
|---|---|---|
| `01-Spring-Boot-User-Management/` | User registration and management REST API. Includes user request/response DTOs, validation, password hashing, exception handling, and OpenAPI configuration. | Java 21, Spring Boot 3.5.7, Spring Web, Validation, MongoDB, Spring Security Crypto, Swagger/OpenAPI |
| `Employee_management/` | Employee management REST API with employee model, DTOs, service and repository layers, validation, and exception handling. | Java 21, Spring Boot 3.5.7, Spring Web, Validation, MongoDB, Swagger/OpenAPI |
| `Approval_workflow/Approval_workflow/` | Approval workflow backend exercise with users, requests, request categories, priorities, statuses, and REST controllers. | Java 21, Spring Boot 4.2.0, Spring WebMVC, MongoDB, Validation |
| `approval_workflow-jwt/` | Approval workflow backend exercise with authentication/security-related code and request management. | Java 21, Spring Boot 4.2.0, Spring WebMVC, MongoDB, Validation, Spring Security Crypto, Swagger/OpenAPI |
| `approval-workflow-stage5-api/` | Approval workflow REST API with registration/login, role-based access, JWT authentication using an HttpOnly cookie, CSRF protection, request lifecycle management, and Swagger UI. | Java 21, Spring Boot 3.5.7, Spring Security, Spring Data MongoDB, JWT, Maven |
| `approval-workflow-react/` | React single-page frontend for the Stage 5 Approval Workflow API. | React, Vite, JavaScript, Axios, React Router |

> Each folder is a separate exercise/application. Run the backend or frontend from its own folder. The React frontend is intended to work with the `approval-workflow-stage5-api` backend.

## Prerequisites

Install the following tools before running the projects:

- **Java JDK 21**
- **Maven** (or use the included Maven Wrapper, `mvnw` / `mvnw.cmd`)
- **Node.js and npm** (for the React frontend)
- **MongoDB** (for projects that use MongoDB)
- **Git** (optional, for cloning the repository)
- **Visual Studio Code** or another Java IDE

Check your installations:

```bash
java -version
node -v
npm -v
```

## Getting Started

### 1. Clone the repository

```bash
git clone <YOUR_REPOSITORY_URL>
cd Java-FSD-Exercise
```

If you downloaded the ZIP file, extract it and open the extracted `Java-FSD-Exercise-main` folder in your IDE.

### 2. Run a Spring Boot backend

Choose the project folder you want to run. For example, to run the Stage 5 Approval Workflow API:

```bash
cd approval-workflow-stage5-api
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

You can also open the selected folder in VS Code and run its main Spring Boot application class.

The Stage 5 API uses port `8080` by default. Its Swagger UI is available at:

```text
http://localhost:8080/swagger-ui/index.html
```

### 3. Configure the Stage 5 API

The Stage 5 API reads configuration from environment variables and an optional `.env` file in `approval-workflow-stage5-api/`.

1. Copy `.env.example` to `.env`.
2. Set your MongoDB connection string in `MONGODB_URI` if you want to use an external/local MongoDB instance.
3. Set a private Base64-encoded JWT signing key in `JWT_SECRET` (at least 32 bytes before Base64 encoding).
4. Keep `.env` private; do not commit real credentials or secrets.

Example `.env` keys:

```dotenv
MONGODB_URI=mongodb://localhost:27017/approval_flow_db
JWT_SECRET=<YOUR_BASE64_ENCODED_SECRET>
JWT_EXPIRATION_MS=3600000
COOKIE_SECURE=false
```

For deployment behind HTTPS, configure `COOKIE_SECURE=true`. Configure the database and secrets through the deployment platform's environment-variable settings. Do not use the development JWT secret in production.

The Stage 5 API includes embedded MongoDB support for local development. If you configure an external MongoDB database, ensure that the database is reachable and that the connection string is correct.

### 4. Run the React frontend

Open a second terminal and move to the frontend folder:

```bash
cd approval-workflow-react
npm install
npm run dev
```

Vite prints the local development URL in the terminal (commonly `http://localhost:5173`).

The frontend needs the Stage 5 backend to be running. Check the frontend API configuration in `src/api/` if the backend URL needs to be changed for your environment.

To create a production build:

```bash
npm run build
```

To preview the production build locally:

```bash
npm run preview
```

## Approval Workflow Overview

The Stage 5 API provides an approval request process with role-based access. The request lifecycle includes:

- Creating a draft request
- Updating or submitting a draft
- Reviewer assignment
- Approving or rejecting a submitted request
- Escalating an eligible pending request
- Closing an approved or rejected request
- Archiving a closed request

The API also includes authentication endpoints for registration, login, logout, and the current user's profile. JWT authentication is stored in an HttpOnly cookie, and CSRF protection is enabled for state-changing requests.

### Main Stage 5 API routes

| Method | Endpoint | Purpose |
|---|---|---|
| `GET` | `/api/auth/csrf` | Obtain a CSRF token |
| `POST` | `/api/auth/register` | Register a user |
| `POST` | `/api/auth/login` | Log in |
| `POST` | `/api/auth/logout` | Log out |
| `GET` | `/api/users/me` | Get the current user's profile |
| `GET` | `/api/requests` | List requests available to the current user |
| `POST` | `/api/requests` | Create a draft request |
| `GET` | `/api/requests/{id}` | Get a request |
| `POST` | `/api/requests/{id}/submit` | Submit a draft request |
| `POST` | `/api/requests/{id}/approve` | Approve a request |
| `POST` | `/api/requests/{id}/reject` | Reject a request |

See `approval-workflow-stage5-api/README.md` for the full endpoint list, access rules, and API testing instructions.

## Testing

Run tests from the individual Spring Boot project directory:

Windows:

```powershell
.\mvnw.cmd test
```

macOS/Linux:

```bash
./mvnw test
```

For the React frontend, run:

```bash
npm run build
```

## Project Structure

A typical Spring Boot project in this repository follows a layered structure:

```text
src/
├── main/
│   ├── java/
│   │   └── .../
│   │       ├── config/
│   │       ├── controller/
│   │       ├── dto/
│   │       ├── exception/
│   │       ├── model/
│   │       ├── repository/
│   │       └── service/
│   └── resources/
│       └── application.properties
└── test/
    └── java/
```

The React frontend is organized into application pages, reusable components, authentication context, API helpers, and hooks under `approval-workflow-react/src/`.

## Important Notes

- Run Maven commands from the folder that contains the relevant `pom.xml`.
- Run npm commands from `approval-workflow-react/`, where `package.json` is located.
- Start the backend before using the React frontend.
- MongoDB connection requirements vary by exercise; check that project's `application.properties` and documentation.
- Never upload `.env`, database passwords, JWT secrets, or other credentials to GitHub.
- The projects are learning exercises. Review configuration and security settings before using any application in a production environment.

## Author

Add your name and contact details here.

## License

No license file was included in this repository. Add a license if you intend to distribute or reuse the projects publicly.
