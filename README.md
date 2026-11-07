# Order Management System

A Java REST application for managing customer orders, products, order items, users and statuses.

<p>
  <a href="https://buymeacoffee.com/lucky_1uck">
    <img src="https://img.shields.io/badge/Support_the_project-FFDD00?style=for-the-badge&amp;logo=buymeacoffee&amp;logoColor=black" alt="Support the project" width="260" height="40">
  </a>
</p>

## API areas

| Resource | Base path | Operations |
| --- | --- | --- |
| Orders | `/orders` | List, retrieve, create, update and delete |
| Order items | `/items` | List, retrieve, create, update and delete |
| Products | `/products` | List, retrieve, create, update and delete |
| Statuses | `/statuses` | List, retrieve, create, update and delete |
| Users | `/users` | List, retrieve, create, update and delete |

Payloads and the additional order-specific update route are defined alongside
the controllers and DTOs under [src/main/java/com/zufar](src/main/java/com/zufar).

## Stack

Java · Spring Boot 2.1 · Spring Security · Spring Data JPA · PostgreSQL · Maven · JUnit

## Local setup

1. Use JDK 8 and Maven with the legacy Spring Boot dependency set.
2. Create a local PostgreSQL database named `order`.
3. Supply local connection settings through `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` and `SPRING_DATASOURCE_PASSWORD`, or adapt the development configuration.
4. Build and start:

   ```bash
   mvn package
   mvn spring-boot:run
   ```

The default Spring Boot HTTP port is `8080`. Access rules are defined in
[SecurityConfig.java](src/main/java/com/zufar/configuration/SecurityConfig.java).

## Structure and checks

Domain packages group each entity with its controller, DTO, service and repository.
The [service tests](src/test/java/com/zufar/service) cover order and status logic.

```bash
mvn test
```

The database configuration uses Hibernate `ddl-auto=update`; run it against a
dedicated development database.

## ☕ Support the project

If this project helps you learn or build, you can support its development.

<p>
  <a href="https://buymeacoffee.com/lucky_1uck">
    <img src="https://img.shields.io/badge/Support_the_project-FFDD00?style=for-the-badge&amp;logo=buymeacoffee&amp;logoColor=black" alt="Support the project" width="260" height="40">
  </a>
</p>
