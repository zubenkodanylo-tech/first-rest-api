# First REST API

Exercise 16, Task 2

## About the Project

First REST API is an educational Spring Boot application for managing products. It exposes HTTP endpoints to create a product, retrieve one or all products, update a product, and delete it.

Product data is stored in an in-memory H2 database through Spring Data JPA. Swagger UI and the included request examples provide ways to try the API locally.

## Technologies Used

- Java 17 — the target JDK.
- Spring Boot 3.0.13 — application framework.
- Spring Web — HTTP layer.
- Spring Data JPA — data access.
- Hibernate — persistence.
- H2 Database — in-memory database.
- springdoc OpenAPI 2.0.0 — Swagger UI.
- Maven Wrapper — dependency management and builds.
- Spring Boot DevTools — development support.
- Spring Boot Starter Test — test dependencies.

## How to Run

Install JDK 17 and set JAVA_HOME to its installation directory. Open the project in IntelliJ IDEA or use the Maven Wrapper from the project directory. The first run needs an internet connection to download dependencies.

On Windows, run `.\mvnw.cmd spring-boot:run` in PowerShell. On macOS or Linux, run `./mvnw spring-boot:run`.

After startup, open [Swagger UI](http://localhost:8080/swagger-ui/index.html) to inspect and send requests, or open the [H2 Console](http://localhost:8080/console).

For the H2 Console, use JDBC URL `jdbc:h2:mem:testdb;DB_CLOSE_ON_EXIT=FALSE`, user `sa`, and an empty password. The database is in memory and its data is lost when the application stops.

## API Endpoints

| Method | Path | Purpose |
| --- | --- | --- |
| POST | /api/v1/products | Create a product |
| GET | /api/v1/products | List all products |
| GET | /api/v1/products/{id} | Find a product by ID |
| PUT | /api/v1/products/{id} | Update a product |
| DELETE | /api/v1/products/{id} | Delete a product |

POST and PUT accept a JSON body with a name field, for example `{"name": "Notebook"}`. Successful creation returns 201 Created; deletion returns 204 No Content.

Ready-to-run examples are available in [requests.http](requests.http). The screenshots below show requests in Postman and Swagger UI, along with the H2 table.

## Project Structure

The product package separates the HTTP controller and request/response objects from the domain, service, and repository layers. ProductRepository uses Spring Data JPA for database operations.

FirstRestApiApplication is the entry point. Database and console settings are in `src/main/resources/application.properties`, and the images are stored in `screenshots/`.

## Tests

Run the test suite from the project directory with `.\mvnw.cmd test` on Windows or `./mvnw test` on macOS and Linux.

## Screenshots

### Postman
These examples show product requests and responses in Postman.

#### Create a product
![Create a product in Postman](screenshots/postman-create.png)

#### List products
![List products in Postman](screenshots/postman-list.png)

#### Find a product
![Find a product in Postman](screenshots/postman-by-id.png)

#### Update a product
![Update a product in Postman](screenshots/postman-update.png)

#### Delete a product
![Delete a product in Postman](screenshots/postman-delete.png)

### Swagger UI
The product API exposes create, list, find, update and delete operations.
![Swagger API overview](screenshots/swagger-overview.png)
#### Create a product

![Create product](screenshots/swagger-create.png)
#### List products
![List products](screenshots/swagger-list.png)
#### Find a product
![Product by ID](screenshots/swagger-by-id.png)
#### Update a product
![Update product](screenshots/swagger-update.png)
#### Delete a product
![Delete product](screenshots/swagger-delete.png)

### H2 Console

![Products in H2](screenshots/h2-products.png)


## JpaRepository

Spring Data JPA implements the repository methods at runtime, so ProductRepository can use save, findById, findAll and deleteById without writing them manually.

## Learning Outcomes

- Build CRUD endpoints with Spring Boot.
- Separate code into controller, service, and repository layers.
- Use request and response objects to transfer product data.
- Store and retrieve products with Spring Data JPA and H2.
- Inspect database records in the H2 Console.
- Try API requests and check responses in Postman and Swagger UI.
- Run automated tests with Maven and Spring Boot Test.

## Author

**Zubenko Danylo**

- Student ID: 77530
- Course: Java Programming
- Assignment: Task 2