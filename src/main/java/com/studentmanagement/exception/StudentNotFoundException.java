// Purpose: Exception thrown when a student is not found.
// Design: docs/02-design/01-ADRs/ADR-002-api-design.md
package com.studentmanagement.exception;

public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException(Long id) {
        super("Khong tim thay sinh vien voi id: " + id);
    }
}
