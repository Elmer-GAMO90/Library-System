-- =========================================
-- V1__create_tables.sql
-- Crea todas las tablas necesarias
-- =========================================

-- Users
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL,
    "password" VARCHAR(255) NOT NULL,
    first_name VARCHAR(50),
    last_name VARCHAR(50)
);

CREATE TABLE role (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL
);

CREATE TABLE user_role (
    user_id INT REFERENCES users(id),
    role_id INT REFERENCES role(id),
    PRIMARY KEY(user_id, role_id)
);

-- Catalog
CREATE TABLE author (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE category (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL
);

CREATE TABLE book (
    id SERIAL PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    category_id INT REFERENCES category(id)
);

CREATE TABLE book_author (
    book_id INT REFERENCES book(id),
    author_id INT REFERENCES author(id),
    PRIMARY KEY(book_id, author_id)
);

-- Loans
CREATE TABLE loan_status (
    id SERIAL PRIMARY KEY,
    status VARCHAR(20) NOT NULL
);

CREATE TABLE loans (
    id SERIAL PRIMARY KEY,
    user_id INT REFERENCES users(id),
    status_id INT REFERENCES loan_status(id),
    loan_date DATE NOT NULL,
    return_date DATE
);

CREATE TABLE inventory (
    id SERIAL PRIMARY KEY,
    book_id INT REFERENCES book(id),
    quantity INT NOT NULL
);

CREATE TABLE returns (
    id SERIAL PRIMARY KEY,
    loan_id INT REFERENCES loans(id),
    return_date DATE NOT NULL
);
