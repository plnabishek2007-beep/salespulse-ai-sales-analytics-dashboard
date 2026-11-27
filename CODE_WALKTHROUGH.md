# SalesPulse AI Code Walkthrough

This guide maps the source code in the repository to the running application. The implementation is a Spring Boot MVC application: controllers handle HTTP requests, repositories persist JPA entities, Thymeleaf templates render pages, and services contain calculations that are shared with the REST API.

## Application entry point

| File | Responsibility |
|---|---|
| `src/main/java/com/abishek/salesanalytics/SalesAnalyticsApplication.java` | Spring Boot entry point. Component scanning starts below `com.abishek.salesanalytics`. |
| `src/main/resources/application.properties` | Default H2 in-memory configuration, JPA settings, Thymeleaf cache and H2 console. |
| `src/main/resources/application-mysql.properties` | MySQL connection settings, selected with the `mysql` profile. Replace placeholder credentials before using MySQL. |

## Configuration and security

| File | Responsibility |
|---|---|
| `config/SecurityConfig.java` | Spring Security form login/logout, BCrypt encoder, database-backed user lookup, and role check for admin URLs. |
| `config/DataInitializer.java` | If there are no users, creates the local demo administrator, sales representatives, 216 synthetic transactions, monthly revenue rows, team metrics, targets, and a sample forecast. |

Registration always assigns the `USER` role. User passwords are encoded with BCrypt. The sample admin password is intentionally a local demonstration value; do not use it for a public deployment.

## Database entities and relationships

| Entity | Data represented |
|---|---|
| `entity/User.java` | Account name/email, BCrypt password, role, department, active state and creation time. |
| `entity/Sale.java` | Sale transaction, amount, product/category/region/date/quantity/customer/status; references its sales representative. |
| `entity/Revenue.java` | Revenue total and target by date. |
| `entity/TeamPerformance.java` | Per-user sales count, generated revenue, conversion rate and closed deals. |
| `entity/Forecast.java` | Forecast period, predicted/actual revenue and confidence. |
| `entity/SalesTarget.java` | Per-user target and achieved amount for a period. |

All repositories extend Spring Data JPA:

- `repository/UserRepository.java`
- `repository/SaleRepository.java`
- `repository/RevenueRepository.java`
- `repository/TeamPerformanceRepository.java`
- `repository/ForecastRepository.java`
- `repository/SalesTargetRepository.java`

`SaleRepository` includes a date-range query and a sum-of-revenue query used by analytics.

## Controllers and pages

| Controller | Routes and purpose |
|---|---|
| `controller/AuthController.java` | `GET/POST /register`; `GET /login`. Registration validates the account and hashes its password. |
| `controller/DashboardController.java` | `/` redirects to `/dashboard`; dashboard accepts optional `start` and `end` dates; also serves `/analytics` and `/team`. |
| `controller/SalesController.java` | Sales list, create, edit, update and delete pages. |
| `controller/ForecastController.java` | `/forecasts?months=3|6` renders forecast outputs. |
| `controller/ReportController.java` | `/reports`, Excel download at `/reports/excel`, and PDF download at `/reports/pdf`. |
| `controller/AdminController.java` | `/admin` lists users and `/admin/users/{id}/active` toggles an account; class is restricted to `ADMIN`. |
| `controller/ApiController.java` | JSON endpoints for dashboard summary, sales list/create/update/delete, revenue analytics, team performance and forecast. |

The corresponding Thymeleaf views live in `src/main/resources/templates/`; CSS is in `src/main/resources/static/css/app.css`. Dashboard charts use Chart.js.

## Services and calculations

- `service/AnalyticsService.java` calculates selected-period revenue, order count, average order value, completed-sale count, regional revenue, category revenue and monthly revenue.
- `service/ForecastService.java` loads up to twelve months of revenue, requires at least three nonzero months, and combines a recent three-month average with a linear trend. The result is a baseline statistical estimate, not machine learning.

The dashboard's growth and target-achievement cards are currently demonstration values. They should not be interpreted as measured business KPIs until those calculations are connected to the recorded monthly revenue and sales targets.

## Reports

`ReportController` creates an XLSX workbook with transaction rows using Apache POI. Its PDF export includes report date, revenue summary and team performance using OpenPDF.

## API route summary

- `GET /api/dashboard/summary`
- `GET /api/sales`
- `POST /api/sales`
- `PUT /api/sales/{id}`
- `DELETE /api/sales/{id}`
- `GET /api/analytics/revenue`
- `GET /api/team/performance`
- `GET /api/forecast`

The detailed request example is in [API_DOCUMENTATION.md](./API_DOCUMENTATION.md).

## Run and verify

With JDK 17+ and Maven 3.9+:

```bash
mvn clean test
mvn spring-boot:run
```

Open `http://localhost:8080`. MySQL setup is described in [SETUP_GUIDE.md](./SETUP_GUIDE.md). The default H2 database is in memory; its sample data is recreated at startup and does not persist across restarts.
