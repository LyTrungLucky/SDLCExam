# Thiết kế Console — Quản lý Sinh viên (Java thuần)

> Java thuần, chạy console trên `ConsoleApp.main()`. Dữ liệu lưu trong LinkedHashMap.
> Thiết kế theo nguyên tắc SOLID, tách biệt trách nhiệm từng lớp.

---

## 1. Cấu trúc thư mục

```
student-management/
└── src/
    └── com/
        └── company/
            └── studentmgmt/
                ├── model/
                │   ├── Student.java           # Class dữ liệu sinh viên (citizenId là final)
                │   └── Gender.java            # Enum: MALE, FEMALE, OTHER
                ├── validator/
                │   └── StudentValidator.java  # Kiểm tra dữ liệu — tách riêng (SRP)
                ├── repository/
                │   ├── StudentRepository.java # Interface — khai báo thao tác dữ liệu
                │   └── InMemoryStudentRepository.java  # Lưu trong LinkedHashMap
                ├── service/
                │   └── StudentService.java    # Business logic — gọi Validator + Repository
                └── ui/
                    └── ConsoleApp.java        # Entry point — menu console
```

**Tổng cộng: 7 file Java.**

---

## 2. Quy tắc đặt tên

| Loại | Quy tắc | Ví dụ |
|---|---|---|
| Package | lowercase, dấu chấm | `com.company.studentmgmt.service` |
| Class / Interface | PascalCase | `StudentService`, `StudentRepository` |
| Method | camelCase | `addStudent()`, `findById()` |
| Variable | camelCase | `studentList`, `scanner` |
| Hằng số | UPPER_SNAKE_CASE | `CITIZEN_ID_REGEX` |
| Enum value | UPPER_CASE | `MALE`, `FEMALE`, `OTHER` |
| File Java | trùng tên class | `Student.java`, `ConsoleApp.java` |

---

## 3. Mô hình dữ liệu và ràng buộc

### 3.1. Cấu trúc dữ liệu

| Trường | Kiểu | Bắt buộc | Mô tả |
|---|---|---|---|
| citizenId | String (final) | ✅ | Mã định danh công dân — không thay đổi được |
| fullName | String | ✅ | Họ và tên đầy đủ |
| birthDate | LocalDate | ✅ | Ngày sinh |
| gender | Gender | ✅ | Giới tính (enum) |

### 3.2. Ràng buộc dữ liệu

| Trường | Ràng buộc | Quy tắc | Thông báo lỗi |
|---|---|---|---|
| **citizenId** | NOT_NULL | Không được để trống | "CCCD phải gồm đúng 12 chữ số." |
| | FORMAT | Đúng 12 chữ số (regex: `^\d{12}$`) | "CCCD phải gồm đúng 12 chữ số." |
| | UNIQUE | Không trùng với sinh viên khác | "CCCD đã tồn tại: {id}" |
| **fullName** | NOT_NULL | Không được để trống | "Họ tên không được để trống." |
| **birthDate** | NOT_NULL | Không được để trống | "Ngày sinh phải nhỏ hơn ngày hiện tại." |
| | NOT_FUTURE | Phải nhỏ hơn ngày hôm nay | "Ngày sinh phải nhỏ hơn ngày hiện tại." |
| **gender** | NOT_NULL | Không được để trống | "Giới tính không hợp lệ." |
| | ENUM_VALUE | Chỉ nhận: MALE, FEMALE, OTHER | "Giới tính không hợp lệ." |

### 3.3. Ràng buộc nghiệp vụ

| # | Quy tắc | Mô tả |
|---|---|---|
| BR-01 | citizenId là khóa chính | Mỗi sinh viên có một citizenId duy nhất |
| BR-02 | citizenId không thay đổi | Đảm bảo bởi `final` field — compiler ngăn chặn sửa đổi |
| BR-03 | Tìm kiếm không phân biệt hoa/thường | Tìm theo tên hoặc citizenId không phân biệt chữ hoa/thường |

---

## 4. Chức năng

| # | Chức năng | Input | Output | Kiểm tra |
|---|---|---|---|---|
| 1 | Thêm | citizenId, fullName, birthDate, gender | "Thêm sinh viên thành công." hoặc lỗi | CCCD 12 số, không trùng, ngày sinh < hôm nay |
| 2 | Xem tất cả | — | In danh sách tất cả sinh viên | — |
| 3 | Tìm / Lọc | Chọn kiểu: CCCD / Tên / Giới tính + input | In danh sách sinh viên khớp | — |
| 4 | Sửa | citizenId + thông tin mới | "Cập nhật thành công." hoặc lỗi | citizenId phải tồn tại |
| 5 | Xóa | citizenId | "Xóa sinh viên thành công." hoặc lỗi | citizenId phải tồn tại |

