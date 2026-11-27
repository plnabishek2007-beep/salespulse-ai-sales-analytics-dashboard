# Database Schema

- `users`: id, name, email, password, role, department, active, created_at
- `sales`: id, user_id, amount, product, category, region, sale_date, quantity, customer_name, status
- `revenue`: id, date, total_revenue, target_revenue, growth_percentage
- `team_performance`: id, user_id, sales_count, revenue_generated, conversion_rate, deals_closed
- `forecasts`: id, period, predicted_revenue, confidence_score, actual_revenue
- `sales_targets`: id, user_id, period, target_amount, achieved_amount
