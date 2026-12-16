<div align="center">
  <h1>Order Management System</h1>
  <p><strong>📦 Manage orders, line items and fulfilment status through a Spring Boot REST API.</strong></p>
  <p>
    <a href="#api-areas">📖 Endpoints</a> ·
    <a href="#local-setup">🚀 Local setup</a> ·
    <a href="#structure-and-checks">🧪 Tests</a> ·
    <a href="https://github.com/Sunagatov/OrderManagementSystem/issues">🐛 Issues</a>
  </p>
  <p>
    <a href="pom.xml"><img alt="Spring Boot" src="https://img.shields.io/badge/Spring_Boot-357A38?style=flat-square"></a>
    <a href="pom.xml"><img alt="PostgreSQL" src="https://img.shields.io/badge/PostgreSQL-245CA6?style=flat-square"></a>
  </p>
  <p>
    <a href="https://github.com/Sunagatov/OrderManagementSystem/releases/latest"><img src="https://img.shields.io/github/v/release/Sunagatov/OrderManagementSystem?style=flat-square&amp;logo=github&amp;label=Release" alt="Latest release"></a>
  </p>
  <p>
    <a href="https://buymeacoffee.com/lucky_1uck">
      <img src="https://img.shields.io/badge/Support_the_project-FFDD00?style=for-the-badge&amp;logo=buymeacoffee&amp;logoColor=black" alt="Support the project" width="260" height="40">
    </a>
  </p>
</div>

> 🕰️ **2019 project.** The instructions use the original toolchain. Use an isolated local environment.

<a name="release-files"></a>

## 📦 Release downloads

[Download the WAR](https://github.com/Sunagatov/OrderManagementSystem/releases/download/v2026.12.15/OrderManagementSystem-2026.12.15.war) · [Release notes](https://github.com/Sunagatov/OrderManagementSystem/releases/latest) · [SHA256SUMS](https://github.com/Sunagatov/OrderManagementSystem/releases/download/v2026.12.15/SHA256SUMS)

Run the executable WAR with Java 8 and a dedicated PostgreSQL database. Set `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` and `SPRING_DATASOURCE_PASSWORD`. All 18 service tests passed against a temporary database. This build uses Spring Boot’s existing logging bridge.

## 🔎 Trace an order update

Start with the [order controller](src/main/java/com/zufar/order/OrderController.java) to see the HTTP routes. Follow the DTO into [the order service](src/main/java/com/zufar/order/OrderService.java), then compare the result with [the service tests](src/test/java/com/zufar/service/OrderServiceTest.java).

To examine status changes separately, start with `/statuses` and the [status service](src/main/java/com/zufar/status/StatusService.java). Check [the access rules](src/main/java/com/zufar/configuration/SecurityConfig.java) before trying these routes locally.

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
3. Supply local connection settings through `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` and `SPRING_DATASOURCE_PASSWORD` in your shell or IDE. The username and password are required and have no checked-in defaults. [.env.example](.env.example) lists the variable names; a private `.env` copy is ignored by Git, but must be exported explicitly because Spring does not load it automatically. Use a dedicated account with a fresh unique password.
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

Changing environment variables does not change an existing database account's
password. If you used the former checked-in credentials, rotate the actual
database password (for example with the interactive `psql` `\password` command)
and update your private environment. The historical values remain in Git history
and must be treated as exposed, including anywhere they were reused.
