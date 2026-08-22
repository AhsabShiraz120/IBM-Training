# Task 20 — Decomposing the Monolith into Microservices

## Before
`task20.monolith.BankingApplication` mixes three separate concerns in one
class: account balance management, transaction processing, and
notifications. Any change to one concern forces redeploying/rebuilding
the whole application, and none of the concerns can be scaled
independently.

## Domain analysis -> service boundaries
Using DDD to find natural seams (cohesive responsibilities with their own
data/invariants, minimal coupling to the others):

| Bounded context     | Owns                                   | Depends on              |
|----------------------|-----------------------------------------|--------------------------|
| Account Service      | account balances, account lifecycle     | -                        |
| Transaction Service  | deposit/withdraw processing, tx history | Account Service (via API)|
| Notification Service | sending notifications                   | - (receives events/calls)|

## After
- [`AccountServiceApplication`](accountservice/AccountServiceApplication.java) — exposes `/accounts` REST API, owns balances.
- [`TransactionServiceApplication`](transactionservice/TransactionServiceApplication.java) — exposes `/transactions`, calls Account Service via a load-balanced `RestTemplate` resolved through Eureka (`http://account-service/...`) instead of a hardcoded host/port.
- [`NotificationServiceApplication`](notificationservice/NotificationServiceApplication.java) — exposes `/notifications`, fully decoupled from balance/transaction storage.
- [`EurekaServerApplication`](eurekaserver/EurekaServerApplication.java) — the service registry all three register with.

Each service has its own `application.yml` configuring
`spring.application.name` and `eureka.client.service-url.defaultZone` so
it registers with, and discovers peers through, the Eureka server.

Note: this Spring Boot / Spring Cloud code requires the dependencies
declared in [`pom.xml`](pom.xml) to build and run; it is not compiled by
plain `javac` in this workspace (no Spring Boot/Cloud jars are on the
classpath here). It illustrates the target structure and configuration
requested in Task 20.
