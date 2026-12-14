# Báo cáo áp dụng SDLC vào bài Quản lý thông tin Sinh viên

**SDLC Framework Version**: 7.0.0
**Status**: ACTIVE
**Owner**: developer
**Consumer**: Người mới học SDLC, người đánh giá bài tập
**Review by**: 2026-12-21

---

## 1. SDLC là gì? (Giải thích cho người mới)

**SDLC** = **Software Development Life Cycle** = **Vòng đời phát triển phần mềm**.

Nói đơn giản: SDLC là một **quy trình có thứ tự** giúp bạn xây dựng phần mềm một cách **bài bản**, thay vì code ngay lập tức rồi mới nghĩ đến thiết kế hay tài liệu.

### Tại sao cần SDLC?

Không có SDLC, nhiều người sẽ:
- Code ngay mà không biết rõ cần làm gì → làm sai, phải làm lại.
- Không viết tài liệu → sau này không ai hiểu code làm gì.
- Không viết test → không biết code có chạy đúng không.
- Không có cấu trúc project → mỗi người làm một kiểu.

Có SDLC, bạn sẽ:
- **Biết rõ vấn đề** trước khi code (Stage 00).
- **Liệt kê yêu cầu** cụ thể (Stage 01).
- **Thiết kế trước** rồi mới code (Stage 02).
- **Viết test** để chứng minh code đúng (Stage 05).
- **Tài liệu đầy đủ** để người khác hiểu.

---

## 2. Framework công ty đang dùng: SEF Version 7

Công ty dùng **SEF (SDLC Enterprise Framework) version 7** — một framework mã nguồn mở, kết hợp với **MTS-DevKit** (policy repo nội bộ).

### Điểm cốt lõi của SEF v7

#### 2.1. Mười Stage (10 câu hỏi)

SEF v7 có **10 stage**, mỗi stage là **một câu hỏi** cần trả lời, không phải một giai đoạn trên lịch. Một thay đổi nhỏ chỉ cần trả lời lại những câu hỏi nó ảnh hưởng.

| # | Stage | Câu hỏi | Tài liệu |
|---|---|---|---|
| 00 | FOUNDATION | **Tại sao xây?** Vấn đề có thật không? | Problem statement |
| 01 | PLANNING | **Làm gì?** Yêu cầu cụ thể là gì? | Requirements |
| 02 | DESIGN | **Làm như thế nào?** Kiến trúc ra sao? | ADR, Spec |
| 03 | INTEGRATE | **Kết nối với hệ thống nào?** | API contracts |
| 04 | BUILD | **Code có đúng không?** | Source code |
| 05 | TEST | **Có hoạt động đúng không?** | Test plan, test results |
| 06 | DEPLOY | **Triển khai an toàn không?** | Deployment guide |
| 07 | OPERATE | **Chạy ổn định không?** | Monitoring, incidents |
| 08 | COLLABORATE | **Nhóm làm việc hiệu quả không?** | Sprint records |
| 09 | GOVERN | **Có tuân thủ quy định không?** | Audit trail |

> **Quan trọng**: Stages không phải waterfall. Bạn có thể quay lại stage trước nếu cần. Ví dụ: test fail (Stage 05) → quay lại design (Stage 02) để sửa.

#### 2.2. Bốn Tier rủi ro

SEF phân loại project theo **rủi ro**, không theo số người:

| Tier | Đặc điểm | Ví dụ |
|---|---|---|
| **LITE** | Sandbox, không production, không dữ liệu thật | Bài tập, proof of concept |
| **STANDARD** | Người dùng nội bộ, có thể rollback dễ | Internal tool |
| **PROFESSIONAL** | Người dùng bên ngoài, có migration database | Reporting service |
| **ENTERPRISE** | Có tiền, PII, hợp đồng, không thể undo | Payment system |

> **Bài này**: Tier **LITE** — chỉ là bài tập, không deploy production, không có dữ liệu thật.

#### 2.3. Ba lớp luật (Rules)