---

## 5. Cách chia class & trách nhiệm

```
┌─────────────────────────────────────────────────────────────────┐
│  ConsoleApp.java (ui/)                                          │
│  → Menu console: hiển thị lựa chọn, nhận input, in kết quả      │
│  → Chứa main() — entry point                                    │
│  → KHÔNG chứa logic xử lý                                       │
│  → SOLID: S (Single Responsibility - chỉ lo giao diện console) │
├─────────────────────────────────────────────────────────────────┤
│  StudentService.java (service/)                                 │
│  → Gọi Validator để kiểm tra dữ liệu, gọi Repository            │
│  → KHÔNG biết dữ liệu lưu ở đâu (LinkedHashMap hay database)    │
│  → SOLID: S (chỉ lo business logic), D (phụ thuộc interface)   │
├─────────────────────────────────────────────────────────────────┤
│  StudentValidator.java (validator/)                             │
│  → Kiểm tra dữ liệu sinh viên theo ràng buộc                    │
│  → Tách riêng để dễ test, dễ tái sử dụng                        │
│  → SOLID: S (chỉ lo validate)                                   │
├─────────────────────────────────────────────────────────────────┤
│  StudentRepository.java (interface, repository/)                │
│  → Khai báo: save, findById, findAll, deleteById                │
│  → KHÔNG chứa logic nghiệp vụ                                   │
│  → SOLID: O (mở rộng), I (interface segregation), D (phụ thuộc)│
├─────────────────────────────────────────────────────────────────┤
│  InMemoryStudentRepository.java (repository/)                   │
│  → Cài đặt Repository bằng LinkedHashMap                        │
│  → Tìm theo citizenId nhanh O(1), giữ thứ tự chèn              │
│  → SOLID: S (chỉ lo lưu trữ), L (thay thế được interface)      │
├─────────────────────────────────────────────────────────────────┤
│  Student.java (model/)                                          │
│  → Class dữ liệu sinh viên                                      │
│  → citizenId là final — không thay đổi được (BR-02)            │
│  → Chỉ chứa field, getter/setter, toString                      │
│  → SOLID: S (chỉ chứa data)                                     │
├─────────────────────────────────────────────────────────────────┤
│  Gender.java (model/)                                           │
│  → Enum giới tính: MALE, FEMALE, OTHER                          │
│  → Dùng cho field gender trong Student                          │
│  → SOLID: S (chỉ chứa hằng enum)                                │
└─────────────────────────────────────────────────────────────────┘
```

**Nguyên tắc:** ui → service → repository. Tầng trên gọi tầng dưới, không gọi ngược. Validator được Service gọi để kiểm tra dữ liệu.

### Design Patterns áp dụng

| Pattern | Áp dụng ở đâu | Giải thích |
|---|---|---|
| **Layered Architecture** | Toàn bộ cấu trúc | 4 tầng: ui → service → validator/repository → model |
| **Repository Pattern** | StudentRepository + InMemoryStudentRepository | Tách logic truy cập dữ liệu khỏi business logic |
| **Dependency Injection** | StudentService nhận Repository + Validator | Service nhận qua constructor, không tự tạo |
| **Optional Pattern** | findById() trả về Optional | Tránh NullPointerException, buộc xử lý case không tìm thấy |

## 6. Data Flow Diagram (DFD)

Có thư mục riêng chứa ảnh

---

## 7. Sequence Diagram

Có thư mục riêng chứa ảnh

---

## 8. Wireframe

Link: https://www.figma.com/design/99qXpX9ji5vOAGocDvqP70/Untitled?node-id=0-1&t=Puy0KPMu6r2uM02c-1 

## 9. Luồng chạy tổng quát

```
1. ConsoleApp.main() chạy
2. Tạo InMemoryStudentRepository
3. Tạo StudentValidator
4. Tạo StudentService(repository, validator) — Dependency Injection
5. Tạo ConsoleApp(service)
6. Vòng lặp:
   a. In menu
   b. Nhận lựa chọn (1-5, 0)
   c. Gọi Service tương ứng
      → Service gọi Validator → gọi Repository → LinkedHashMap
   d. In kết quả
   e. Lặp lại cho đến khi chọn 0
7. Thoát chương trình
```

---

## 10. Cách biên dịch và chạy

```bash
cd student-management
javac -d out -sourcepath src src/com/company/studentmgmt/ui/ConsoleApp.java
java -cp out com.company.studentmgmt.ui.ConsoleApp
```
