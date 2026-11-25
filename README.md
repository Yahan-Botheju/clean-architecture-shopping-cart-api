# Shopping Cart REST API

A backend REST API for managing products and shopping carts, built with **Java, Spring Boot, PostgreSQL, and Clean Architecture** principles.

The project focuses on maintaining a clear separation of concerns, enforcing business rules within the domain layer, and keeping infrastructure and web concerns independent of the core business logic.

---

## 🚀 Features

### 1. Product Management

- Create new products.
- Retrieve product details by ID.
- Update existing product information.
- Change product availability status (Active / Inactive).
- Validate product names, descriptions, prices, and currencies.
- Prevent products with invalid prices from being created.

### 2. Shopping Cart Management

- Create shopping carts with a specified currency.
- Retrieve cart details using the cart ID.
- Add products to an existing cart.
- Update the quantity of individual cart items.
- Remove individual products from a cart.
- Clear all items from a shopping cart.
- Automatically calculate item subtotals.
- Automatically calculate the total cart amount.

### 3. Business Rules

- A cart cannot contain products with different currencies.
- Unavailable products cannot be added to a cart.
- Duplicate products are handled by increasing their existing quantity.
- The maximum allowed total item quantity per cart is 100.
- Cart item quantities must be greater than zero.
- Product prices must be greater than zero.
- Product status changes are validated against the current status.

### 4. Error Handling & Validation

- Request validation using Jakarta Bean Validation.
- Centralized exception handling using `@RestControllerAdvice`.
- Custom exceptions for cart and product operations.
- Consistent error response structure.
- Domain validation errors mapped to HTTP 400 responses.

---

## 🏗️ Architecture

This project follows **Clean Architecture** to separate business logic from external frameworks, database operations, and HTTP-related concerns.

### Architecture Overview

```mermaid
flowchart TD
    WEB["Web Layer"]
    APP["Application Layer"]
    DOMAIN["Domain Layer"]
    INFRA["Infrastructure Layer"]

    WEB -->|"Commands / Results"| APP
    APP -->|"Business Rules"| DOMAIN
    INFRA -->|"Implements Repository Interfaces"| DOMAIN

    WEB --- DTO["Request DTOs / Response DTOs"]
    WEB --- MAPPER["Web Mappers"]
    APP --- UC["Use Cases"]
    APP --- RECORDS["Commands / Results"]
    DOMAIN --- MODELS["Domain Models"]
    DOMAIN --- REPO["Repository Interfaces"]
    INFRA --- PERSIST["JPA / Persistence"]
    INFRA --- PM["Persistence Mapper"]
```

### Layer Responsibilities

| Layer | Responsibility |
|---|---|
| Web | Handles HTTP requests, responses, DTOs, and request validation. |
| Application | Coordinates application-specific business operations through use cases. |
| Domain | Contains core business models, business rules, and repository interfaces. |
| Infrastructure | Implements repository interfaces and handles database persistence. |

### Dependency Direction

The architecture follows the Dependency Inversion Principle.

- The Application layer depends on Domain abstractions.
- The Infrastructure layer implements Domain repository interfaces.
- The Web layer communicates with Application through use case interfaces.
- The Domain layer does not depend on Spring MVC, JPA, or database implementations.

### Request Flow

```text
HTTP Request
     |
     v
Controller
     |
     v
Web Mapper
     |
     v
Command Record
     |
     v
Use Case Interface
     |
     v
Use Case Implementation
     |
     v
Domain Model
     |
     v
Repository Interface
     |
     v
Infrastructure Repository
     |
     v
JPA Repository
     |
     v
PostgreSQL
```

The response follows the reverse direction through Application Result records and Web Mappers.

---

