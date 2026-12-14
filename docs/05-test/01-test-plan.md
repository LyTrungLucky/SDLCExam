# Test Plan - Student Management

**SDLC Framework Version**: 7.0.0
**Status**: ACTIVE
**Owner**: developer
**Review by**: 2026-12-21

## Muc tieu

- Dat unit test coverage >= 80% cho service layer.
- Verify tat ca API endpoints hoat dung dung theo requirements.
- Kiem tra validation, error handling, edge cases.

## Test Scope

### In scope
- Unit tests: StudentService (business logic).
- Integration tests: StudentController (REST API).
- Repository tests: StudentRepository (data access).

### Out of scope
- Performance tests (LITE tier, khong can).
- Security tests (khong co authentication).
- UI tests (khong co frontend).

## Test Cases

### StudentService Tests (12 tests)

| Test ID | Method | Scenario | Expected |
|---|---|---|---|
| T-001 | createStudent | Valid data | Returns student, 201 |
| T-002 | createStudent | Duplicate CCCD | Throws StudentAlreadyExistsException |
| T-003 | createStudent | Future date | Throws InvalidDateException |
| T-004 | getAllStudents | Has students | Returns list |
| T-005 | getStudentById | Found | Returns student |
| T-006 | getStudentById | Not found | Throws StudentNotFoundException |
| T-007 | updateStudent | Valid data | Returns updated student |
| T-008 | updateStudent | Not found | Throws StudentNotFoundException |
| T-009 | deleteStudent | Exists | Deletes successfully |
| T-010 | deleteStudent | Not found | Throws StudentNotFoundException |
| T-011 | searchByName | Has matches | Returns matching students |
| T-012 | searchByCccd | Has matches | Returns matching students |

### StudentController Tests (10 tests)

| Test ID | Endpoint | Scenario | Expected HTTP Status |
|---|---|---|---|
| T-101 | POST /api/students | Valid data | 201 Created |
| T-102 | POST /api/students | Missing fields | 400 Bad Request |
| T-103 | POST /api/students | Invalid CCCD | 400 Bad Request |
| T-104 | GET /api/students | Has students | 200 OK |
| T-105 | GET /api/students/{id} | Found | 200 OK |
| T-106 | GET /api/students/{id} | Not found | 404 Not Found |
| T-107 | PUT /api/students/{id} | Valid data | 200 OK |
| T-108 | DELETE /api/students/{id} | Exists | 204 No Content |
| T-109 | DELETE /api/students/{id} | Not found | 404 Not Found |
| T-110 | GET /api/students/search | By name | 200 OK |
| T-111 | GET /api/students/search | By CCCD | 200 OK |

### StudentRepository Tests (7 tests)

| Test ID | Method | Scenario | Expected |
|---|---|---|---|
| T-201 | findByCccd | Found | Returns student |
| T-202 | findByCccd | Not found | Returns empty |
| T-203 | existsByCccd | Exists | Returns true |
| T-204 | existsByCccd | Not exists | Returns false |
| T-205 | searchByName | Partial match | Returns students |
| T-206 | searchByName | Case insensitive | Returns students |
| T-207 | findByCccdContaining | Partial match | Returns students |

## Test Environment

- **Database**: H2 in-memory (test), SQLite (production).
- **Framework**: JUnit 5 + Mockito + Spring Boot Test.
- **Coverage Tool**: JaCoCo (optional).

## Execution

```bash
# Chay tat ca tests
mvn test

# Chay voi coverage report
mvn test jacoco:report
```

## Acceptance Criteria

- [ ] Tat ca 30 tests pass.
- [ ] Service layer coverage >= 80%.
- [ ] Khong co test nao bi ignore hoac skip.
