# 🛒 E-Commerce Backend System

### A RESTful E-Commerce Application Built with Java & Spring Boot




\


---

## 📌 Overview

**E-Commerce Backend System** is a backend application developed using Java and Spring Boot, designed to provide the core functionality required for an online shopping platform.

The project focuses on building RESTful APIs, implementing business logic, managing relational data through Spring Data JPA, and developing a structured backend architecture.

The application is being developed incrementally, starting with user and category management, with additional e-commerce functionalities planned for future iterations.

This project also serves as a practical application of backend engineering concepts, including REST API development, persistence, validation, exception handling, and database relationships.

## 🎯 Project Objectives

- Build a structured and maintainable backend application.
- Develop RESTful APIs using Spring Web.
- Implement database operations using Spring Data JPA and Hibernate.
- Understand entity relationships and relational database design.
- Implement input validation and centralized exception handling.
- Develop authentication, authorization, cart and order management in future iterations.

## 🛠️ Technology Stack

| Technology         | Purpose                         |
| ------------------ | ------------------------------- |
| Java 21            | Core programming language       |
| Spring Boot 4.2.0  | Backend application framework   |
| Spring Web MVC     | REST API development            |
| Spring Data JPA    | Database persistence            |
| Hibernate          | ORM implementation              |
| H2 Database        | In-memory database              |
| Lombok             | Boilerplate code reduction      |
| Jakarta Validation | Request and entity validation   |
| Maven              | Dependency and build management |

## 🏗️ Application Architecture

The project follows a layered backend architecture to separate API handling, business logic, data persistence and domain models.

```text
Client / API Consumer
         |
         v
   Controller Layer
         |
         v
    Service Layer
         |
         v
  Repository Layer
         |
         v
    H2 Database
```

### Layer Responsibilities

| Layer      | Responsibility                               |
| ---------- | -------------------------------------------- |
| Controller | Handles HTTP requests and API responses      |
| Service    | Contains application and business logic      |
| Repository | Performs database operations                 |
| Entity     | Represents persistent domain objects         |
| DTO        | Defines request and response data structures |
| Exception  | Handles application-specific errors          |

## ✨ Implemented Features

### 1. User Management

The User module provides the initial functionality for managing user records.

- Retrieve all users.
- Retrieve a user by ID.
- Create a new user.
- Update existing user information.
- Persist user information using Spring Data JPA.
- Associate a user with an address through a one-to-one relationship.

### 2. Category Management

The Category module provides APIs for managing product categories.

- Retrieve all categories.
- Create a new category.
- Update an existing category.
- Delete a category by ID.
- Validate category names.
- Prevent duplicate category names.
- Handle missing category records.

### 3. Database Integration

- H2 in-memory database integration.
- Entity mapping using Jakarta Persistence.
- Automatic primary key generation.
- Hibernate-based schema management.
- One-to-one relationship between User and Address.

### 4. Exception Handling and Validation

- Custom application exceptions.
- Resource-not-found exception handling.
- Global exception handler.
- Request validation using Jakarta Validation.
- Category input validation.

## 🔌 REST API Documentation

Base URL:

```text
http://localhost:8080
```

### User APIs

| HTTP Method | Endpoint          | Description             |
| ----------- | ----------------- | ----------------------- |
| GET         | `/api/users`      | Retrieve all users      |
| GET         | `/api/users/{id}` | Retrieve user by ID     |
| POST        | `/api/users`      | Create a user           |
| PUT         | `/api/users/{id}` | Update user information |

### Category APIs

| HTTP Method | Endpoint                              | Description             |
| ----------- | ------------------------------------- | ----------------------- |
| GET         | `/api/public/categories`              | Retrieve all categories |
| POST        | `/api/public/categories`              | Create a category       |
| PUT         | `/api/public/categories/{categoryId}` | Update a category       |
| DELETE      | `/api/admin/categories/{categoryId}`  | Delete a category       |

**Note:** The `/public` and `/admin` segments currently form part of the endpoint paths. They do not yet represent enforced security permissions.

## 📂 Project Structure

