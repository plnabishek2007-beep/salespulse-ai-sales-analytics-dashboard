# SalesPulse AI

SalesPulse AI is a Spring Boot sales analytics dashboard for internship task **JV-CRM-002 / DAS-JV-CRM-002**.

## Features
- Database-backed dashboard KPIs and Chart.js visualizations
- Login, registration, BCrypt passwords and role-based authorization
- Sales transaction CRUD
- Team performance, analytics and trend pages
- Explainable 3-month moving-average plus trend forecast
- Excel and PDF reports
- REST API and admin user activation/deactivation
- Responsive desktop/tablet/mobile layout
- Synthetic demonstration data seeded only once

## Code and architecture
The complete application source is included in this repository under `src/` (not only screenshots or a prototype). See [CODE_WALKTHROUGH.md](./CODE_WALKTHROUGH.md) for what each Java class does.

```text
src/
├── main/java/com/abishek/salesanalytics/
│   ├── SalesAnalyticsApplication.java
│   ├── config/       # Security and synthetic demo-data initialization
│   ├── controller/  # Thymeleaf pages, REST endpoints, reports, admin
│   ├── entity/       # JPA entities and relationships
│   ├── repository/   # Spring Data JPA database access
│   └── service/      # Dashboard analytics and forecast calculations
├── main/resources/
│   ├── application*.properties
│   ├── static/css/
│   └── templates/   # Login, dashboard, sales, analytics, team, reports
└── test/java/       # Spring application context test
```

## Technology
Java 17, Spring Boot 3, Spring MVC, Spring Security, Spring Data JPA, Thymeleaf, MySQL/H2, Chart.js, Apache POI, OpenPDF, JUnit and Mockito.

## Run locally
```bash
mvn spring-boot:run
```
Requirements: JDK 17+ and Maven 3.9+. On Windows, run `mvn.cmd spring-boot:run` from PowerShell or Command Prompt. The default H2 profile does not require MySQL and uses an in-memory database.

Open http://localhost:8080 and log in with:
- Admin: `admin@salespulse.local` / `admin123`
- Sales representative: `rep1@salespulse.local` / `rep123`

## MySQL
Create a database and activate the MySQL profile:
```properties
spring.profiles.active=mysql
```
Configure `src/main/resources/application-mysql.properties`. Do not commit real credentials.

## Build and test
```bash
mvn clean test
mvn clean package
java -jar target/salespulse-ai-1.0.0.jar
```
The current test suite contains a Spring context-load test. Run the tests locally before submitting changes.

## REST API
- `GET /api/dashboard/summary`
- `GET /api/sales`
- `POST /api/sales`
- `PUT /api/sales/{id}`
- `DELETE /api/sales/{id}`
- `GET /api/analytics/revenue`
- `GET /api/team/performance`
- `GET /api/forecast`

## Forecast methodology
The forecast uses up to 12 months of historical revenue. It combines a 3-month moving average with the linear trend between the oldest and newest available month. This is a statistical baseline, not an AI or machine-learning forecast. Results require at least three months of historical data and should not be treated as guaranteed.

## Current implementation notes
- H2 is the default development database; its data is temporary and resets when the process stops. Use the `mysql` profile for persistent MySQL storage.
- The seed initializer creates synthetic sales-representative users and sample transactions only when the user table is empty.
- Dashboard revenue, order count, and average order value are calculated from sales records. Growth and target achievement currently use demonstration values; they are not derived from configured targets yet.
- Admin functionality currently supports listing users and toggling active status. User editing and target management are not implemented.
- Sales forms support create, edit, and delete. Server-side pagination, sorting, and advanced sales filters are not yet implemented.
- Demo credentials are fixed sample credentials for local demonstration only. Change or remove them before any public deployment.

Official task: https://www.freeinternships.in/java-full-stack-internship/java-internship-online-free-sales-analytics-dashboard-jv-crm-002.php
