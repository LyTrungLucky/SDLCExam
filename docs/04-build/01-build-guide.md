# Build Guide - Student Management

**SDLC Framework Version**: 7.0.0
**Status**: ACTIVE
**Owner**: developer
**Review by**: 2026-12-21

## Build Requirements

- JDK 17+
- Maven 3.6+

## Build Commands

### Clean build
```bash
mvn clean package
```

### Skip tests
```bash
mvn clean package -DskipTests
```

### Run application
```bash
mvn spring-boot:run
```

### Run tests only
```bash
mvn test
```

## Build Output

- JAR file: `target/student-management-1.0.0.jar`
- Run with: `java -jar target/student-management-1.0.0.jar`

## Database

- **Development/Production**: SQLite (file: `student.db`)
- **Test**: H2 in-memory

SQLite database se tu dong tao khi application lan dau chay.

## Configuration

File cau hinh: `src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:sqlite:student.db
spring.jpa.hibernate.ddl-auto=update
server.port=8080
```

## Dependencies

| Dependency | Version | Purpose |
|---|---|---|
| spring-boot-starter-web | 3.2.5 | REST API |
| spring-boot-starter-data-jpa | 3.2.5 | ORM |
| spring-boot-starter-validation | 3.2.5 | Bean validation |
| sqlite-jdbc | 3.45.3.0 | SQLite driver |
| hibernate-community-dialects | - | SQLite dialect |
| spring-boot-starter-test | 3.2.5 | Testing |
| h2 | - | Test database |

## Troubleshooting

### Port 8080 already in use
```bash
# Doi port
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

### SQLite lock error
- Dong application cu, xoa file `student.db`, chay lai.

### Build fails
```bash
mvn clean
mvn dependency:resolve
mvn compile
```
