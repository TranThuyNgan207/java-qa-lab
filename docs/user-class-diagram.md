# Class Diagram - User Model

```text
+--------------------------------------------------+
|                       User                       |
+--------------------------------------------------+
| - name: String                                   |
| - email: String                                  |
| - age: int                                       |
+--------------------------------------------------+
| + User(name: String, email: String, age: int)    |
| + getName(): String                              |
| + setName(name: String): void                    |
| + getEmail(): String                             |
| + setEmail(email: String): void                  |
| + getAge(): int                                  |
| + setAge(age: int): void                         |
+--------------------------------------------------+