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
* Toán tử `==` so sánh địa chỉ tham chiếu trong bộ nhớ, còn `.equals()` / `Objects.equals()` so sánh nội dung chuỗi.
* Khi dữ liệu đến từ API/DB (`new String("QA")`), địa chỉ bộ nhớ khác với chuỗi literal `"QA"` trong String Pool nên dùng `==` sẽ trả về `false` sai nghiệp vụ.

### 2. Hợp đồng `equals()` và `hashCode()`
* Khi override `equals()` để xác định hai đối tượng bằng nhau về mặt nghiệp vụ (ví dụ cùng `maSinhVien`), cần override kèm `hashCode()` theo cùng thuộc tính đó để `HashSet` / `HashMap` tìm kiếm và chống trùng chính xác.

### 3. Chốt DoD cuối Thứ 7
* Toàn bộ JUnit test trong `java-qa-lab` (`66/66`) chạy pass không lỗi.
* Rà soát sạch secret/token/mật khẩu; không còn thay đổi chưa commit.
* Mục `BLOCKED` (nếu có): chưa có mục nào bị chặn.

## Cấu hình Timezone mặc định
- Múi giờ mặc định của hệ thống: 'Asia/Ho_Chi_Minh' (UTC+7)