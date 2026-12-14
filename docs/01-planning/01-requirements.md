# Requirements — Quản lý thông tin Sinh viên

**SDLC Framework Version**: 7.0.0
**Status**: ACTIVE
**Owner**: developer
**Consumer**: developer, tester, reviewer
**Review by**: 2026-12-21

## Scope

### In scope
- CRUD thông tin sinh viên qua REST API.
- Tìm kiếm sinh viên theo họ tên (partial match) và CCCD (exact match).
- Validation dữ liệu đầu vào.

### Out of scope
- Xác thực / phân quyền.
- Quản lý điểm, lịch học.
- UI frontend (chỉ REST API + test bằng curl/Postman).

## Requirements

| # | Requirement | AC id | Acceptance criterion |
|---|---|---|---|
| R1 | Tạo sinh viên mới | AC-0001-1 | GIVEN dữ liệu hợp lệ (họ tên, ngày sinh, CCCD, giới tính) WHEN POST /api/students THEN trả về 201 Created với thông tin sinh viên kèm id |
| R2 | Validation — CCCD trùng | AC-0001-2 | GIVEN CCCD đã tồn tại WHEN POST /api/students THEN trả về 409 Conflict |
| R3 | Validation — trường bắt buộc | AC-0001-3 | GIVEN thiếu họ tên hoặc CCCD WHEN POST /api/students THEN trả về 400 Bad Request |
| R4 | Xem danh sách sinh viên | AC-0002-1 | GIVEN có N sinh viên trong DB WHEN GET /api/students THEN trả về 200 với danh sách N sinh viên |
| R5 | Xem chi tiết sinh viên | AC-0003-1 | GIVEN sinh viên có id=X WHEN GET /api/students/{id} THEN trả về 200 với thông tin sinh viên; nếu không tìm thấy trả về 404 |
| R6 | Cập nhật sinh viên | AC-0004-1 | GIVEN sinh viên tồn tại WHEN PUT /api/students/{id} với dữ liệu hợp lệ THEN trả về 200 với thông tin đã cập nhật |
| R7 | Xoá sinh viên | AC-0005-1 | GIVEN sinh viên có id=X WHEN DELETE /api/students/{id} THEN trả về 204 No Content; GET sau đó trả về 404 |
| R8 | Tìm kiếm theo tên | AC-0006-1 | GIVEN sinh viên có tên "Nguyễn Văn An" WHEN GET /api/students/search?name=Nguyen THEN trả về danh sách chứa sinh viên đó |
| R9 | Tìm kiếm theo CCCD | AC-0007-1 | GIVEN CCCD="001234567890" WHEN GET /api/students/search?cccd=001234567890 THEN trả về đúng 1 sinh viên |
| R10 | Validation — ngày sinh hợp lệ | AC-0001-4 | GIVEN ngày sinh là ngày trong tương lai WHEN POST /api/students THEN trả về 400 Bad Request |

## Data Model

| Field | Type | Constraints |
|---|---|---|
| id | Long (auto-increment) | Primary key |
| hoTen | String (255) | Not null |
| ngaySinh | LocalDate | Not null, không được là ngày tương lai |
| cccd | String (12) | Not null, unique, đúng 12 ký tự số |
| gioiTinh | Enum (NAM, NU, KHAC) | Not null |

## Non-functional Requirements

| # | Requirement | AC id | Acceptance criterion |
|---|---|---|---|
| NFR1 | API response time | AC-NFR-1 | 95% requests < 200ms trên máy local |
| NFR2 | Code coverage | AC-NFR-2 | Unit test coverage >= 80% cho service layer |

## Tier

**LITE** — sandbox, không production, không dữ liệu thật, chỉ 1 người dùng (developer).
