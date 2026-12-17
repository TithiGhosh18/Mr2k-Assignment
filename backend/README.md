# Employee Management API

REST API for managing employees, built with Java 17, Spring Boot, Spring Data JPA, and MySQL.

## Requirements

- JDK 17
- MySQL

## Configure and run

Set these environment variables in the terminal before starting the application. Keep the values private and do not add them to the project files.

```powershell
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "your-mysql-password"
$env:ADMIN_PASSWORD = "choose-an-admin-password"
$env:USER_PASSWORD = "choose-a-user-password"
$env:JWT_SECRET = "use-a-random-secret-at-least-32-characters-long"
```

The database URL defaults to `jdbc:mysql://localhost:3306/employee_management?createDatabaseIfNotExist=true`. Set `DB_URL` to override it.

Run the application:

```powershell
.\mvnw.cmd spring-boot:run
```

## Authentication and roles

Request a token from `POST /api/auth/token` with a configured username and password:

```json
{
  "username": "admin",
  "password": "your-admin-password"
}
```

Use the returned access token as `Authorization: Bearer <token>`. Admin users can create, update, and delete employees. Admin and regular users can read employee data.

## Employee endpoints

- `POST /api/employees` — create an employee
- `GET /api/employees` — list employees; supports `page`, `size`, `sort`, and optional `status`
- `GET /api/employees/{id}` — get an employee
- `PUT /api/employees/{id}` — update an employee
- `DELETE /api/employees/{id}` — soft-delete an employee
- `GET /api/employees/search?name=...&department=...` — search employees
- `GET /api/employees/department/{department}` — filter by department

Pagination starts at page `0`; page size is capped at `100`. For example: `/api/employees?page=0&size=10&sort=name,asc`.

Swagger UI is available at `/swagger-ui/index.html` while the application is running.

## Tests

Run unit tests with:

```powershell
.\mvnw.cmd test
```
