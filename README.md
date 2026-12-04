# Spring Boot Student REST API

A small Spring Boot REST API that returns a predefined list of students. It provides endpoints to retrieve the full list or look up a student by their zero-based position in the list. Student data is initialized in memory when the application starts; this project does not use a database or provide create, update, or delete operations.

## Features

- List the in-memory student collection
- Retrieve a student by zero-based index
- Return structured error details when a student index is not found

## Technology stack

- Java 25
- Spring Boot 4.1.1
- Spring Web MVC
- Maven Wrapper

## Requirements

- Java 25

No database configuration is present in the project.

## Run locally

From the repository root, start the application with the Maven Wrapper:

### macOS / Linux

```bash
./mvnw spring-boot:run
```

### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

The application uses Spring Boot's default HTTP port, 8080; no custom port is configured.

## API

The endpoints use the `/api` base path and return JSON.

| Method | Path | Description |
| --- | --- | --- |
| `GET` | `/api/students` | Return all students |
| `GET` | `/api/students/{studentId}` | Return the student at the specified zero-based list index |

The list is recreated on startup with four entries defined in `StudentRestController`. The `studentId` path value is an index, not a persistent database identifier. Valid indices range from `0` through `3` for the current initial list.

### Example response

`GET /api/students/0`

```json
{
  "firstName": "Emad",
  "lastName": "Mahgoub"
}
```

### Not-found response

An index outside the list bounds raises `StudentNotFoundException` and is handled as HTTP 404. The response body includes `status`, `message`, and `timeStamp` fields, for example:

```json
{
  "status": 404,
  "message": "Student id not found - 99",
  "timeStamp": 1730000000000
}
```

The timestamp value is generated at request time and will vary. The project also defines a catch-all exception handler; its response body sets `status` to 400 while the HTTP response status is 502.

## Project structure

```text
src/
├── main/
│   ├── java/com/luv2code/demo/
│   │   ├── entity/   # Student data class
│   │   └── rest/     # Student endpoints and error handling
│   └── resources/
│       └── application.properties
└── test/             # Spring Boot application test source
```

## Build

```bash
./mvnw package
```

On Windows, run `.\mvnw.cmd package` in PowerShell.
