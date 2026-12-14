# AGENTS.md — Student Management

**SDLC Framework Version**: 7.0.0
**Status**: ACTIVE
**Owner**: developer
**Consumer**: AI agent (Claude Code, Copilot, etc.) working on this repo
**Review by**: 2026-12-21

## Project overview

Quan ly thong tin Sinh vien — REST API CRUD voi Java Spring Boot + SQLite.
Tier: **LITE** (sandbox, khong production, khong du lieu that).

## Tech stack

- Java 17+
- Spring Boot 3.2.5
- Spring Data JPA + SQLite
- Maven 3.9+
- JUnit 5 + Mockito + H2 (test)

## Commands

```bash
# Build
mvn clean package

# Run
mvn spring-boot:run

# Test
mvn test

# Test with coverage
mvn test jacoco:report
```

## Project structure

```
src/main/java/com/studentmanagement/
├── model/          # JPA entities (Student, GioiTinh)
├── repository/     # Data access (StudentRepository)
├── service/        # Business logic (StudentService)
├── controller/     # REST API (StudentController)
├── dto/            # Data transfer objects
└── exception/      # Exception handling

src/test/java/com/studentmanagement/
├── service/        # Unit tests (mocked repository)
├── controller/     # Integration tests (MockMvc)
└── repository/     # Repository tests (H2 in-memory)
```

## SDLC stages and documents

| Stage | Folder | Key documents |
|---|---|---|
| 00 FOUNDATION | `docs/00-foundation/` | Problem statement |
| 01 PLANNING | `docs/01-planning/` | Requirements with AC |
| 02 DESIGN | `docs/02-design/` | ADRs (tech stack, API design) |
| 04 BUILD | `docs/04-build/` | Build guide |
| 05 TEST | `docs/05-test/` | Test plan |

## Conventions

- Source file header: `// Purpose: ...` and `// Design: docs/...` (SEF documentation standard)
- REST API: `/api/students` base path, JSON request/response
- Validation: Jakarta Bean Validation annotations on DTO
- Error handling: GlobalExceptionHandler returns consistent ErrorResponse JSON
- Tests: Each test method names the AC it covers (e.g., `// AC-0001-1`)
- Database: SQLite for dev/prod, H2 in-memory for tests

## Data model

| Field | Type | Constraints |
|---|---|---|
| id | Long | Primary key, auto-increment |
| hoTen | String | Not null, max 255 |
| ngaySinh | LocalDate | Not null, not future |
| cccd | String | Not null, unique, 12 digits |
| gioiTinh | Enum | NAM / NU / KHAC |

## Tier: LITE

- No production deploy
- No real user data
- Only user is the author
- No authentication/authorization
- No CI/CD pipeline required
