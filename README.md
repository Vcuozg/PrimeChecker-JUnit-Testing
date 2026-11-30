# PrimeChecker - JUnit Testing

## 1. Giới thiệu

Dự án xây dựng chương trình Java kiểm tra một số nguyên có phải là số nguyên tố hay không. Chương trình sử dụng vòng lặp và câu lệnh rẽ nhánh để kiểm tra các ước của số cần xét.

Dự án được dùng để thực hành kiểm thử phần mềm bằng **JUnit 5**, tập trung vào hai tiêu chí:

- **Statement Coverage (bao phủ câu lệnh):** bảo đảm các câu lệnh thực thi trong phương thức `isPrime()` được chạy ít nhất một lần.
- **Path Coverage (bao phủ đường đi):** kiểm tra các đường đi chính trong phương thức `isPrime()` với những trường hợp đầu vào khác nhau.

## 2. Chức năng chương trình

Phương thức `isPrime(int number)` trả về:

- `false` nếu `number <= 1`.
- `false` nếu tìm thấy một số chia hết cho `number` trong vòng lặp.
- `true` nếu không tìm thấy ước nào và vòng lặp kết thúc.

Phương thức `main()` chạy thử chương trình với các giá trị `1, 2, 4, 7, 9, 13` và in kết quả ra màn hình.

## 3. Công nghệ sử dụng

- Java 17
- Maven
- JUnit 5
- GitHub Actions

## 4. Cấu trúc dự án

```text
PrimeChecker-JUnit-Testing/
├── .github/
│   └── workflows/
│       └── maven.yml
├── src/
│   ├── main/
│   │   └── java/
│   │       └── PrimeChecker.java
│   └── test/
│       └── java/
│           ├── PrimeCheckerStatementTest.java
│           └── PrimeCheckerPathTest.java
├── pom.xml
└── README.md
```

## 5. Chạy chương trình

Yêu cầu máy tính đã cài JDK 17 và Maven.

Mở terminal tại thư mục dự án và chạy:

```bash
mvn compile
```

Chạy chương trình:

```bash
java -cp target/classes PrimeChecker
```

Kết quả dự kiến:

```text
1 khong phai la so nguyen to
2 la so nguyen to
4 khong phai la so nguyen to
7 la so nguyen to
9 khong phai la so nguyen to
13 la so nguyen to
```

## 6. Chạy kiểm thử JUnit

Chạy toàn bộ các ca kiểm thử bằng Maven:

```bash
mvn test
```

### 6.1. Statement Coverage

File: `src/test/java/PrimeCheckerStatementTest.java`

Các ca kiểm thử:

| Đầu vào | Kết quả mong đợi | Mục đích |
|---|---|---|
| 1 | `false` | Kiểm tra nhánh `number <= 1` |
| 4 | `false` | Kiểm tra trường hợp tìm thấy ước trong vòng lặp |
| 2 | `true` | Kiểm tra trường hợp số nguyên tố |

Các ca kiểm thử trên giúp thực thi các câu lệnh chính trong phương thức `isPrime()`.

### 6.2. Path Coverage

File: `src/test/java/PrimeCheckerPathTest.java`

Các ca kiểm thử:

| Đầu vào | Kết quả mong đợi | Đường đi được kiểm tra |
|---|---|---|
| 1 | `false` | Trả về ngay khi số nhỏ hơn hoặc bằng 1 |
| 2 | `true` | Vòng lặp không chạy, trả về `true` |
| 4 | `false` | Tìm thấy ước ngay ở lần kiểm tra đầu tiên |
| 9 | `false` | Tìm thấy ước ở lần kiểm tra sau trong vòng lặp |
| 7 | `true` | Vòng lặp kết thúc mà không tìm thấy ước |

Lưu ý: Với vòng lặp, số lần lặp phụ thuộc vào đầu vào. Các ca kiểm thử trên bao phủ những đường đi tiêu biểu được yêu cầu trong Issue, không khẳng định đã liệt kê mọi đường đi có thể có với mọi số nguyên.

## 7. GitHub Issues

Hai yêu cầu kiểm thử được theo dõi và giải quyết qua GitHub Issues:

- [Issue #1 - Write JUnit tests to achieve statement coverage](https://github.com/Vcuozg/PrimeChecker-JUnit-Testing/issues/1)
- [Issue #2 - Write JUnit tests to achieve path coverage](https://github.com/Vcuozg/PrimeChecker-JUnit-Testing/issues/2)

## 8. Commit

Các commit chính:

- `Create PrimeChecker.java` - tạo chương trình kiểm tra số nguyên tố.
- `Add Maven configuration for JUnit 5` - thêm cấu hình Maven và JUnit 5.
- `Add JUnit tests for statement coverage - issue #1` - giải quyết Issue #1.
- `Add JUnit tests for path coverage - issue #2` - giải quyết Issue #2.
- `Add GitHub Actions workflow to run JUnit tests` - thiết lập tự động chạy kiểm thử.

## 9. Tự động kiểm thử bằng GitHub Actions

Workflow tại `.github/workflows/maven.yml` được cấu hình để chạy lệnh `mvn --batch-mode test` khi có `push` lên nhánh `main` hoặc khi tạo `pull request` hướng vào nhánh `main`.

Có thể xem trạng thái chạy tại tab [Actions](https://github.com/Vcuozg/PrimeChecker-JUnit-Testing/actions).

---

**Repository:** https://github.com/Vcuozg/PrimeChecker-JUnit-Testing
