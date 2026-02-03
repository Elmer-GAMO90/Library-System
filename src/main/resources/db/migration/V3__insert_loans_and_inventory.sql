-- =========================================
-- V3__insert_loans_and_inventory.sql
-- Inserta inventario, estados de préstamo, préstamos y devoluciones
-- =========================================

-- Inventario
INSERT INTO inventory (id, book_id, quantity) VALUES (1, 1, 5), (2, 2, 3);

-- Estados de préstamo
INSERT INTO loan_status (id, status) VALUES (1, 'PENDING'), (2, 'RETURNED');

-- Préstamos
INSERT INTO loans (id, user_id, status_id, loan_date, return_date)
VALUES (1, 2, 1, CURRENT_DATE, NULL);

-- Devoluciones
INSERT INTO returns (id, loan_id, return_date)
VALUES (1, 1, CURRENT_DATE);
