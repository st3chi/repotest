# LostAndFound Database Schema

## ERD (simplified)

app_user (1) ---- (N) item

## Tables

### app_user
- id (bigserial, PK)
- email (varchar(255), unique, not null)
- full_name (varchar(255), not null)
- password_hash (varchar(255), not null)
- phone (varchar(50), null)
- created_at (timestamp, default now)
- updated_at (timestamp, default now)

### item
- id (bigserial, PK)
- owner_id (bigint, FK -> app_user.id, not null)
- title (varchar(255), not null)
- description (text, null)
- location (varchar(255), null)
- category (item_category, not null)
- favourite (boolean, default false)
- add_date (date, not null)
- expiry_date (date, null)
- created_at (timestamp, default now)
- updated_at (timestamp, default now)

## Constraints
- `app_user.email` unique
- `item.expiry_date >= item.add_date` when `expiry_date` is set
- index on `item.owner_id`, `item.category`, `item.add_date`
