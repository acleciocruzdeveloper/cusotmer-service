CREATE SCHEMA IF NOT EXISTS customer_service;

CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

--- Customer Table
CREATE TABLE customer_service.customers (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    age VARCHAR(3) NOT NULL
);