| Lớp | Nghĩa | Khi fail |
|---|---|---|
| **MACHINE** | Kiểm tra tự động, deterministic | **Chặn** (không cho merge) |
| **REVIEW** | Người được chỉ định review | Gắn cờ, không chặn |
| **ADVISORY** | Gợi ý, đếm số lần vi phạm | Đếm, có deadline sửa |

> **Bài này**: Vì là LITE tier, không cần CI/CD pipeline, nên không áp dụng MACHINE gates. Nhưng vẫn tuân thủ quy trình stage-by-stage.

#### 2.4. Bốn tài sản sở hữu

SEF nói bạn chỉ cần sở hữu 4 thứ, mọi thứ khác có thể "thuê":

| Tài sản | Là gì | Ví dụ trong bài này |
|---|---|---|
| **Policy** | Quy tắc, tiers, rules | Tier LITE, requirements |
| **Repo knowledge** | Ngữ cảnh domain | AGENTS.md, README.md |
| **Runnable gates** | Script kiểm tra | Maven test (`mvn test`) |
| **Eval set** | Bộ test cố định | 30 unit/integration tests |

> Mọi thứ khác (Java, Spring Boot, Maven, SQLite) là "đi thuê" — dùng công cụ có sẵn, không cần tự xây.

---

## 3. Áp dụng SDLC vào bài này như thế nào?

### 3.1. Stage 00 — FOUNDATION (Tại sao xây?)

**Câu hỏi**: Vấn đề có thật không? Tại sao cần xây?

**Tài liệu**: `docs/00-foundation/01-problem-statement.md`

**Nội dung**:
- **Vấn đề**: Cần hệ thống quản lý thông tin sinh viên (họ tên, ngày sinh, CCCD, giới tính).
- **Business case**: Thay thế quản lý bằng giấy tờ/spreadsheet → giảm sai sót, tra cứu nhanh.
- **Phạm vi**: CRUD + tìm kiếm. Không có auth, không production.
- **Out of scope**: Quản lý điểm, lịch học, học phí.

> **Tại sao stage này quan trọng?** Nếu không rõ vấn đề, bạn có thể xây thứ không ai cần. Stage 00 buộc bạn phải trả lời "tại sao" trước khi "làm gì".

---

### 3.2. Stage 01 — PLANNING (Làm gì?)

**Câu hỏi**: Yêu cầu cụ thể là gì?

**Tài liệu**: `docs/01-planning/01-requirements.md`

**Nội dung**:
- **10 Requirements** với Acceptance Criteria (AC) dạng Given/When/Then:

| # | Requirement | AC id | Acceptance criterion |
|---|---|---|---|
| R1 | Tạo sinh viên | AC-0001-1 | GIVEN dữ liệu hợp lệ WHEN POST /api/students THEN 201 Created |
| R2 | CCCD trùng | AC-0001-2 | GIVEN CCCD đã tồn tại WHEN POST THEN 409 Conflict |
| R3 | Thiếu trường | AC-0001-3 | GIVEN thiếu họ tên WHEN POST THEN 400 Bad Request |
| ... | ... | ... | ... |

- **Data Model**: Bảng Student với 5 fields (id, hoTen, ngaySinh, cccd, gioiTinh).
- **Non-functional**: Response time < 200ms, test coverage >= 80%.
- **Tier**: LITE.

> **Tại sao stage này quan trọng?** Requirements là "hợp đồng" giữa bạn và người dùng (hoặc giữa bạn và chính bạn sau này). Mỗi requirement có AC rõ ràng → biết khi nào là "done".

---

### 3.3. Stage 02 — DESIGN (Làm như thế nào?)

**Câu hỏi**: Kiến trúc ra sao? Quyết định kỹ thuật gì?

**Tài liệu**:
- `docs/02-design/01-ADRs/ADR-001-tech-stack.md` — Chọn tech stack.
- `docs/02-design/01-ADRs/ADR-002-api-design.md` — Thiết kế API.

**ADR-001: Tech Stack**
- **Quyết định**: Java Spring Boot + SQLite + Maven.
- **Lý do**: Java (theo yêu cầu), Spring Boot (phổ biến, cấu trúc rõ), SQLite (không cần cài DB riêng).
- **Alternatives rejected**: JDBC thuần (quá nhiều boilerplate), MySQL (cần cài đặt), Quarkus (ít tài liệu tiếng Việt).

