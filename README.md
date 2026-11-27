# SalesPulse AI

SalesPulse AI is a Spring Boot sales analytics dashboard for internship task **JV-CRM-002 / DAS-JV-CRM-002**.

## Features
- Database-backed dashboard KPIs and Chart.js visualizations
- Login, registration, BCrypt passwords and role-based authorization
- Sales transaction CRUD
- Team performance, analytics and trend pages
- Explainable 3-month moving-average plus trend forecast
- Excel and PDF reports
- REST API and admin user activation
- Responsive desktop/tablet/mobile layout
- Synthetic demonstration data seeded only once

## Technology
Java 17, Spring Boot 3, Spring MVC, Spring Security, Spring Data JPA, Thymeleaf, MySQL/H2, Chart.js, Apache POI, OpenPDF, JUnit and Mockito.

## Run locally
```bash
./mvnw spring-boot:run
```
On Windows, use `mvnw.cmd spring-boot:run` if the wrapper is present. The default H2 profile does not require MySQL.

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

Official task: https://www.freeinternships.in/java-full-stack-internship/java-internship-online-free-sales-analytics-dashboard-jv-crm-002.php
