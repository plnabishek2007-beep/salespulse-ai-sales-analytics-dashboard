# REST API Documentation

- `GET /api/dashboard/summary`
- `GET /api/sales`
- `POST /api/sales`
- `PUT /api/sales/{id}`
- `DELETE /api/sales/{id}`
- `GET /api/analytics/revenue`
- `GET /api/team/performance`
- `GET /api/forecast`

Create sale example:
```json
{
  "amount": 2500.00,
  "product": "Analytics Pro",
  "category": "Software",
  "region": "North",
  "saleDate": "2026-11-27",
  "quantity": 2,
  "customerName": "Example Customer",
  "status": "COMPLETED",
  "user": {"id": 2}
}
```
