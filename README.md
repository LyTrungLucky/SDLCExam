# Student Management - Quan ly thong tin Sinh vien

**SDLC Framework**: Version 7.0.0
**Tier**: LITE (sandbox, khong production)
**Tech Stack**: Java 17 + Spring Boot 3.2.5 + SQLite + Maven

## Mo ta

He thong quan ly thong tin sinh vien co ban voi cac chuc nang:
- Tao, doc, cap nhat, xoa (CRUD) thong tin sinh vien
- Tim kiem theo ho ten va CCCD
- REST API chuan

## Thong tin sinh vien

| Field | Type | Constraints |
|---|---|---|
| id | Long | Primary key, auto-increment |
| hoTen | String | Not null, max 255 ky tu |
| ngaySinh | LocalDate | Not null, khong duoc la ngay tuong lai |
| cccd | String | Not null, unique, dung 12 ky tu so |
| gioiTinh | Enum | NAM / NU / KHAC |

## API Endpoints

| Method | Path | Description |
|---|---|---|
| POST | /api/students | Tao sinh vien moi |
| GET | /api/students | Lay danh sach tat ca sinh vien |
| GET | /api/students/{id} | Lay thong tin 1 sinh vien |
| PUT | /api/students/{id} | Cap nhat thong tin sinh vien |
| DELETE | /api/students/{id} | Xoa sinh vien |
| GET | /api/students/search | Tim kiem (query params: name, cccd) |

## Cai dat va chay

### Ye cau
- JDK 17+
- Maven 3.6+

### Build
```bash
mvn clean package
```

### Chay application
```bash
mvn spring-boot:run
```

Application chay tai http://localhost:8080

### Chay tests
```bash
mvn test
```

## Vi du su dung

### Tao sinh vien
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "hoTen": "Nguyen Van An",
    "ngaySinh": "2000-01-15",
    "cccd": "001234567890",
    "gioiTinh": "NAM"
  }'
```

### Lay danh sach sinh vien
```bash
curl http://localhost:8080/api/students
```

### Tim kiem theo ten
```bash
curl "http://localhost:8080/api/students/search?name=Nguyen"
```

## Cau truc project

```
student-management/
├── docs/                          # Tai lieu SDLC
│   ├── 00-foundation/             # Problem statement
│   ├── 01-planning/               # Requirements
│   ├── 02-design/                 # ADRs, Architecture
│   ├── 04-build/                  # Build documentation
│   └── 05-test/                   # Test documentation
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/studentmanagement/
│   │   │       ├── model/         # JPA entities
│   │   │       ├── repository/    # Data access layer
│   │   │       ├── service/       # Business logic
│   │   │       ├── controller/    # REST API
│   │   │       ├── dto/           # Data transfer objects
│   │   │       └── exception/     # Exception handling
│   │   └── resources/
│   │       └── application.properties
│   └── test/                      # Unit & integration tests
└── pom.xml                        # Maven configuration
```

## SDLC Artifacts

- **Stage 00 - Foundation**: `docs/00-foundation/01-problem-statement.md`
- **Stage 01 - Planning**: `docs/01-planning/01-requirements.md`
- **Stage 02 - Design**: `docs/02-design/01-ADRs/`
- **Stage 04 - Build**: Source code trong `src/main/java/`
- **Stage 05 - Test**: Tests trong `src/test/java/`

## License

SDLC Exercise - Khong su dung cho production.
