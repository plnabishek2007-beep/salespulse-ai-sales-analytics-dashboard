# Setup Guide

## Requirements
- JDK 17+
- Maven 3.9+
- MySQL 8 optional

## H2 demonstration
Run `mvn spring-boot:run`. The application creates a temporary H2 database and synthetic data.

## MySQL
Create `sales_analytics_db`, update `src/main/resources/application-mysql.properties`, then run:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

## Package
```bash
mvn clean package
java -jar target/salespulse-ai-1.0.0.jar
```
