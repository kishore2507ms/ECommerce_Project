# E-Commerce Backend API

A Java and Spring Boot REST API for an online shopping platform. The project brings together catalog management, user accounts, JWT-based authentication, shopping carts, addresses, and order placement in a layered backend.

## Highlights

- **Authentication:** Sign up and sign in with a JWT delivered in an HTTP cookie; BCrypt password hashing; sign out by clearing the cookie.
- **Roles:** User, seller, and admin roles are modeled and included in authenticated user details. The current route configuration requires authentication for most API routes but does **not** enforce role-based access on `/admin` paths.
- **Product catalog:** Paginated product and category listings, category filtering, keyword search, product CRUD operations, and image upload.
- **Shopping flow:** Cart operations, address management, and order placement with payment details.
- **Backend foundations:** Spring MVC, Spring Data JPA/Hibernate, DTOs, Jakarta Validation, and centralized handling for application and validation errors.

## Technology

| Area | Stack |
| --- | --- |
| Language | Java 21 |
| Framework | Spring Boot 4.2.0 |
| API | Spring MVC |
| Persistence | Spring Data JPA, Hibernate, H2 (in-memory) |
| Security | Spring Security, JWT (JJWT), BCrypt |
| Validation | Jakarta Validation |
| Build | Maven / Maven Wrapper |

## Architecture

```text
HTTP client
    -> Controllers (REST endpoints)
    -> Services (business operations)
    -> Repositories (Spring Data JPA)
    -> Entities (relational model)
```

The code is organized under `org.learning.ecommerce` into `controllers`, `service`, `repo`, `entities`, `dto`, `security`, `config`, `exception`, and `util` packages.

## API overview

Base URL: `http://localhost:8080`

| Area | Routes | Operations |
| --- | --- | --- |
| Authentication | `/api/auth` | `POST /signup`, `POST /signin`, `POST /signout`, `GET /user`, `GET /username` |
| Categories | `/api/public/categories`, `/api/admin/categories/{categoryId}` | List (with pagination/sorting), create, update, delete |
| Products | `/api/public/products`, `/api/public/categories/{categoryId}/products`, `/api/public/products/keyword/{keyword}` | Browse, filter, search; admin-path routes support create, update, and delete |
| Product images | `/api/products/{productId}/image` | Upload or update a product image (`image` multipart field) |
| Cart | `/api/carts`, `/api/carts/products/{productId}/quantity/{quantity}`, `/api/cart/products/{productId}/quantity/{operation}` | Add items, view carts, adjust quantity, remove items |
| Addresses | `/api/addresses`, `/api/users/addresses` | Create, list, view, update, delete; list the signed-in user's addresses |
| Orders | `/api/order/users/payments/{paymentMethod}` | Place an order using an address and payment information in the request |
| Users | `/api/users` | List, get by ID, create, update |

Catalog list and search routes accept `pageNumber`, `pageSize`, `sortBy`, and `sortOrder` query parameters. Request and response models are defined in the `dto` package.

## Security behavior

- `POST /api/auth/signup` and `POST /api/auth/signin` are public. Signin authenticates credentials and sets a JWT cookie; signout clears it.
- The JWT filter reads the configured cookie and establishes the authenticated user for requests with a valid token.
- All other routes require authentication by default, except explicitly permitted infrastructure routes such as the H2 console, Swagger paths, `/api/test/**`, and `/images/**`.
- Route names containing `/public` and `/admin` are URL structure only. The current configuration does not permit `/api/public/**` anonymously and does not apply role checks to `/api/admin/**`. Consequently, those routes require a valid authenticated session, but any authenticated role can reach them unless authorization is added.
- Roles are assigned during signup and seeded for local development. Signup accepts role names from the request, so role assignment should be restricted before exposing this application beyond local/demo use.

## Run locally

Prerequisite: JDK 21.

```bash
./mvnw spring-boot:run
```

On Windows, run `mvnw.cmd spring-boot:run`. The API starts at `http://localhost:8080`.

### Local database

The application uses an in-memory H2 database configured in `src/main/resources/application.properties`:

| Setting | Value |
| --- | --- |
| JDBC URL | `jdbc:h2:mem:testdb` |
| Username | `sa` |
| Password | `password` |
| H2 console | `http://localhost:8080/h2-console` |

Data is temporary and is cleared when the application stops. The application creates the user, seller, and admin demo accounts in its startup initializer; their credentials are currently defined in `WebSecurityConfig.java` and should only be used for local development.

Product image storage is configured through the `project.image` property, which should point to a writable local directory.

## Project structure

```text
src/main/java/org/learning/ecommerce/
├── config/       # Application settings and constants
├── controllers/  # REST endpoints
├── dto/          # API request and response models
├── entities/     # JPA domain entities
├── exception/    # Application exceptions and REST advice
├── repo/         # Spring Data repositories
├── security/     # Spring Security, JWT, auth requests/responses
├── service/      # Business logic and image storage
└── util/         # Authentication helpers
```

## Current scope and next steps

The repository includes a context-load test. Broader unit and API integration coverage would help validate authentication, role assignment, catalog operations, cart updates, and order placement. The current H2 setup is intended for local development; a production deployment would need persistent database configuration, environment-managed secrets, and explicit authorization rules for seller/admin operations.

## Author

Kishore M S · [GitHub](https://github.com/kishore2507ms) · [LinkedIn](https://www.linkedin.com/in/kishore-m-s-2b71923a5/)
