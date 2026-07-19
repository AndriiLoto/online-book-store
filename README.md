# Online Book Store

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-6DB33F?logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-JWT-6DB33F?logo=springsecurity&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring%20Data%20JPA-Hibernate-59666C?logo=hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.4-4479A1?logo=mysql&logoColor=white)
![Liquibase](https://img.shields.io/badge/Liquibase-Migrations-2962FF?logo=liquibase&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-85EA2D?logo=swagger&logoColor=black)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?logo=docker&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit-Tests-25A162?logo=junit5&logoColor=white)

Online Book Store is an educational pet project developed with Spring Boot to demonstrate the implementation of a modern RESTful backend for an online bookstore. The application supports book and category management, user authentication with JWT, shopping cart functionality, and order processing. It was created to gain hands-on experience with Spring Boot, Spring Security, JPA/Hibernate, Liquibase, Docker, and other technologies commonly used in enterprise Java applications.

## 🖼️ Visuals

### 🗄️ Database Diagram
![Database diagram](docs/images/database-diagram.png)

### 🔄 API Flow / Screenshots

#### Swagger UI

![Swagger UI](docs/images/swagger.png)

#### Postman Collection

![Postman Collection](docs/images/postman.png)

#### API FLOW
![API FLOW](docs/images/api-flow.png)

## 🛠️ Technologies

- Java 17
- Spring Boot 4
- Spring Web
- Spring Security
- JWT authentication
- Spring Data JPA
- Hibernate
- MySQL 8.4
- Liquibase database migrations
- MapStruct
- Lombok
- Bean Validation
- Swagger / OpenAPI via Springdoc
- Docker and Docker Compose
- Maven
- JUnit, Spring Security Test, H2, and Testcontainers
- Checkstyle

## ✨ Features

- User registration and login with JWT-based authentication
- Role-based authorization for user and admin actions
- Book catalog management
- Category management
- Search books by supported search parameters
- Shopping cart management for authenticated users
- Order placement from cart items
- Order history and order item lookup
- Admin order status updates
- Liquibase-managed database schema
- Swagger UI for API exploration

## 🎮 Controller Overview

### 🔐 Authentication Controller

Base path: `/auth`

| Method | Endpoint | Description | Access |
| --- | --- | --- | --- |
| `POST` | `/auth/registration` | Register a new user | Public |
| `POST` | `/auth/login` | Authenticate a user and return a JWT token | Public |

### 📚 Book Controller

Base path: `/books`

| Method | Endpoint | Description | Access |
| --- | --- | --- | --- |
| `GET` | `/books` | Get paginated books | Authenticated |
| `GET` | `/books/{id}` | Get a book by id | Authenticated |
| `GET` | `/books/search` | Search books by supported parameters | Authenticated |
| `GET` | `/books/without-categories` | Get paginated books without category ids | Authenticated |
| `GET` | `/books/{id}/without-categories` | Get one book without category ids | Authenticated |
| `POST` | `/books` | Create a new book | Admin |
| `PUT` | `/books/{id}` | Update a book | Admin |
| `DELETE` | `/books/{id}` | Delete a book | Admin |

### 🏷️ Category Controller

Base path: `/categories`

| Method | Endpoint | Description | Access |
| --- | --- | --- | --- |
| `GET` | `/categories` | Get paginated categories | Authenticated |
| `GET` | `/categories/{id}` | Get a category by id | Authenticated |
| `GET` | `/categories/{id}/books` | Get books assigned to a category | Authenticated |
| `POST` | `/categories` | Create a new category | Admin |
| `PUT` | `/categories/{id}` | Update a category | Admin |
| `DELETE` | `/categories/{id}` | Delete a category | Admin |

### 🛒 Shopping Cart Controller

Base path: `/cart`

| Method | Endpoint | Description | Access |
| --- | --- | --- | --- |
| `GET` | `/cart` | Get the authenticated user's shopping cart | Authenticated |
| `POST` | `/cart` | Add a book item to the shopping cart | Authenticated |
| `PUT` | `/cart/items/{cartItemId}` | Update a cart item's quantity | Authenticated |
| `DELETE` | `/cart/items/{cartItemId}` | Remove an item from the cart | Authenticated |

### 📦 Order Controller

Base path: `/orders`

| Method | Endpoint | Description | Access |
| --- | --- | --- | --- |
| `POST` | `/orders` | Place a new order for the authenticated user | Authenticated |
| `GET` | `/orders` | Get the authenticated user's orders | Authenticated |
| `GET` | `/orders/{orderId}/items` | Get items from a specific order | Authenticated |
| `GET` | `/orders/{orderId}/items/{itemId}` | Get one order item | Authenticated |
| `PATCH` | `/orders/{orderId}` | Update order status | Admin |

## 🚀 Getting Started

### ✅ Prerequisites

Install the following tools:

- Java 17+
- Docker Desktop
- Maven, or use the included Maven wrapper

### 📥 Clone the Repository

Clone the project from GitHub:

```bash
git clone https://github.com/<your-username>/<your-repository-name>.git
```

Or with SSH:

```bash
git clone git@github.com:<your-username>/<your-repository-name>.git
```

Move into the project directory:

```bash
cd <your-repository-name>
```

### ⚙️ Environment Variables

Create a `.env` file in the project root. You can copy the template:

```bash
cp .env.template .env
```

For Windows PowerShell:

```powershell
Copy-Item .env.template .env
```

Default values from `.env.template`:

```env
MYSQLDB_USER=root
MYSQLDB_USERNAME=root
MYSQLDB_PASSWORD=change-me
MYSQLDB_ROOT_PASSWORD=change-me
MYSQLDB_DATABASE=book_store
MYSQLDB_LOCAL_PORT=3307
MYSQLDB_DOCKER_PORT=3306

SPRING_LOCAL_PORT=8080
SPRING_DOCKER_PORT=8080
DEBUG_PORT=5005
```

## ▶️ Run the Project

### 🐳 Option 1: Run with Docker Compose

Build the application first:

```bash
./mvnw clean package
```

On Windows PowerShell:

```powershell
.\mvnw.cmd clean package
```

Start MySQL and the application:

```bash
docker compose up --build
```

The API will be available at:

```text
http://localhost:8080
```

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

### 💻 Option 2: Run Locally with MySQL in Docker

Start only the MySQL service:

```bash
docker compose up mysqldb
```

Run the application:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

## 🔑 Authentication

Public endpoints are available under `/auth/**`. All other endpoints require authentication.

1. Register a user with `POST /auth/registration`.
2. Log in with `POST /auth/login`.
3. Copy the returned token.
4. Send authenticated requests with this header:

```http
Authorization: Bearer <your-jwt-token>
```

An admin user is inserted by Liquibase during startup. Use it only for local development and testing, and change seeded credentials before deploying a real system.

## 📖 API Documentation

After the application starts, open Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

OpenAPI JSON is available at:

```text
http://localhost:8080/v3/api-docs
```

## 🗃️ Database

The application uses MySQL and Liquibase. Database changes are stored in:

```text
src/main/resources/db/changelog
```

Liquibase creates tables for:

- Users and roles
- Books
- Categories
- Book-category relations
- Shopping carts and cart items
- Orders and order items

## 🧪 Testing

Run all tests:

```bash
./mvnw test
```

On Windows PowerShell:

```powershell
.\mvnw.cmd test
```

The test setup includes controller, service, and repository tests, with Testcontainers support for MySQL integration testing.

## 📬 Postman Collection

A ready-to-import Postman collection is available here:

- [Download Postman Collection](docs/postman/BookStoreAPI.postman_collection.json)

### Import into Postman

1. Open Postman.
2. Click **Import**.
3. Select the collection JSON file.
4. Start the application at `http://localhost:8080`.
5. Run the registration and login requests.
6. The JWT token will be saved automatically after login.

After importing the collection into Postman, create an environment with:

```text
baseUrl=http://localhost:8080
token=<JWT token from /auth/login>
```

Use `{{baseUrl}}` in request URLs and `Bearer {{token}}` in the Authorization tab.

## 🧩 Challenges and Solutions

- Authentication and authorization: JWT authentication is combined with Spring Security method-level checks to separate public, authenticated, and admin-only operations.
- Database consistency: Liquibase migrations keep schema creation and seed data repeatable across local, Docker, and test environments.
- DTO mapping: MapStruct reduces repetitive conversion code between entities and API DTOs.
- Search flexibility: Specification-based repositories support extensible book search logic without hardcoding query combinations.
- Testing persistence behavior: Testcontainers allow repository behavior to be tested against a real MySQL-compatible environment.

## 📁 Project Structure

```text
src/main/java/online/book/store/bookstore
|-- config
|-- controller
|-- dto
|-- exception
|-- mapper
|-- model
|-- repository
|-- security
|-- service
`-- validation
```

## 👤 Author

- **Name:** Andrii Lotoshynskyi
- 🐙 **GitHub:** [AndriiLoto](https://github.com/AndriiLoto)
- 💼 **LinkedIn:** [Andrii Lotoshynskyi](https://www.linkedin.com/in/andrii-lotoshinskyi-a91196215/)
- 📧 **Email:** wetwettew@gmail.com
