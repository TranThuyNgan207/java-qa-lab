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