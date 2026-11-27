# Project Report

## Architecture
SalesPulse AI follows Spring MVC with entities, repositories, service classes and controllers. Thymeleaf renders server-side views; REST endpoints expose JSON data.

## Database
Core tables are `users`, `sales`, `revenue`, `team_performance`, `forecasts`, and `sales_targets`. Sales reference users and monetary values use `DECIMAL(14,2)`.

## Security
Spring Security uses BCrypt password hashing, form login and role authorization. `/admin/**` and admin APIs require `ADMIN`.

## Synthetic data
The initializer creates demonstration users and 216 sales only when the database has no users. Restarting does not create duplicates.
