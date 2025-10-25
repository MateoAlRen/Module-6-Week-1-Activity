# League of Legends Thematic API

This project is a RESTful API built with **Spring Boot** that provides CRUD functionality for League of Legends-related themes. It allows developers to manage thematic data such as champions, abilities, and lore connections.

## Features

- REST architecture with CRUD operations
- Spring Boot and Spring Web dependencies
- MySQL database connection
- JPA (Java Persistence API) for entity management
- Data validation and exception handling

## Endpoints

### Base URL
```
http://localhost:8080/api/themes
```

### Endpoints Overview

| Method | Endpoint             | Description                        |
|---------|----------------------|------------------------------------|
| GET     | /api/themes          | Get all available themes           |
| GET     | /api/themes/{id}     | Get a single theme by ID           |
| POST    | /api/themes          | Add a new theme                    |
| PUT     | /api/themes/{id}     | Update an existing theme           |
| DELETE  | /api/themes/{id}     | Delete a theme by ID               |

### Example JSON Object

```json
{
  "name": "Void",
  "description": "A dark dimension of consuming chaos",
  "champions": ["Kassadin", "Kai'Sa", "Vel'Koz"]
}
```

## How to Test Using Postman

1. Open **Postman** and create a new request.
2. Set the method and URL based on the endpoint you wish to test.
3. For **POST** and **PUT** requests:
   - Go to the **Body** tab.
   - Select **raw** and choose **JSON**.
   - Paste a valid JSON object (like the example above).
4. Click **Send** and verify the server’s response.

Example `POST` request to add a theme:
```
POST http://localhost:8080/api/themes
```

Example `GET` request to retrieve all themes:
```
GET http://localhost:8080/api/themes
```

## Technologies Used

- Java 17+
- Spring Boot 3.x
- Spring Data JPA
- MySQL
- Maven

## Project Structure

```
src/main/java/com/example/lolthemes/
│
├── controller/
│   └── ThemeController.java
│
├── entity/
│   └── Theme.java
│
├── repository/
│   └── ThemeRepository.java
│
└── service/
    └── ThemeService.java
```

## How to Run the Project

1. Clone the repository.
2. Configure your MySQL credentials in `application.properties`.
3. Run the project using your IDE or with the command:

```
mvn spring-boot:run
```

4. The API will start at `http://localhost:8080`.

## Author

Developed by **Mateo**, as part of a Spring Boot practice project themed around **League of Legends**.
