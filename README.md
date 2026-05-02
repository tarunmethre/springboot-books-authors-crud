# Spring Boot Books Authors CRUD

This is a simple Spring Boot application for managing books and authors using JPA, H2 database, and JSP views.

## Features

- List all books with their authors
- Add a new book
- Update an existing book
- Delete a book

Authors are preloaded via `data.sql`.

## Running the Application

1. Ensure you have Java 11+ and Maven installed.
2. Navigate to the project directory.
3. Run `mvn spring-boot:run`
4. Open your browser and go to `http://localhost:8080`

## H2 Console

The H2 database console is enabled. Access it at `http://localhost:8080/h2-console` with JDBC URL `jdbc:h2:mem:testdb`, username `sa`, and no password.

## Project Structure

- `src/main/java/com/example/demo`: Java source code
  - `controller`: MVC controllers
  - `service`: Business logic services
  - `repository`: JPA repositories
  - `entity`: JPA entities
- `src/main/resources`: Configuration and data
- `src/main/webapp/WEB-INF/views`: JSP view templates# tarunmethre-springboot-books-authors-crud