```text
ECommerce_Project/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/learning/ecommerce/
│   │   │       │
│   │   │       ├── controllers/
│   │   │       │   ├── UserController.java
│   │   │       │   └── CategoryController.java
│   │   │       │
│   │   │       ├── dto/
│   │   │       │   ├── AddressDTO.java
│   │   │       │   ├── UserRequest.java
│   │   │       │   └── UserResponse.java
│   │   │       │
│   │   │       ├── entities/
│   │   │       │   ├── User.java
│   │   │       │   ├── Address.java
│   │   │       │   ├── Category.java
│   │   │       │   └── UserRole.java
│   │   │       │
│   │   │       ├── exception/
│   │   │       │   ├── APIException.java
│   │   │       │   ├── ResourceNotFoundException.java
│   │   │       │   └── MyGlobalExceptionHandler.java
│   │   │       │
│   │   │       ├── repo/
│   │   │       │   ├── UserRepo.java
│   │   │       │   └── CategoryRepository.java
│   │   │       │
│   │   │       ├── service/
│   │   │       │   ├── UserService.java
│   │   │       │   ├── CategoryService.java
│   │   │       │   └── CategoryServiceImpl.java
│   │   │       │
│   │   │       └── EcommerceApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md


Note : Will be updated as the project evolves
```

## ⚙️ Getting Started

Follow these instructions to run the application locally.

### Prerequisites

Make sure you have installed:

- Java Development Kit (JDK) 21
- Git
- Maven (optional, as the project includes Maven Wrapper)
- An IDE such as IntelliJ IDEA, Eclipse or VS Code

### 1. Clone the Repository

```bash
git clone https://github.com/kishore2507ms/ECommerce_Project.git
```

### 2. Navigate to the Project Directory

```bash
cd ECommerce_Project
```

### 3. Run the Application

**Linux / macOS:**

```bash
./mvnw spring-boot:run
```

**Windows:**

```bash
mvnw.cmd spring-boot:run
```

### 4. Access the Application

Once the application starts successfully:

```text
http://localhost:8080
```

### 5. Access the H2 Database Console

The project uses an in-memory H2 database.

Open:

```text
http://localhost:8080/h2-console
```

Database configuration:

| Property     | Value                |
| ------------ | -------------------- |
| JDBC URL     | `jdbc:h2:mem:testdb` |
| Username     | `sa`                 |
| Password     | `password`           |
| Driver Class | `org.h2.Driver`      |

**Note:** The H2 in-memory database is temporary. Data is not retained after the application shuts down.

## 🗺️ Development Roadmap

The following features are planned as the project evolves.

- [x] Initial Spring Boot application setup
- [x] User management APIs
- [x] Category management APIs
- [x] Spring Data JPA integration
- [x] User and Address entity relationship
- [x] Custom exception handling
- [x] Category validation
- [ ] Product management APIs
- [ ] Product and Category relationships
- [ ] DTO-based request and response handling
- [ ] Change the H2 database into Mysql&#x20;
- [ ] Spring Security integration
- [ ] User authentication and authorization
- [ ] Shopping cart functionality
- [ ] Order management
- [ ] Inventory management
- [ ] Payment integration / payment simulation
- [ ] Unit and integration testing
- [ ] Docker containerization
- [ ] Application deployment

*The roadmap will be updated as new functionality is implemented.*

## 🧠 Key Learning Outcomes

Through this project, I aim to strengthen my understanding of:

- RESTful API design and HTTP methods.
- Layered architecture and separation of concerns.
- Object-relational mapping using Hibernate.
- Spring Data JPA repository operations.
- Entity relationships and database design.
- Input validation and exception handling.
- Authentication and authorization.
- Real-world backend application development.

## 🚀 Future Scope

The long-term objective is to evolve this application into a more complete e-commerce backend with secure user access, product discovery, shopping cart operations, order processing, inventory management and payment workflows.

Additional improvements will focus on API testing, performance, maintainability, deployment and production-oriented backend practices.

## 👨‍💻 Author

**Kishore M S**

Aspiring Java Backend Developer | Computer Science & Engineering (AI & ML)

- GitHub: [@kishore2507ms](https://github.com/kishore2507ms)
- LinkedIn: [Connect with me](https://www.linkedin.com/in/kishore-m-s-2b71923a5/)

---

⭐ If you find this project useful or interesting, consider giving the repository a star.

**This project is continuously evolving as I learn and implement new backend engineering concepts.**

