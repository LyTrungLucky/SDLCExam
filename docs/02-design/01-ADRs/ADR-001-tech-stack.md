---
adr_id: ADR-001
adr_name: "Chọn Java Spring Boot + SQLite cho bài tập SDLC"
adr_version: "1.0.0"
status: accepted
sdlc_framework: "7.0.0"
tier: LITE
stage: "02"
owner: developer
created: 2026-12-14
last_updated: 2026-12-14
related_adrs: []
supersedes: null
---

# ADR-001: Chọn Java Spring Boot + SQLite

## Context

Cần chọn tech stack cho bài tập Quản lý thông tin Sinh viên, tuân thủ SDLC. Yêu cầu:
- Ngôn ngữ: Java (theo yêu cầu của người dùng).
- Đơn giản, dễ chạy, không cần cài database riêng.
- Phù hợp minh hoạ quy trình SDLC (có cấu trúc rõ ràng, test được).

## Decision

Sử dụng **Spring Boot 3.x** với **Spring Data JPA** và **SQLite** làm database.

- Spring Boot: framework Java phổ biến nhất, cấu trúc rõ ràng (controller/service/repository), dễ viết test.
- SQLite: embedded database, không cần cài đặt, file-based, phù hợp LITE tier.
- Maven: build tool, quản lý dependency.

## Consequences

### Dễ hơn
- Không cần cài MySQL/PostgreSQL — chỉ cần JDK 17+ và Maven.
- Spring Boot auto-configuration giảm boilerplate.
- Dễ viết unit test với H2 hoặc mock repository.

### Khó hơn
- SQLite không hỗ trợ một số tính năng advanced (nhưng không cần cho bài này).
- Không phù hợp production (nhưng đây là LITE tier).

## Alternatives rejected

| Alternative | Why rejected |
|---|---|
| Java + JDBC thuần | Quá nhiều boilerplate, không minh hoạ được kiến trúc layer |
| Java + Spring Boot + MySQL/PostgreSQL | Cần cài database riêng, phức tạp hơn cho bài tập |
| Java + Spring Boot + H2 in-memory | H2 tốt cho test nhưng SQLite gần production hơn (file-based) |
| Quarkus / Micronaut | Ít phổ biến hơn, tài liệu tiếng Việt ít hơn |