**ADR-002: API Design**
- **Endpoints**: POST/GET/PUT/DELETE /api/students, GET /api/students/search.
- **Response format**: JSON nhất quán (success và error).
- **Validation rules**: CCCD 12 số, ngày sinh không tương lai, họ tên không blank.

> **Tại sao stage này quan trọng?** Thiết kế trước giúp bạn không code rồi mới nghĩ "ủa, sao không dùng cách kia?". ADR (Architecture Decision Record) ghi lại **tại sao** chọn cách này, để sau này không phải giải thích lại.

---

### 3.4. Stage 04 — BUILD (Code)

**Câu hỏi**: Code có đúng theo thiết kế không?

**Tài liệu**: `docs/04-build/01-build-guide.md`

**Source code**:
```
src/main/java/com/studentmanagement/
├── model/          # Student.java, GioiTinh.java
├── repository/     # StudentRepository.java (JPA)
├── service/        # StudentService.java (business logic)
├── controller/     # StudentController.java (REST API)
├── dto/            # StudentDTO.java, ErrorResponse.java
└── exception/      # GlobalExceptionHandler.java + 3 custom exceptions
```

**Kiến trúc 3 layers**:
1. **Controller** → nhận HTTP request, gọi Service.
2. **Service** → business logic, validation, gọi Repository.
3. **Repository** → truy cập database (JPA).

> **Tại sao chia layer?** Mỗi layer có trách nhiệm riêng → dễ test, dễ thay đổi. Ví dụ: muốn đổi database thì chỉ sửa Repository, không động vào Service hay Controller.

**Conventions**:
- Mỗi source file có header: `// Purpose: ...` và `// Design: docs/...` (theo SEF documentation standard).
- Validation dùng Jakarta Bean Validation annotations (`@NotBlank`, `@Pattern`, `@NotNull`).
- Error handling tập trung ở `GlobalExceptionHandler` → trả về JSON nhất quán.

---

### 3.5. Stage 05 — TEST (Có hoạt động đúng không?)

**Câu hỏi**: Code có đúng theo requirements không?

**Tài liệu**: `docs/05-test/01-test-plan.md`

**30 Tests** (tất cả pass ✅):

| Test Suite | Số tests | Loại | Mục đích |
|---|---|---|---|
| StudentServiceTest | 12 | Unit test (mocked) | Test business logic |
| StudentControllerTest | 11 | Integration test (MockMvc) | Test REST API endpoints |
| StudentRepositoryTest | 7 | Repository test (H2) | Test data access |

**Ví dụ test mapping với AC**:
```java
// AC-0001-1: Create student with valid data
@Test
void createStudent_validData_returnsStudent() {
    when(studentRepository.existsByCccd("001234567890")).thenReturn(false);
    when(studentRepository.save(any(Student.class))).thenReturn(validStudent);

    Student result = studentService.createStudent(validDTO);

    assertNotNull(result);
    assertEquals("Nguyen Van An", result.getHoTen());
}
```

> **Tại sao test quan trọng?** Test là "bằng chứng" code đúng. Không có test, bạn chỉ "tin" code chạy đúng. Có test, bạn **chứng minh** được.

**Test environment**:
- Production: SQLite (file-based).
- Test: H2 in-memory (nhanh, không cần file).

---

## 4. Cấu trúc project theo SEF

```
student-management/
├── docs/                          # Tài liệu SDLC (theo SEF project-structure)
│   ├── 00-foundation/             # Stage 00: Problem statement
│   ├── 01-planning/               # Stage 01: Requirements
│   ├── 02-design/                 # Stage 02: ADRs
│   │   └── 01-ADRs/
│   ├── 04-build/                  # Stage 04: Build guide
│   ├── 05-test/                   # Stage 05: Test plan
│   └── 08-collaborate/            # Stage 08: Báo cáo này
├── src/
│   ├── main/java/                 # Source code
│   │   └── com/studentmanagement/
│   │       ├── model/
│   │       ├── repository/
│   │       ├── service/
│   │       ├── controller/
│   │       ├── dto/
│   │       └── exception/
│   └── test/java/                 # Tests
│       └── com/studentmanagement/
│           ├── service/
│           ├── controller/
│           └── repository/
├── pom.xml                        # Maven configuration
├── README.md                      # Project overview
├── AGENTS.md                      # Agent context (SEF standard)
└── .gitignore                     # Git ignore rules
```