## 📂 Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── lk/
│   │       └── clean/
│   │           └── architecture/
│   │               └── cart/
│   │                   └── api/
│   │
│   │                       ├── _domain/
│   │                       │   ├── models/
│   │                       │   │   ├── Cart.java
│   │                       │   │   ├── CartItem.java
│   │                       │   │   ├── CartItemSnapshot.java
│   │                       │   │   ├── Money.java
│   │                       │   │   └── Product.java
│   │                       │   │
│   │                       │   └── repositories/
│   │                       │       ├── CartRepository.java
│   │                       │       └── ProductRepository.java
│   │                       │
│   │                       ├── application/
│   │                       │   ├── exception/
│   │                       │   ├── records/
│   │                       │   │   ├── cart/
│   │                       │   │   │   ├── commands/
│   │                       │   │   │   └── results/
│   │                       │   │   ├── product/
│   │                       │   │   │   ├── commands/
│   │                       │   │   │   └── results/
│   │                       │   │   └── separation_results/
│   │                       │   │
│   │                       │   └── usecase/
│   │                       │       ├── cart/
│   │                       │       └── product/
│   │                       │
│   │                       ├── infrastructure/
│   │                       │   └── persistence/
│   │                       │       ├── configs/
│   │                       │       ├── entities/
│   │                       │       ├── jpa/
│   │                       │       ├── persistenceMappers/
│   │                       │       ├── CartRepositoryImpl.java
│   │                       │       └── ProductRepositoryImpl.java
│   │                       │
│   │                       └── web/
│   │                           ├── DTOs/
│   │                           │   ├── cart/
│   │                           │   └── product/
│   │                           ├── controllers/
│   │                           ├── exception/
│   │                           └── webMappers/
│   │                               ├── cart/
│   │                               └── product/
│   │
│   └── resources/
│       ├── application.properties
│       └── example-application.properties
│
└── test/
    └── java/
        └── lk/
            └── clean/
                └── architecture/
                    └── cart/
                        └── api/
                            ├── application/
                            ├── domain/
                            ├── infrastructure/
                            └── web/
