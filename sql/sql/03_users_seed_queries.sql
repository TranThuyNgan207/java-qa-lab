
USE qa_lab;

-- 1. Seed data: them 20 users
INSERT INTO users (full_name, email)
VALUES
('Nguyen Van B', 'nguyenvanb@test.com'),
('Nguyen Van C', 'nguyenvanc@test.com'),
('Nguyen Van D', 'nguyenvand@test.com'),
('Nguyen Van E', 'nguyenvane@test.com'),
('Nguyen Van F', 'nguyenvanf@test.com'),
('Nguyen Van G', 'nguyenvang@test.com'),
('Nguyen Van H', 'nguyenvanh@test.com'),
('Nguyen Van I', 'nguyenvani@test.com'),
('Nguyen Van J', 'nguyenvanj@test.com'),
('Nguyen Van K', 'nguyenvank@test.com'),
('Nguyen Van L', 'nguyenvanl@test.com'),
('Nguyen Van M', 'nguyenvanm@test.com'),
('Nguyen Van N', 'nguyenvann@test.com'),
('Nguyen Van O', 'nguyenvano@test.com'),
('Nguyen Van P', 'nguyenvanp@test.com'),
('Nguyen Van Q', 'nguyenvanq@test.com'),
('Nguyen Van R', 'nguyenvanr@test.com'),
('Nguyen Van S', 'nguyenvans@test.com'),
('Nguyen Van T', 'nguyenvant@test.com'),
('Nguyen Van U', 'nguyenvanu@test.com');

-- 2. Query by email
SELECT users_id, full_name, email
FROM users
WHERE email = 'nguyenvanb@test.com';

-- 3. Query orders by status
SELECT order_id, user_id, total_amount, STATUS
FROM orders
WHERE STATUS = 'PENDING';

-- 4. Check total rows and distinct emails
SELECT
    COUNT(*) AS tong_so_dong,
    COUNT(DISTINCT email) AS so_email_khac_nhau
FROM users;

-- 5. Explain query
EXPLAIN
SELECT users_id, full_name, email
FROM users
WHERE email = 'nguyenvanb@test.com';
