-- =========================================
-- V2__insert_initial_data.sql
-- Inserta usuarios, roles, autores, categorías y libros
-- =========================================

-- Usuarios
INSERT INTO users (id, username, email, "password", first_name, last_name)
VALUES (1, 'admin', 'admin@example.com', 'admin123', 'Admin', 'User'),
       (2, 'jdoe', 'jdoe@example.com', 'password', 'John', 'Doe');

-- Roles
INSERT INTO role (id, name) VALUES (1, 'ADMIN'), (2, 'USER');

-- Users_Roles
INSERT INTO user_role (user_id, role_id) VALUES (1, 1), (2, 2);

-- Autores
INSERT INTO author (id, name) VALUES (1, 'Gabriel García Márquez'), (2, 'J.K. Rowling');

-- Categorías
INSERT INTO category (id, name) VALUES (1, 'Novela'), (2, 'Fantasía');

-- Libros
INSERT INTO book (id, title, category_id) VALUES (1, 'Cien Años de Soledad', 1), (2, 'Harry Potter y la Piedra Filosofal', 2);

-- BookAuthor
INSERT INTO book_author (book_id, author_id) VALUES (1, 1), (2, 2);
