USE qa_lab;

-- 1. Baseline: kiem tra so dong tung bang truoc khi JOIN
SELECT 'users' AS table_name, COUNT(*) AS row_count FROM users
UNION ALL
SELECT 'orders' AS table_name, COUNT(*) AS row_count FROM orders
UNION ALL
SELECT 'order_items' AS table_name, COUNT(*) AS row_count FROM order_items;

-- Xem cac gia tri STATUS thuc te dang co trong bang orders
SELECT DISTINCT STATUS FROM orders;

-- 2. INNER JOIN: chi giu cac cap users - orders khop nhau
SELECT u.users_id, u.full_name, o.order_id, o.STATUS, o.total_amount
FROM users u
INNER JOIN orders o ON u.users_id = o.user_id
ORDER BY u.users_id, o.order_id;

-- 3. LEFT JOIN: giu tat ca users; user chua co don hien NULL o cot orders
SELECT u.users_id, u.full_name, o.order_id, o.STATUS, o.total_amount
FROM users u
LEFT JOIN orders o ON u.users_id = o.user_id
ORDER BY u.users_id, o.order_id;

-- 4. RIGHT JOIN: giu tat ca dong cua bang ben phai
-- 4a. users RIGHT JOIN orders (co FK nen khong co don mo coi -> so dong = INNER JOIN)
SELECT u.users_id, u.full_name, o.order_id, o.STATUS, o.total_amount
FROM users u
RIGHT JOIN orders o ON u.users_id = o.user_id
ORDER BY o.order_id;

-- 4b. orders RIGHT JOIN users (giu tat ca users -> tuong duong users LEFT JOIN orders)
SELECT u.users_id, u.full_name, o.order_id, o.STATUS, o.total_amount
FROM orders o
RIGHT JOIN users u ON o.user_id = u.users_id
ORDER BY u.users_id, o.order_id;

-- 5. Chung minh record khong co quan he van xuat hien o LEFT JOIN (Anti-Join)
-- 5a. Danh sach users chua co don hang nao
SELECT u.users_id, u.full_name, o.order_id
FROM users u
LEFT JOIN orders o ON u.users_id = o.user_id
WHERE o.order_id IS NULL
ORDER BY u.users_id;

-- 5b. Doi chieu voi order_items (neu dang 0 dong -> 4 don van giu nguyen voi NULL)
SELECT o.order_id, o.user_id, oi.item_id
FROM orders o
LEFT JOIN order_items oi ON o.order_id = oi.order_id
ORDER BY o.order_id;

-- 6. Kiem tra so dong truoc/sau JOIN va so user khong trung lap
SELECT 'INNER JOIN (users-orders)' AS check_type,
       COUNT(*) AS total_rows,
       COUNT(DISTINCT u.users_id) AS distinct_users
FROM users u
INNER JOIN orders o ON u.users_id = o.user_id
UNION ALL
SELECT 'LEFT JOIN (users-orders)',
       COUNT(*),
       COUNT(DISTINCT u.users_id)
FROM users u
LEFT JOIN orders o ON u.users_id = o.user_id
UNION ALL
SELECT 'RIGHT JOIN (users-orders)',
       COUNT(*),
       COUNT(DISTINCT u.users_id)
FROM users u
RIGHT JOIN orders o ON u.users_id = o.user_id
UNION ALL
SELECT 'RIGHT JOIN (orders-users)',
       COUNT(*),
       COUNT(DISTINCT u.users_id)
FROM orders o
RIGHT JOIN users u ON o.user_id = u.users_id
UNION ALL
SELECT 'Users chua co don (IS NULL)',
       COUNT(*),
       COUNT(DISTINCT u.users_id)
FROM users u
LEFT JOIN orders o ON u.users_id = o.user_id
WHERE o.order_id IS NULL;

-- 7. On nhanh ON vs WHERE tren du lieu that
-- (Neu ket qua DISTINCT STATUS khac 'PAID', doi lai chuoi cho khop roi luu file)
SELECT u.users_id, u.full_name, o.order_id, o.STATUS
FROM users u
LEFT JOIN orders o
    ON u.users_id = o.user_id
   AND o.STATUS = 'PAID'
ORDER BY u.users_id, o.order_id;

SELECT u.users_id, u.full_name, o.order_id, o.STATUS
FROM users u
LEFT JOIN orders o
    ON u.users_id = o.user_id
WHERE o.STATUS = 'PAID'
ORDER BY u.users_id, o.order_id;
