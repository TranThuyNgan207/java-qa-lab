USE qa_lab;

-- ============================================================
-- Seed mau cho bang orders (CHI bo comment & chay 1 lan khi bang orders trong)
-- ============================================================
-- INSERT INTO orders (user_id, total_amount, STATUS) VALUES
-- (1, 150000.00, 'PENDING'),
-- (1, 320000.00, 'PAID'),
-- (2, 90000.00,  'PENDING'),
-- (3, 500000.00, 'CANCELLED');

-- 1. Kiem tra constraint tren qa_lab
SELECT TABLE_NAME, CONSTRAINT_NAME, CONSTRAINT_TYPE
FROM information_schema.TABLE_CONSTRAINTS
WHERE TABLE_SCHEMA = 'qa_lab';

-- 2. Kiem tra NULL tren email (NOT NULL -> 2 so phai bang nhau)
SELECT COUNT(*) AS total_rows, COUNT(email) AS non_null_emails
FROM users;

-- 3. Do email trung (ky vong: 0 dong)
SELECT email, COUNT(*) AS so_lan
FROM users
GROUP BY email
HAVING COUNT(*) > 1;

-- 4. Loc trang thai duy nhat trong orders
SELECT DISTINCT STATUS
FROM orders;

-- 5. Loc AND/OR co ngoac dung logic
SELECT order_id, user_id, total_amount, STATUS
FROM orders
WHERE STATUS = 'PENDING' AND (total_amount >= 200000 OR user_id = 1);

-- 6. So sanh IS NULL va = NULL
SELECT users_id, email FROM users WHERE email IS NULL;
SELECT users_id, email FROM users WHERE email = NULL;

-- 7. LIMIT di kem ORDER BY (lay 3 don ID moi nhat)
SELECT order_id, user_id, total_amount
FROM orders
ORDER BY order_id DESC
LIMIT 3;

-- 8. Thong ke co ban tren bang orders
SELECT
    COUNT(*) AS tong_don,
    SUM(total_amount) AS tong_tien,
    AVG(total_amount) AS trung_binh,
    MIN(total_amount) AS nho_nhat,
    MAX(total_amount) AS lon_nhat
FROM orders;

-- ============================================================
-- Kiem thu rang buoc trong TRANSACTION (bo comment & boi den tung dong chay Ctrl+F9)
-- ============================================================
-- START TRANSACTION;
-- 9. Test FK sai (ky vong loi 1452)
-- INSERT INTO orders (user_id, total_amount) VALUES (999, 100000.00);
-- 10a. Test NOT NULL tren email (ky vong loi 1048)
-- INSERT INTO users (full_name, email) VALUES ('User Loi Null', NULL);
-- 10b. Test xoa user dang co don hang (ky vong loi 1451)
-- DELETE FROM users WHERE users_id = 1;
-- ROLLBACK;