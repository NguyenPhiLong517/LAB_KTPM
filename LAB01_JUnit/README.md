# Lab 01 - Kiểm thử đơn vị với JUnit

Project thực hành kiểm thử đơn vị Java bằng JUnit 6, Maven và Apache NetBeans. Nội dung dựa trên bài SOF304 Lab 01.

## Mục tiêu

- Làm quen với unit test và quy trình Arrange - Act - Assert.
- Kiểm tra phương thức Java bằng `@Test` và các lệnh assertion.
- Chạy test với nhiều dữ liệu bằng `@ParameterizedTest`, `@ValueSource` và `@CsvSource`.
- Đọc kết quả PASS/FAIL trong Maven và NetBeans.

## Công nghệ

- Java 17 trở lên
- Apache Maven
- JUnit Jupiter 6.1.1
- Apache NetBeans 25 (hoặc IDE Java tương thích Maven)

## Nội dung project

| Lớp | Nội dung |
|---|---|
| `App` | Kiểm tra số chẵn bằng `isEvenNumber(int)` |
| `TestJUnit` | Test JUnit đầu tiên với `assertEquals` |
| `AppTest` | Test tham số hóa cho số chẵn bằng `@ValueSource` |
| `MathUtils` | Kiểm tra số nguyên tố và tìm số lớn nhất trong ba số |
| `MathUtilsTest` | 15 test tham số hóa cho `isPrime` và `max` |

## Cấu trúc thư mục

```text
LAB01_JUnit/
├── pom.xml
└── src/
    ├── main/java/fpoly/
    │   ├── App.java
    │   └── MathUtils.java
    └── test/java/fpoly/
        ├── AppTest.java
        ├── MathUtilsTest.java
        └── TestJUnit.java
```

## Chạy bằng NetBeans

1. Mở NetBeans, chọn **File → Open Project**.
2. Chọn thư mục `LAB01_JUnit` có chứa `pom.xml`.
3. Chờ Maven tải dependencies nếu đây là lần mở đầu tiên.
4. Nhấp phải project và chọn **Test** (hoặc **Run → Test Project**).
5. Xem cửa sổ **Output**. Kết quả mong đợi là 18 test pass và `BUILD SUCCESS`.

Để chạy riêng một lớp test, mở lớp trong `Test Packages → fpoly`, nhấp phải file và chọn **Test File**. Tùy cấu hình Maven/NetBeans, thao tác này có thể vẫn chạy toàn bộ test của project.

## Chạy bằng dòng lệnh

Mở terminal tại thư mục chứa `pom.xml`, chạy:

```bash
mvn test
```

## Dữ liệu kiểm thử

- `AppTest`: số chẵn 2 và 4, mong đợi `true`.
- `MathUtilsTest`: 5 số nguyên tố, 5 trường hợp không nguyên tố và 5 bộ dữ liệu tìm `max`.
- `TestJUnit`: kiểm tra chuỗi mong đợi bằng `assertEquals`.

Tổng số lượt chạy của project: **18** (2 + 15 + 1). Test thành công khi `Failures: 0` và Maven báo `BUILD SUCCESS`.
