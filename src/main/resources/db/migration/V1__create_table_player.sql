CREATE TABLE player (
    id serial PRIMARY KEY,
    cash DECIMAL(12,2) DEFAULT 0.00,
    level INT DEFAULT 1,
    name varchar(255) NOT NULL,
    created_at timestamp,
    updated_at timestamp
);