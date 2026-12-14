---
adr_id: ADR-002
adr_name: "REST API design cho Student Management"
adr_version: "1.0.0"
status: accepted
sdlc_framework: "7.0.0"
tier: LITE
stage: "02"
owner: developer
created: 2026-12-14
last_updated: 2026-12-14
related_adrs: [ADR-001]
supersedes: null
---

# ADR-002: REST API Design

## Context

Cần thiết kế REST API cho CRUD sinh viên. API phải rõ ràng, tuân thủ HTTP semantics, dễ test.

## Decision

### Endpoints

| Method | Path | Description |
|---|---|---|
| POST | /api/students | Tạo sinh viên mới |
| GET | /api/students | Lấy danh sách tất cả sinh viên |
| GET | /api/students/{id} | Lấy thông tin 1 sinh viên |
| PUT | /api/students/{id} | Cập nhật thông tin sinh viên |
| DELETE | /api/students/{id} | Xoá sinh viên |
| GET | /api/students/search | Tìm kiếm (query params: name, cccd) |

### Response format

**Success:**
```json
{
  "id": 1,
  "hoTen": "Nguyễn Văn An",
  "ngaySinh": "2000-01-15",
  "cccd": "001234567890",
  "gioiTinh": "NAM"
}
```

**Error:**
```json
{
  "timestamp": "2026-12-14T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "CCCD đã tồn tại",
  "path": "/api/students"
}
```

### Validation rules
- `hoTen`: không null, không blank, max 255 ký tự.
- `ngaySinh`: không null, không được là ngày tương lai.
- `cccd`: không null, đúng 12 ký tự số, unique.
- `gioiTinh`: NAM / NU / KHAC.

## Consequences

### Dễ hơn
- RESTful chuẩn, dễ hiểu, dễ test với curl/Postman.
- JSON response nhất quán.

### Khó hơn
- Không có pagination cho GET /api/students (chấp nhận được vì LITE tier, dữ liệu ít).

## Alternatives rejected

| Alternative | Why rejected |
|---|---|
| GraphQL | Overkill cho CRUD đơn giản |
| gRPC | Không cần performance cao, khó test hơn |
| Server-side rendering (Thymeleaf) | Yêu cầu chỉ cần API, không cần UI |
