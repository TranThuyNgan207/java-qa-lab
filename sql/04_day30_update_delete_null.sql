PHAN 10: NGAY 30(18/12/2026) - SÀE UPDATE/DELETE, AGGREGATE


USE qa_lab;


PHAN 1: KIEM TRA UPDATE / DELETE AN TOAN


-- TC30.1: Tao bang demo_safe_users
DROP TABLE IF EXISTS demo_safe_users;

CREATE TABLE demo_safe_users (
    demo_id INT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
) ENGINE=InnoDB;

INSERT INTO demo_safe_users
    (demo_id, full_name, email)
VALUES
    (1, 'Nguyen Van A', 'a@demo.test'),
    (2, 'Tran Thi B', 'b@demo.test'),
    (3, 'Le Van C', 'c@demo.test');


-- TC30.2: Kiem tra du lieu truoc khi UPDATE
SELECT *
FROM demo_safe_users
WHERE demo_id = 1;


-- TC30.3: Thuc hanh UPDATE an toan
START TRANSACTION;

UPDATE demo_safe_users
SET full_name = 'Nguyen Van A (Da sua)'
WHERE demo_id = 1;

SELECT ROW_COUNT() AS affected_rows;

SELECT *
FROM demo_safe_users;

ROLLBACK;

-- Kiem tra du lieu sau ROLLBACK
SELECT *
FROM demo_safe_users;


-- TC30.4: Thuc hanh DELETE an toan
SELECT *
FROM demo_safe_users
WHERE demo_id = 2;

START TRANSACTION;

DELETE FROM demo_safe_users
WHERE demo_id = 2;

SELECT ROW_COUNT() AS affected_rows;

SELECT *
FROM demo_safe_users;

ROLLBACK;

-- Kiem tra du lieu sau ROLLBACK
SELECT *
FROM demo_safe_users;


 PHAN 2: KIEM TRA NULL VA HAM TONG HOP

-- TC30.5: Tao bang demo_discount
DROP TABLE IF EXISTS demo_discount;

CREATE TABLE demo_discount (
    id INT PRIMARY KEY,
    discount INT NULL
) ENGINE=InnoDB;

INSERT INTO demo_discount (id, discount)
VALUES
(1, 10),
(2, 20),
(3, 0),
(4, NULL);


-- TC30.6: Kiem tra du lieu co NULL
SELECT *
FROM demo_discount;


-- TC30.7: Kiem tra COUNT(*)
SELECT COUNT(*) AS total_rows
FROM demo_discount;

-- Ket qua mong doi: 4


-- TC30.8: Kiem tra COUNT(discount)
SELECT COUNT(discount) AS non_null_count
FROM demo_discount;

-- Ket qua mong doi: 3


-- TC30.9: Kiem tra SUM(discount)
SELECT SUM(discount) AS total_discount
FROM demo_discount;

-- Ket qua mong doi: 30


-- TC30.10: Kiem tra AVG(discount)
SELECT AVG(discount) AS avg_discount
FROM demo_discount;

-- Ket qua mong doi: 10


-- TC30.11: Kiem tra MIN va MAX
SELECT
    MIN(discount) AS min_discount,
    MAX(discount) AS max_discount
FROM demo_discount;

-- Ket qua mong doi: MIN = 0, MAX = 20



PHAN 3: KIEM TRA LIMIT VA ORDER BY

-- TC30.12: Lay 5 don hang co ID nho nhat
SELECT *
FROM orders
ORDER BY order_id ASC
LIMIT 5;


-- TC30.13: Lay 3 don hang moi nhat
SELECT *
FROM orders
ORDER BY order_id DESC
LIMIT 3;


PHAN 4: AI-ASSISTED QA


-- TC30.14: Yeu cau AI review UPDATE / DELETE
-- Kiem tra SELECT preview, transaction, WHERE,
-- row count va ROLLBACK.

-- TC30.15: Yeu cau AI tao du lieu co NULL
-- Du lieu: 10, 20, 0, NULL.

-- TC30.16: Doi chieu ket qua AI voi SQL thuc te.
-- COUNT(*) = 4
-- COUNT(discount) = 3
-- AVG(discount) = 10

-- Ket qua: AI du doan dung cac gia tri kiem tra.



 PHAN 5: DEFINITION OF DONE (DOD)


-- [x] Biet rui ro UPDATE / DELETE thieu WHERE.
-- [x] Biet dung SELECT preview truoc khi thay doi.
-- [x] Thuc hanh UPDATE va DELETE tren bang demo.
-- [x] Kiem tra row count.
-- [x] Thuc hanh START TRANSACTION va ROLLBACK.
-- [x] Tao du lieu co NULL va gia tri 0.
-- [x] Kiem tra COUNT(*), COUNT(column).
-- [x] Kiem tra SUM, AVG, MIN, MAX.
-- [x] Thuc hanh ORDER BY va LIMIT.
-- [x] Su dung AI ho tro review va tu xac minh ket qua.

TONG KET:
Hoan thanh noi dung SQL ngay 30.