```

---

## 🛠️ Technologies Used

| Technology | Version | Purpose |
|---|---|---|
| Java | 17 | Primary programming language |
| Spring Boot | 4.1.1 | Backend application framework |
| Gradle | - | Build automation and dependency management |
| Spring Data JPA | Spring Boot managed | ORM-based persistence |
| Spring Data JDBC | Spring Boot managed | JDBC data access |
| PostgreSQL | - | Relational database |
| Hibernate | Spring Boot managed | ORM implementation |
| MapStruct | 1.6.3 | Compile-time object mapping |
| Lombok | Spring Boot managed | Reducing boilerplate code |
| Jakarta Bean Validation | Spring Boot managed | Request validation |
| Springdoc OpenAPI | 3.1.0 | API documentation |
| Spring REST Docs | Spring Boot managed | API documentation generation |
| JUnit | Spring Boot managed | Automated testing |
| Asciidoctor | 4.0.5 | Documentation generation |

---

## 📚 API Documentation

The project includes Springdoc OpenAPI and Spring REST Docs dependencies for API documentation.

After starting the application, the Swagger UI can be accessed at:

```text
http://localhost:5000/swagger-ui/index.html
```

OpenAPI specification:

```text
http://localhost:5000/v3/api-docs
```

---

### Product Management

| Method | Endpoint | Description | Response |
|---|---|---|---|
| POST | `/products/create` | Create a product | 201 Created |
| GET | `/products/{productId}` | Retrieve product by ID | 302 Found* |
| PUT | `/products/{productId}` | Update product | 200 OK |
| POST | `/products/{productId}/product-status` | Change product availability | 200 OK |

*The current controller implementation returns HTTP 302 for product retrieval.*

#### Create Product

`POST /api/v1/products/create`

Request:

```json
{
  "productName": "Wireless Mouse",
  "productDescription": "Wireless optical mouse",
  "productPrice": {
    "amount": 25.50,
    "currency": "USD"
  }
}
```

#### Update Product

`PUT /api/v1/products/{productId}`

Request:

```json
{
  "productName": "Gaming Mouse",
  "productDescription": "RGB wireless gaming mouse",
  "productPrice": {
    "amount": 45.00,
    "currency": "USD"
  }
}
```

#### Change Product Status

`POST /api/v1/products/{productId}/product-status`

Request:

```json
{
  "productStatus": false
}
```

---

### Shopping Cart Management

| Method | Endpoint | Description | Response |
|---|---|---|---|
| POST | `/carts` | Create a shopping cart | 201 Created |
| GET | `/carts/{cartId}` | Retrieve cart details | 200 OK |
| POST | `/carts/{cartId}/items` | Add a product to cart | 200 OK |
| PATCH | `/carts/{cartId}/items/{productId}` | Update item quantity | 200 OK |
| DELETE | `/carts/{cartId}/items/{productId}` | Remove an individual item | 200 OK |
| DELETE | `/carts/{cartId}/items` | Clear all cart items | 200 OK |

#### Create Cart

`POST /api/v1/carts`

Request:

```json
{
  "currency": "USD"
}
```

#### Add Item to Cart

`POST /api/v1/carts/{cartId}/items`

Request:

```json
{
  "productId": "PRODUCT-UUID",
  "quantity": 2
}
```

#### Update Cart Item Quantity

`PATCH /api/v1/carts/{cartId}/items/{productId}`

Request:

```json
{
  "quantity": 5
}
```

#### Remove Item from Cart

`DELETE /api/v1/carts/{cartId}/items/{productId}`

#### Clear Cart

`DELETE /api/v1/carts/{cartId}/items`

---

## 💰 Money Handling

The project uses a dedicated `Money` domain model to represent monetary values.

A monetary value consists of:

- Amount (`BigDecimal`)
- Currency (`String`)

This approach provides better control over monetary calculations and avoids using floating-point arithmetic for product prices and cart totals.

The cart calculates:

- Individual item subtotals.
- Overall cart totals.
- Currency consistency between the cart and its products.

---

## 🧪 Testing

The project includes automated tests organized around different architectural responsibilities.

### Test Categories

| Category | Testing Focus |
|---|---|
| Domain Tests | Business rules and domain model behavior |
| Application Tests | Use case execution and business workflows |
| Infrastructure Tests | Repository implementations and persistence mapping |
| Web Tests | Controller behavior and HTTP responses |
| Mapper Tests | Request, response, and data transformation |

The source includes tests for product management, cart management, domain models, repository implementations, controllers, and mappers.

---

## ⚙️ Configuration

### Prerequisites

- Java Development Kit (JDK)
- PostgreSQL
- A Java build tool (Maven or Gradle, according to the project build configuration)

### 1. Create PostgreSQL Database

Create a database for the application:

```sql
CREATE DATABASE cart_db;
```

### 2. Configure Database Connection

Update `src/main/resources/application.properties`:

```properties
spring.application.name=cart
server.port=5000

spring.datasource.url=jdbc:postgresql://localhost:5432/cart_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_DATABASE_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.properties.hibernate.format_sql=true
```

**Important:** Never commit real database credentials or sensitive configuration values to GitHub.

Use environment variables or an appropriate external configuration mechanism for production environments.

### 3. Run the Application

Run the application using the build tool configured in the project.

The API will be available at:

```text
http://localhost:5000
```

---

## 🎯 Project Goals

This project was developed to practice and demonstrate:

- Clean Architecture principles.
- Dependency Inversion Principle.
- Domain-Driven Design concepts.
- Separation of concerns.
- Repository abstraction.
- Use Case pattern.
- Command and Result records.
- DTO and Mapper patterns.
- Object-oriented programming.
- Business rule enforcement.
- REST API development.
- Unit testing and architectural separation.

---

## 👨‍💻 Author

**Yahan Ravinga**

Programming Enthusiast | Backend Developer

Interested in Software Architecture, Clean Code, and Scalable Backend Applications.

---

⭐ If you find this project useful, feel free to explore the source code and share your feedback.