> **Tại sao cấu trúc này?** SEF quy định `docs/00-09/` để mỗi stage có folder riêng. Người mới mở repo biết ngay tài liệu nằm ở đâu. Code tách riêng `src/main/` và `src/test/` theo convention của Java/Maven.

---

## 5. Quy trình làm việc (Step-by-step cho người mới)

### Bước 1: Hiểu vấn đề (Stage 00)
- Đọc `docs/00-foundation/01-problem-statement.md`.
- Trả lời: "Mình đang giải quyết vấn đề gì? Ai dùng? Giá trị là gì?"

### Bước 2: Liệt kê yêu cầu (Stage 01)
- Đọc `docs/01-planning/01-requirements.md`.
- Mỗi requirement có AC (Acceptance Criterion) → biết khi nào là "done".

### Bước 3: Thiết kế (Stage 02)
- Đọc ADRs trong `docs/02-design/01-ADRs/`.
- Hiểu **tại sao** chọn tech stack này, API design này.

### Bước 4: Code (Stage 04)
- Đọc source code trong `src/main/java/`.
- Mỗi file có header `// Purpose:` và `// Design:` → biết file làm gì và implement design nào.

### Bước 5: Test (Stage 05)
- Chạy `mvn test` → 30 tests pass.
- Đọc `docs/05-test/01-test-plan.md` để biết test nào cover requirement nào.

### Bước 6: Build & Run
```bash
mvn clean package    # Build
mvn spring-boot:run  # Chạy application (http://localhost:8080)
```

---

## 6. Bài học rút ra

### 6.1. Thiết kế trước, code sau
- Không code ngay → tránh phải refactor nhiều.
- ADR ghi lại quyết định → sau này không phải giải thích lại.

### 6.2. Test là bằng chứng, không phải hình thức
- 30 tests cover 10 requirements → mỗi requirement có ít nhất 1 test.
- Test fail → biết ngay code sai ở đâu.

### 6.3. Tài liệu ngắn gọn, có cấu trúc
- Mỗi tài liệu ≤ 1 trang A4 (theo SEF: ≤ 150 lines).
- Header chuẩn: Owner, Consumer, Review by → biết ai chịu trách nhiệm.

### 6.4. Tier quyết định mức độ rigor
- LITE tier → không cần CI/CD, không cần auth, không cần production deploy.
- Nếu là ENTERPRISE tier → cần nhiều gates hơn, review nghiêm hơn, rollback plan, v.v.

---

## 7. Kết luận

Bài này minh hoạ **quy trình SDLC đầy đủ** từ ý tưởng → code → test, tuân thủ framework SEF v7 của công ty.

**Kết quả**:
- ✅ 10 requirements được implement.
- ✅ 30 tests pass (100%).
- ✅ Tài liệu đầy đủ theo SEF standards.
- ✅ Code có cấu trúc rõ ràng (3 layers).
- ✅ Có thể build và chạy ngay (`mvn spring-boot:run`).

**Để chạy project**:
```bash
cd student-management
mvn clean package
mvn spring-boot:run
# Open http://localhost:8080/api/students
```

**Để xem tài liệu**:
- Problem statement: `docs/00-foundation/01-problem-statement.md`
- Requirements: `docs/01-planning/01-requirements.md`
- ADRs: `docs/02-design/01-ADRs/`
- Test plan: `docs/05-test/01-test-plan.md`

---

## 8. Tài liệu tham khảo

- SEF v7: https://github.com/Minh-Tam-Solution/SDLC-Enterprise-Framework
- MTS-DevKit: https://github.com/Minh-Tam-Solution/MTS-DevKit (private)
- Spring Boot: https://spring.io/projects/spring-boot
- Maven: https://maven.apache.org/
