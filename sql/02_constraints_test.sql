
-- 02_constraints_test.sql
-- Database Testing: Constraints
-- Database: qa_lab

USE qa_lab;

-- 1. Kiem tra cau truc bang
SHOW CREATE TABLE users;
SHOW CREATE TABLE orders;

-- 2. Kiem tra cac rang buoc trong database
SELECT
    TABLE_NAME,
    CONSTRAINT_NAME,
    CONSTRAINT_TYPE
FROM information_schema.TABLE_CONSTRAINTS
WHERE TABLE_SCHEMA = 'qa_lab';

-- 3. TC01: Insert FK hop le
-- Ket qua: INSERT thanh cong
INSERT INTO orders (user_id, total_amount)
VALUES (1, 150000);

-- 4. TC02: Insert FK khong ton tai
-- Ket qua: Database tu choi (Error 1452)
INSERT INTO orders (user_id, total_amount)
VALUES (9999, 200000);

-- 5. TC03: Trung Primary Key
-- Ket qua: Database tu choi (Error 1062)
INSERT INTO orders (order_id, user_id, total_amount)
VALUES (1, 1, 300000);

-- 6. TC04: NULL vao cot NOT NULL
-- Ket qua: Database tu choi
INSERT INTO orders (user_id, total_amount)
VALUES (NULL, 300000);

-- 7. TC05: Xoa user dang duoc orders tham chieu
-- Ket qua: Database tu choi (Error 1451)
START TRANSACTION;

DELETE FROM users
WHERE users_id = 1;

ROLLBACK;

-- 8. Kiem tra lai du lieu
SELECT * FROM users WHERE users_id = 1;
SELECT * FROM orders;
