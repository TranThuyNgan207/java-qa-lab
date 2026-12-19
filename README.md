# Java QA Automation Lab

Dự án thực hành kiểm thử tự động với Java và JUnit 5 (Tuần 2 & Tuần 3: Toán tử, Điều kiện biên, Vòng lặp, Xử lý ngoại lệ & Tái hiện lỗi).

## 1. Clone dự án về máy

```bash
git clone <link-repository-github-cua-ban>
cd java-qa-lab
mvn clean test
mvn package
```

## Week 03 Review (23/11/2026 - 28/11/2026)

- **Completed:**
  - Conditional logic (`if/else`, `switch`) & date boundary validation (`DateValidator`).
  - Loops (`for`, `while`) & off-by-one prevention (`LoopMath`).
  - String manipulation & base conversion (`BaseConverter`).
  - Array boundary safety & exception handling without swallowing errors (`SafeArrayReader`).
  - Defect reproduction & regression testing: Fail before patch -> Pass after patch (`BuggyLab`).
- **Evidence:**
  - All JUnit 5 test suites passing via `mvn clean test`.
  - Behavior-driven test method naming (`should<Result>_When<Condition>`).
  - Defect notes documented in `docs/bug-notes.md`.
- **Blocked items:** None.

## Review Thứ 7 (05/12/2026)

### 1. Ví dụ so sánh `String` bằng `==` dễ gây bug

- Toán tử `==` so sánh địa chỉ tham chiếu trong bộ nhớ, còn `.equals()` / `Objects.equals()` so sánh nội dung chuỗi.
- Khi dữ liệu đến từ API/DB (`new String("QA")`), địa chỉ bộ nhớ khác với chuỗi literal `"QA"` trong String Pool nên dùng `==` sẽ trả về `false` sai nghiệp vụ.

### 2. Hợp đồng `equals()` và `hashCode()`

- Khi override `equals()` để xác định hai đối tượng bằng nhau về mặt nghiệp vụ (ví dụ cùng `maSinhVien`), cần override kèm `hashCode()` theo cùng thuộc tính đó để `HashSet` / `HashMap` tìm kiếm và chống trùng chính xác.

### 3. Chốt DoD cuối Thứ 7

- Toàn bộ JUnit test trong `java-qa-lab` (`66/66`) chạy pass không lỗi.
- Rà soát sạch secret/token/mật khẩu; không còn thay đổi chưa commit.
- Mục `BLOCKED` (nếu có): chưa có mục nào bị chặn.

## Cấu hình Timezone mặc định

- Múi giờ mặc định của hệ thống: 'Asia/Ho_Chi_Minh' (UTC+7)

## SQL Database Testing Review (15/12/2026 - 19/12/2026)

- **Database:** `qa_lab` (MariaDB 10.11.16)
- **Nội dung đã kiểm chứng:**
  - `DONE`: Khôi phục sạch 3 bảng `users`, `orders`, `order_items` từ `sql/01_schema.sql`.
  - `DONE`: Nạp lại 20 user mẫu từ `sql/03_users_seed_queries.sql` (`tong_so_dong = 20`, `so_email_khac_nhau = 20`, index `email` hoạt động).
  - `DONE`: Chạy lại bộ review trong `sql/05_week_review.sql` (nạp 4 `orders` mẫu, đối soát `TABLE_CONSTRAINTS`, `COUNT`/`COUNT(email)`, email trùng, `DISTINCT`, `AND/OR`, `IS NULL`/`= NULL`, `ORDER BY` + `LIMIT`, hàm tổng hợp).
  - `DONE`: Kiểm thử lỗi `1452` (FK sai), `1048` (`email NULL`) và `1451` (xóa user còn đơn) trong `START TRANSACTION`/`ROLLBACK`; sau `ROLLBACK` vẫn còn nguyên 20 `users` và 4 `orders`.
  - `DONE`: Lưu 6 ảnh chứng cứ tại `evidence/sql-week-2026-12-19/` (`01_table_constraints.png` → `06_rollback_orders_4.png`).
- **Mục còn BLOCKED:** Không có. _(Nếu còn bài/file nào ở Ngày 28–30 chưa hoàn tất, ghi rõ tại đây kèm lý do.)_
