-- ============================================
-- DAY 32: GROUP BY, HAVING & AGGREGATE QA
-- Database: qa_lab
-- Topics:
-- 1. GROUP BY
-- 2. HAVING
-- 3. JOIN duplication
-- 4. Expected row counts
-- ============================================

-- ============================================
-- 1. QUERY 1: COUNT ORDERS BY USER
-- Muc tieu: Dem tong so don hang cua moi user
-- ============================================

SELECT
    user_id,
    COUNT(*) AS total_orders
FROM tmp_orders
GROUP BY user_id
ORDER BY user_id;

-- Expected result:
-- user_id = 1: 3 don
-- user_id = 2: 1 don
-- user_id = 4: 1 don
-- Expected row count: 3

-- Source data verification:
SELECT
    order_id,
    user_id,
    STATUS
FROM tmp_orders
ORDER BY user_id, order_id;

-- Actual result: PASS

-- ============================================
-- 2. QUERY 2: COUNT VALID ORDERS BY USER
-- Muc tieu: Dem don hang khong bi CANCELLED
-- ============================================

SELECT
    user_id,
    COUNT(*) AS valid_orders
FROM tmp_orders
WHERE STATUS <> 'CANCELLED'
GROUP BY user_id
HAVING COUNT(*) >= 1
ORDER BY user_id;

-- Expected result:
-- user_id = 1: 2 don hop le
-- user_id = 2: 1 don hop le
-- Expected row count: 2

-- Source data verification:
SELECT
    order_id,
    user_id,
    STATUS
FROM tmp_orders
WHERE STATUS <> 'CANCELLED'
ORDER BY user_id, order_id;

-- Expected source rows: 3
-- Actual result: PASS

-- ============================================
-- 3. QUERY 3: USERS WITH AT LEAST 2 ORDERS
-- Muc tieu: Tim user co tu 2 don hang tro len
-- ============================================

SELECT
    user_id,
    COUNT(*) AS total_orders
FROM tmp_orders
GROUP BY user_id
HAVING COUNT(*) >= 2
ORDER BY user_id;

-- Expected result:
-- user_id = 1: 3 don hang
-- Expected row count: 1

-- Source data verification:
SELECT
    order_id,
    user_id,
    STATUS
FROM tmp_orders
WHERE user_id = 1
ORDER BY order_id;

-- Expected source rows: 3
-- Actual result: PASS 

-- ============================================
-- 4. DAY 32: DEFINITION OF DONE (DoD)
-- ============================================

-- Expected row counts:
-- Query 1: 3 rows
-- Query 2: 2 rows
-- Query 3: 1 row

-- Source data verification:
-- Query 1: Verified against tmp_orders
-- Query 2: Verified against tmp_orders (exclude CANCELLED)
-- Query 3: Verified against tmp_orders (user_id = 1)

-- Test results:
-- Query 1: PASS
-- Query 2: PASS
-- Query 3: PASS
-- Source data verification: PASS

-- Final status: DAY 32 COMPLETED